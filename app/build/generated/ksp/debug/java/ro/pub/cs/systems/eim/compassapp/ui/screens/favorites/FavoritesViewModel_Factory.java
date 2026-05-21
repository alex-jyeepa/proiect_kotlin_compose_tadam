package ro.pub.cs.systems.eim.compassapp.ui.screens.favorites;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import ro.pub.cs.systems.eim.compassapp.data.firebase.UserDataRepository;
import ro.pub.cs.systems.eim.compassapp.data.local.CitiesRepository;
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
public final class FavoritesViewModel_Factory implements Factory<FavoritesViewModel> {
  private final Provider<CitiesRepository> citiesRepoProvider;

  private final Provider<UserDataRepository> userDataRepoProvider;

  private final Provider<DispatcherProvider> dispatchersProvider;

  public FavoritesViewModel_Factory(Provider<CitiesRepository> citiesRepoProvider,
      Provider<UserDataRepository> userDataRepoProvider,
      Provider<DispatcherProvider> dispatchersProvider) {
    this.citiesRepoProvider = citiesRepoProvider;
    this.userDataRepoProvider = userDataRepoProvider;
    this.dispatchersProvider = dispatchersProvider;
  }

  @Override
  public FavoritesViewModel get() {
    return newInstance(citiesRepoProvider.get(), userDataRepoProvider.get(), dispatchersProvider.get());
  }

  public static FavoritesViewModel_Factory create(Provider<CitiesRepository> citiesRepoProvider,
      Provider<UserDataRepository> userDataRepoProvider,
      Provider<DispatcherProvider> dispatchersProvider) {
    return new FavoritesViewModel_Factory(citiesRepoProvider, userDataRepoProvider, dispatchersProvider);
  }

  public static FavoritesViewModel newInstance(CitiesRepository citiesRepo,
      UserDataRepository userDataRepo, DispatcherProvider dispatchers) {
    return new FavoritesViewModel(citiesRepo, userDataRepo, dispatchers);
  }
}
