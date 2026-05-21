package ro.pub.cs.systems.eim.compassapp.ui.navigation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import ro.pub.cs.systems.eim.compassapp.data.firebase.AuthRepository
import javax.inject.Inject

@HiltViewModel
class RootViewModel @Inject constructor(
    auth: AuthRepository
) : ViewModel() {
    val isLoggedIn: StateFlow<Boolean?> = auth.authState
        .map { it != null }
        .stateIn(viewModelScope, SharingStarted.Eagerly, auth.currentUser != null)
}
