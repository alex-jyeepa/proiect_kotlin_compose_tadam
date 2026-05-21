package ro.pub.cs.systems.eim.compassapp.data.local;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import kotlinx.serialization.json.Json;
import ro.pub.cs.systems.eim.compassapp.util.DispatcherProvider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class CitiesRepository_Factory implements Factory<CitiesRepository> {
  private final Provider<Context> contextProvider;

  private final Provider<Json> jsonProvider;

  private final Provider<DispatcherProvider> dispatchersProvider;

  public CitiesRepository_Factory(Provider<Context> contextProvider, Provider<Json> jsonProvider,
      Provider<DispatcherProvider> dispatchersProvider) {
    this.contextProvider = contextProvider;
    this.jsonProvider = jsonProvider;
    this.dispatchersProvider = dispatchersProvider;
  }

  @Override
  public CitiesRepository get() {
    return newInstance(contextProvider.get(), jsonProvider.get(), dispatchersProvider.get());
  }

  public static CitiesRepository_Factory create(Provider<Context> contextProvider,
      Provider<Json> jsonProvider, Provider<DispatcherProvider> dispatchersProvider) {
    return new CitiesRepository_Factory(contextProvider, jsonProvider, dispatchersProvider);
  }

  public static CitiesRepository newInstance(Context context, Json json,
      DispatcherProvider dispatchers) {
    return new CitiesRepository(context, json, dispatchers);
  }
}
