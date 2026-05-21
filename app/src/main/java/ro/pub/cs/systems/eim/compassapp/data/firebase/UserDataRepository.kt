package ro.pub.cs.systems.eim.compassapp.data.firebase

import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import ro.pub.cs.systems.eim.compassapp.data.model.City
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserDataRepository @Inject constructor(
    private val firestore: FirebaseFirestore,
    private val auth: AuthRepository
) {
    private fun userDoc() = auth.currentUser?.uid?.let { firestore.collection("users").document(it) }

    fun favoritesFlow(): Flow<Set<String>> = callbackFlow {
        val ref = userDoc()?.collection("favorites")
        if (ref == null) { trySend(emptySet()); awaitClose { }; return@callbackFlow }
        val reg = ref.addSnapshotListener { snap, _ ->
            val names = snap?.documents?.mapNotNull { it.id }?.toSet() ?: emptySet()
            trySend(names)
        }
        awaitClose { reg.remove() }
    }

    suspend fun toggleFavorite(cityName: String, makeFavorite: Boolean) {
        val ref = userDoc()?.collection("favorites")?.document(cityName) ?: return
        if (makeFavorite) {
            ref.set(mapOf("name" to cityName)).await()
        } else {
            ref.delete().await()
        }
    }

    fun customLocationsFlow(): Flow<List<City>> = callbackFlow {
        val ref = userDoc()?.collection("customLocations")
        if (ref == null) { trySend(emptyList()); awaitClose { }; return@callbackFlow }
        val reg = ref.addSnapshotListener { snap, _ ->
            val list = snap?.documents.orEmpty().mapNotNull { doc ->
                val name = doc.getString("name") ?: return@mapNotNull null
                val lat = doc.getDouble("latitude") ?: return@mapNotNull null
                val lng = doc.getDouble("longitude") ?: return@mapNotNull null
                City(name = name, latitude = lat, longitude = lng, isCustom = true, id = doc.id)
            }
            trySend(list)
        }
        awaitClose { reg.remove() }
    }

    suspend fun addCustomLocation(name: String, latitude: Double, longitude: Double) {
        val ref = userDoc()?.collection("customLocations") ?: return
        ref.add(
            mapOf("name" to name, "latitude" to latitude, "longitude" to longitude)
        ).await()
    }

    suspend fun removeCustomLocation(id: String) {
        userDoc()?.collection("customLocations")?.document(id)?.delete()?.await()
    }
}
