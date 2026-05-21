package ro.pub.cs.systems.eim.compassapp.ui.screens.compass;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import ro.pub.cs.systems.eim.compassapp.data.firebase.UserDataRepository;
import ro.pub.cs.systems.eim.compassapp.data.local.CitiesRepository;
import ro.pub.cs.systems.eim.compassapp.data.local.PreferencesRepository;
import ro.pub.cs.systems.eim.compassapp.data.local.db.SightingDao;
import ro.pub.cs.systems.eim.compassapp.data.remote.WeatherRepository;
import ro.pub.cs.systems.eim.compassapp.domain.compass.CompassSensorManager;
import ro.pub.cs.systems.eim.compassapp.domain.compass.LocationProvider;
import ro.pub.cs.systems.eim.compassapp.util.DispatcherProvider;

@ScopeMetadata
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
public final class CompassViewModel_Factory implements Factory<CompassViewModel> {
  private final Provider<CompassSensorManager> sensorProvider;

  private final Provider<LocationProvider> locationProvider;

  private final Provider<CitiesRepository> citiesRepoProvider;

  private final Provider<UserDataRepository> userDataRepoProvider;

  private final Provider<PreferencesRepository> prefsRepoProvider;

  private final Provider<WeatherRepository> weatherRepoProvider;

  private final Provider<SightingDao> sightingDaoProvider;

  private final Provider<DispatcherProvider> dispatchersProvider;

  public CompassViewModel_Factory(Provider<CompassSensorManager> sensorProvider,
      Provider<LocationProvider> locationProvider, Provider<CitiesRepository> citiesRepoProvider,
      Provider<UserDataRepository> userDataRepoProvider,
      Provider<PreferencesRepository> prefsRepoProvider,
      Provider<WeatherRepository> weatherRepoProvider, Provider<SightingDao> sightingDaoProvider,
      Provider<DispatcherProvider> dispatchersProvider) {
    this.sensorProvider = sensorProvider;
    this.locationProvider = locationProvider;
    this.citiesRepoProvider = citiesRepoProvider;
    this.userDataRepoProvider = userDataRepoProvider;
    this.prefsRepoProvider = prefsRepoProvider;
    this.weatherRepoProvider = weatherRepoProvider;
    this.sightingDaoProvider = sightingDaoProvider;
    this.dispatchersProvider = dispatchersProvider;
  }

  @Override
  public CompassViewModel get() {
    return newInstance(sensorProvider.get(), locationProvider.get(), citiesRepoProvider.get(), userDataRepoProvider.get(), prefsRepoProvider.get(), weatherRepoProvider.get(), sightingDaoProvider.get(), dispatchersProvider.get());
  }

  public static CompassViewModel_Factory create(Provider<CompassSensorManager> sensorProvider,
      Provider<LocationProvider> locationProvider, Provider<CitiesRepository> citiesRepoProvider,
      Provider<UserDataRepository> userDataRepoProvider,
      Provider<PreferencesRepository> prefsRepoProvider,
      Provider<WeatherRepository> weatherRepoProvider, Provider<SightingDao> sightingDaoProvider,
      Provider<DispatcherProvider> dispatchersProvider) {
    return new CompassViewModel_Factory(sensorProvider, locationProvider, citiesRepoProvider, userDataRepoProvider, prefsRepoProvider, weatherRepoProvider, sightingDaoProvider, dispatchersProvider);
  }

  public static CompassViewModel newInstance(CompassSensorManager sensor,
      LocationProvider locationProvider, CitiesRepository citiesRepo,
      UserDataRepository userDataRepo, PreferencesRepository prefsRepo,
      WeatherRepository weatherRepo, SightingDao sightingDao, DispatcherProvider dispatchers) {
    return new CompassViewModel(sensor, locationProvider, citiesRepo, userDataRepo, prefsRepo, weatherRepo, sightingDao, dispatchers);
  }
}
