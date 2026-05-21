package ro.pub.cs.systems.eim.compassapp.data.remote;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import ro.pub.cs.systems.eim.compassapp.data.local.db.WeatherDao;
import ro.pub.cs.systems.eim.compassapp.util.DispatcherProvider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata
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
public final class WeatherRepository_Factory implements Factory<WeatherRepository> {
  private final Provider<WeatherApi> apiProvider;

  private final Provider<WeatherDao> weatherDaoProvider;

  private final Provider<DispatcherProvider> dispatchersProvider;

  public WeatherRepository_Factory(Provider<WeatherApi> apiProvider,
      Provider<WeatherDao> weatherDaoProvider, Provider<DispatcherProvider> dispatchersProvider) {
    this.apiProvider = apiProvider;
    this.weatherDaoProvider = weatherDaoProvider;
    this.dispatchersProvider = dispatchersProvider;
  }

  @Override
  public WeatherRepository get() {
    return newInstance(apiProvider.get(), weatherDaoProvider.get(), dispatchersProvider.get());
  }

  public static WeatherRepository_Factory create(Provider<WeatherApi> apiProvider,
      Provider<WeatherDao> weatherDaoProvider, Provider<DispatcherProvider> dispatchersProvider) {
    return new WeatherRepository_Factory(apiProvider, weatherDaoProvider, dispatchersProvider);
  }

  public static WeatherRepository newInstance(WeatherApi api, WeatherDao weatherDao,
      DispatcherProvider dispatchers) {
    return new WeatherRepository(api, weatherDao, dispatchers);
  }
}
