package ro.pub.cs.systems.eim.compassapp;

import android.app.Activity;
import android.app.Service;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.IdentifierNameString;
import dagger.internal.KeepFieldType;
import dagger.internal.LazyClassKeyMap;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;
import kotlinx.serialization.json.Json;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import ro.pub.cs.systems.eim.compassapp.data.firebase.AuthRepository;
import ro.pub.cs.systems.eim.compassapp.data.firebase.UserDataRepository;
import ro.pub.cs.systems.eim.compassapp.data.local.CitiesRepository;
import ro.pub.cs.systems.eim.compassapp.data.local.PreferencesRepository;
import ro.pub.cs.systems.eim.compassapp.data.local.SecureStorage;
import ro.pub.cs.systems.eim.compassapp.data.local.db.AppDatabase;
import ro.pub.cs.systems.eim.compassapp.data.local.db.SightingDao;
import ro.pub.cs.systems.eim.compassapp.data.local.db.WeatherDao;
import ro.pub.cs.systems.eim.compassapp.data.remote.WeatherApi;
import ro.pub.cs.systems.eim.compassapp.data.remote.WeatherRepository;
import ro.pub.cs.systems.eim.compassapp.di.AppModule_ProvideDatabaseFactory;
import ro.pub.cs.systems.eim.compassapp.di.AppModule_ProvideFirebaseAuthFactory;
import ro.pub.cs.systems.eim.compassapp.di.AppModule_ProvideFirestoreFactory;
import ro.pub.cs.systems.eim.compassapp.di.AppModule_ProvideJsonFactory;
import ro.pub.cs.systems.eim.compassapp.di.AppModule_ProvideOkHttpFactory;
import ro.pub.cs.systems.eim.compassapp.di.AppModule_ProvideRetrofitFactory;
import ro.pub.cs.systems.eim.compassapp.di.AppModule_ProvideSightingDaoFactory;
import ro.pub.cs.systems.eim.compassapp.di.AppModule_ProvideWeatherApiFactory;
import ro.pub.cs.systems.eim.compassapp.di.AppModule_ProvideWeatherDaoFactory;
import ro.pub.cs.systems.eim.compassapp.domain.compass.CompassSensorManager;
import ro.pub.cs.systems.eim.compassapp.domain.compass.LocationProvider;
import ro.pub.cs.systems.eim.compassapp.ui.navigation.RootViewModel;
import ro.pub.cs.systems.eim.compassapp.ui.navigation.RootViewModel_HiltModules;
import ro.pub.cs.systems.eim.compassapp.ui.screens.compass.CompassViewModel;
import ro.pub.cs.systems.eim.compassapp.ui.screens.compass.CompassViewModel_HiltModules;
import ro.pub.cs.systems.eim.compassapp.ui.screens.favorites.FavoritesViewModel;
import ro.pub.cs.systems.eim.compassapp.ui.screens.favorites.FavoritesViewModel_HiltModules;
import ro.pub.cs.systems.eim.compassapp.ui.screens.login.LoginViewModel;
import ro.pub.cs.systems.eim.compassapp.ui.screens.login.LoginViewModel_HiltModules;
import ro.pub.cs.systems.eim.compassapp.ui.screens.settings.SettingsViewModel;
import ro.pub.cs.systems.eim.compassapp.ui.screens.settings.SettingsViewModel_HiltModules;
import ro.pub.cs.systems.eim.compassapp.util.DefaultDispatcherProvider;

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
public final class DaggerCompassApp_HiltComponents_SingletonC {
  private DaggerCompassApp_HiltComponents_SingletonC() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private ApplicationContextModule applicationContextModule;

    private Builder() {
    }

    public Builder applicationContextModule(ApplicationContextModule applicationContextModule) {
      this.applicationContextModule = Preconditions.checkNotNull(applicationContextModule);
      return this;
    }

    public CompassApp_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements CompassApp_HiltComponents.ActivityRetainedC.Builder {
    private final SingletonCImpl singletonCImpl;

    private SavedStateHandleHolder savedStateHandleHolder;

    private ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ActivityRetainedCBuilder savedStateHandleHolder(
        SavedStateHandleHolder savedStateHandleHolder) {
      this.savedStateHandleHolder = Preconditions.checkNotNull(savedStateHandleHolder);
      return this;
    }

    @Override
    public CompassApp_HiltComponents.ActivityRetainedC build() {
      Preconditions.checkBuilderRequirement(savedStateHandleHolder, SavedStateHandleHolder.class);
      return new ActivityRetainedCImpl(singletonCImpl, savedStateHandleHolder);
    }
  }

  private static final class ActivityCBuilder implements CompassApp_HiltComponents.ActivityC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private Activity activity;

    private ActivityCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ActivityCBuilder activity(Activity activity) {
      this.activity = Preconditions.checkNotNull(activity);
      return this;
    }

    @Override
    public CompassApp_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements CompassApp_HiltComponents.FragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private Fragment fragment;

    private FragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public FragmentCBuilder fragment(Fragment fragment) {
      this.fragment = Preconditions.checkNotNull(fragment);
      return this;
    }

    @Override
    public CompassApp_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements CompassApp_HiltComponents.ViewWithFragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private View view;

    private ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;
    }

    @Override
    public ViewWithFragmentCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public CompassApp_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements CompassApp_HiltComponents.ViewC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private View view;

    private ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public ViewCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public CompassApp_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements CompassApp_HiltComponents.ViewModelC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private SavedStateHandle savedStateHandle;

    private ViewModelLifecycle viewModelLifecycle;

    private ViewModelCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ViewModelCBuilder savedStateHandle(SavedStateHandle handle) {
      this.savedStateHandle = Preconditions.checkNotNull(handle);
      return this;
    }

    @Override
    public ViewModelCBuilder viewModelLifecycle(ViewModelLifecycle viewModelLifecycle) {
      this.viewModelLifecycle = Preconditions.checkNotNull(viewModelLifecycle);
      return this;
    }

    @Override
    public CompassApp_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements CompassApp_HiltComponents.ServiceC.Builder {
    private final SingletonCImpl singletonCImpl;

    private Service service;

    private ServiceCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ServiceCBuilder service(Service service) {
      this.service = Preconditions.checkNotNull(service);
      return this;
    }

    @Override
    public CompassApp_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends CompassApp_HiltComponents.ViewWithFragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

    private ViewWithFragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;


    }
  }

  private static final class FragmentCImpl extends CompassApp_HiltComponents.FragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl = this;

    private FragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        Fragment fragmentParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return activityCImpl.getHiltInternalFactoryFactory();
    }

    @Override
    public ViewWithFragmentComponentBuilder viewWithFragmentComponentBuilder() {
      return new ViewWithFragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl);
    }
  }

  private static final class ViewCImpl extends CompassApp_HiltComponents.ViewC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final ViewCImpl viewCImpl = this;

    private ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }
  }

  private static final class ActivityCImpl extends CompassApp_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    private ActivityCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Map<Class<?>, Boolean> getViewModelKeys() {
      return LazyClassKeyMap.<Boolean>of(ImmutableMap.<String, Boolean>builderWithExpectedSize(6).put(LazyClassKeyProvider.ro_pub_cs_systems_eim_compassapp_AppPrefsViewModel, AppPrefsViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.ro_pub_cs_systems_eim_compassapp_ui_screens_compass_CompassViewModel, CompassViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.ro_pub_cs_systems_eim_compassapp_ui_screens_favorites_FavoritesViewModel, FavoritesViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.ro_pub_cs_systems_eim_compassapp_ui_screens_login_LoginViewModel, LoginViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.ro_pub_cs_systems_eim_compassapp_ui_navigation_RootViewModel, RootViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.ro_pub_cs_systems_eim_compassapp_ui_screens_settings_SettingsViewModel, SettingsViewModel_HiltModules.KeyModule.provide()).build());
    }

    @Override
    public ViewModelComponentBuilder getViewModelComponentBuilder() {
      return new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public FragmentComponentBuilder fragmentComponentBuilder() {
      return new FragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @Override
    public ViewComponentBuilder viewComponentBuilder() {
      return new ViewCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @Override
    public void injectMainActivity(MainActivity mainActivity) {
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String ro_pub_cs_systems_eim_compassapp_ui_navigation_RootViewModel = "ro.pub.cs.systems.eim.compassapp.ui.navigation.RootViewModel";

      static String ro_pub_cs_systems_eim_compassapp_ui_screens_login_LoginViewModel = "ro.pub.cs.systems.eim.compassapp.ui.screens.login.LoginViewModel";

      static String ro_pub_cs_systems_eim_compassapp_ui_screens_compass_CompassViewModel = "ro.pub.cs.systems.eim.compassapp.ui.screens.compass.CompassViewModel";

      static String ro_pub_cs_systems_eim_compassapp_ui_screens_settings_SettingsViewModel = "ro.pub.cs.systems.eim.compassapp.ui.screens.settings.SettingsViewModel";

      static String ro_pub_cs_systems_eim_compassapp_AppPrefsViewModel = "ro.pub.cs.systems.eim.compassapp.AppPrefsViewModel";

      static String ro_pub_cs_systems_eim_compassapp_ui_screens_favorites_FavoritesViewModel = "ro.pub.cs.systems.eim.compassapp.ui.screens.favorites.FavoritesViewModel";

      @KeepFieldType
      RootViewModel ro_pub_cs_systems_eim_compassapp_ui_navigation_RootViewModel2;

      @KeepFieldType
      LoginViewModel ro_pub_cs_systems_eim_compassapp_ui_screens_login_LoginViewModel2;

      @KeepFieldType
      CompassViewModel ro_pub_cs_systems_eim_compassapp_ui_screens_compass_CompassViewModel2;

      @KeepFieldType
      SettingsViewModel ro_pub_cs_systems_eim_compassapp_ui_screens_settings_SettingsViewModel2;

      @KeepFieldType
      AppPrefsViewModel ro_pub_cs_systems_eim_compassapp_AppPrefsViewModel2;

      @KeepFieldType
      FavoritesViewModel ro_pub_cs_systems_eim_compassapp_ui_screens_favorites_FavoritesViewModel2;
    }
  }

  private static final class ViewModelCImpl extends CompassApp_HiltComponents.ViewModelC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    private Provider<AppPrefsViewModel> appPrefsViewModelProvider;

    private Provider<CompassViewModel> compassViewModelProvider;

    private Provider<FavoritesViewModel> favoritesViewModelProvider;

    private Provider<LoginViewModel> loginViewModelProvider;

    private Provider<RootViewModel> rootViewModelProvider;

    private Provider<SettingsViewModel> settingsViewModelProvider;

    private ViewModelCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandleParam,
        ViewModelLifecycle viewModelLifecycleParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;

      initialize(savedStateHandleParam, viewModelLifecycleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.appPrefsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.compassViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.favoritesViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.loginViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
      this.rootViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 4);
      this.settingsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 5);
    }

    @Override
    public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return LazyClassKeyMap.<javax.inject.Provider<ViewModel>>of(ImmutableMap.<String, javax.inject.Provider<ViewModel>>builderWithExpectedSize(6).put(LazyClassKeyProvider.ro_pub_cs_systems_eim_compassapp_AppPrefsViewModel, ((Provider) appPrefsViewModelProvider)).put(LazyClassKeyProvider.ro_pub_cs_systems_eim_compassapp_ui_screens_compass_CompassViewModel, ((Provider) compassViewModelProvider)).put(LazyClassKeyProvider.ro_pub_cs_systems_eim_compassapp_ui_screens_favorites_FavoritesViewModel, ((Provider) favoritesViewModelProvider)).put(LazyClassKeyProvider.ro_pub_cs_systems_eim_compassapp_ui_screens_login_LoginViewModel, ((Provider) loginViewModelProvider)).put(LazyClassKeyProvider.ro_pub_cs_systems_eim_compassapp_ui_navigation_RootViewModel, ((Provider) rootViewModelProvider)).put(LazyClassKeyProvider.ro_pub_cs_systems_eim_compassapp_ui_screens_settings_SettingsViewModel, ((Provider) settingsViewModelProvider)).build());
    }

    @Override
    public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
      return ImmutableMap.<Class<?>, Object>of();
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String ro_pub_cs_systems_eim_compassapp_ui_screens_settings_SettingsViewModel = "ro.pub.cs.systems.eim.compassapp.ui.screens.settings.SettingsViewModel";

      static String ro_pub_cs_systems_eim_compassapp_ui_screens_compass_CompassViewModel = "ro.pub.cs.systems.eim.compassapp.ui.screens.compass.CompassViewModel";

      static String ro_pub_cs_systems_eim_compassapp_AppPrefsViewModel = "ro.pub.cs.systems.eim.compassapp.AppPrefsViewModel";

      static String ro_pub_cs_systems_eim_compassapp_ui_screens_favorites_FavoritesViewModel = "ro.pub.cs.systems.eim.compassapp.ui.screens.favorites.FavoritesViewModel";

      static String ro_pub_cs_systems_eim_compassapp_ui_screens_login_LoginViewModel = "ro.pub.cs.systems.eim.compassapp.ui.screens.login.LoginViewModel";

      static String ro_pub_cs_systems_eim_compassapp_ui_navigation_RootViewModel = "ro.pub.cs.systems.eim.compassapp.ui.navigation.RootViewModel";

      @KeepFieldType
      SettingsViewModel ro_pub_cs_systems_eim_compassapp_ui_screens_settings_SettingsViewModel2;

      @KeepFieldType
      CompassViewModel ro_pub_cs_systems_eim_compassapp_ui_screens_compass_CompassViewModel2;

      @KeepFieldType
      AppPrefsViewModel ro_pub_cs_systems_eim_compassapp_AppPrefsViewModel2;

      @KeepFieldType
      FavoritesViewModel ro_pub_cs_systems_eim_compassapp_ui_screens_favorites_FavoritesViewModel2;

      @KeepFieldType
      LoginViewModel ro_pub_cs_systems_eim_compassapp_ui_screens_login_LoginViewModel2;

      @KeepFieldType
      RootViewModel ro_pub_cs_systems_eim_compassapp_ui_navigation_RootViewModel2;
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final ViewModelCImpl viewModelCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          ViewModelCImpl viewModelCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.viewModelCImpl = viewModelCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // ro.pub.cs.systems.eim.compassapp.AppPrefsViewModel 
          return (T) new AppPrefsViewModel(singletonCImpl.preferencesRepositoryProvider.get());

          case 1: // ro.pub.cs.systems.eim.compassapp.ui.screens.compass.CompassViewModel 
          return (T) new CompassViewModel(singletonCImpl.compassSensorManagerProvider.get(), singletonCImpl.locationProvider.get(), singletonCImpl.citiesRepositoryProvider.get(), singletonCImpl.userDataRepositoryProvider.get(), singletonCImpl.preferencesRepositoryProvider.get(), singletonCImpl.weatherRepositoryProvider.get(), singletonCImpl.sightingDao(), singletonCImpl.defaultDispatcherProvider.get());

          case 2: // ro.pub.cs.systems.eim.compassapp.ui.screens.favorites.FavoritesViewModel 
          return (T) new FavoritesViewModel(singletonCImpl.citiesRepositoryProvider.get(), singletonCImpl.userDataRepositoryProvider.get(), singletonCImpl.defaultDispatcherProvider.get());

          case 3: // ro.pub.cs.systems.eim.compassapp.ui.screens.login.LoginViewModel 
          return (T) new LoginViewModel(singletonCImpl.authRepositoryProvider.get(), singletonCImpl.secureStorageProvider.get());

          case 4: // ro.pub.cs.systems.eim.compassapp.ui.navigation.RootViewModel 
          return (T) new RootViewModel(singletonCImpl.authRepositoryProvider.get());

          case 5: // ro.pub.cs.systems.eim.compassapp.ui.screens.settings.SettingsViewModel 
          return (T) new SettingsViewModel(singletonCImpl.preferencesRepositoryProvider.get(), singletonCImpl.authRepositoryProvider.get(), singletonCImpl.secureStorageProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends CompassApp_HiltComponents.ActivityRetainedC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl = this;

    private Provider<ActivityRetainedLifecycle> provideActivityRetainedLifecycleProvider;

    private ActivityRetainedCImpl(SingletonCImpl singletonCImpl,
        SavedStateHandleHolder savedStateHandleHolderParam) {
      this.singletonCImpl = singletonCImpl;

      initialize(savedStateHandleHolderParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandleHolder savedStateHandleHolderParam) {
      this.provideActivityRetainedLifecycleProvider = DoubleCheck.provider(new SwitchingProvider<ActivityRetainedLifecycle>(singletonCImpl, activityRetainedCImpl, 0));
    }

    @Override
    public ActivityComponentBuilder activityComponentBuilder() {
      return new ActivityCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public ActivityRetainedLifecycle getActivityRetainedLifecycle() {
      return provideActivityRetainedLifecycleProvider.get();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // dagger.hilt.android.ActivityRetainedLifecycle 
          return (T) ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory.provideActivityRetainedLifecycle();

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ServiceCImpl extends CompassApp_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    private ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }
  }

  private static final class SingletonCImpl extends CompassApp_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    private Provider<PreferencesRepository> preferencesRepositoryProvider;

    private Provider<CompassSensorManager> compassSensorManagerProvider;

    private Provider<LocationProvider> locationProvider;

    private Provider<Json> provideJsonProvider;

    private Provider<DefaultDispatcherProvider> defaultDispatcherProvider;

    private Provider<CitiesRepository> citiesRepositoryProvider;

    private Provider<FirebaseFirestore> provideFirestoreProvider;

    private Provider<FirebaseAuth> provideFirebaseAuthProvider;

    private Provider<AuthRepository> authRepositoryProvider;

    private Provider<UserDataRepository> userDataRepositoryProvider;

    private Provider<OkHttpClient> provideOkHttpProvider;

    private Provider<Retrofit> provideRetrofitProvider;

    private Provider<WeatherApi> provideWeatherApiProvider;

    private Provider<AppDatabase> provideDatabaseProvider;

    private Provider<WeatherRepository> weatherRepositoryProvider;

    private Provider<SecureStorage> secureStorageProvider;

    private SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    private WeatherDao weatherDao() {
      return AppModule_ProvideWeatherDaoFactory.provideWeatherDao(provideDatabaseProvider.get());
    }

    private SightingDao sightingDao() {
      return AppModule_ProvideSightingDaoFactory.provideSightingDao(provideDatabaseProvider.get());
    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.preferencesRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<PreferencesRepository>(singletonCImpl, 0));
      this.compassSensorManagerProvider = DoubleCheck.provider(new SwitchingProvider<CompassSensorManager>(singletonCImpl, 1));
      this.locationProvider = DoubleCheck.provider(new SwitchingProvider<LocationProvider>(singletonCImpl, 2));
      this.provideJsonProvider = DoubleCheck.provider(new SwitchingProvider<Json>(singletonCImpl, 4));
      this.defaultDispatcherProvider = DoubleCheck.provider(new SwitchingProvider<DefaultDispatcherProvider>(singletonCImpl, 5));
      this.citiesRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<CitiesRepository>(singletonCImpl, 3));
      this.provideFirestoreProvider = DoubleCheck.provider(new SwitchingProvider<FirebaseFirestore>(singletonCImpl, 7));
      this.provideFirebaseAuthProvider = DoubleCheck.provider(new SwitchingProvider<FirebaseAuth>(singletonCImpl, 9));
      this.authRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<AuthRepository>(singletonCImpl, 8));
      this.userDataRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<UserDataRepository>(singletonCImpl, 6));
      this.provideOkHttpProvider = DoubleCheck.provider(new SwitchingProvider<OkHttpClient>(singletonCImpl, 13));
      this.provideRetrofitProvider = DoubleCheck.provider(new SwitchingProvider<Retrofit>(singletonCImpl, 12));
      this.provideWeatherApiProvider = DoubleCheck.provider(new SwitchingProvider<WeatherApi>(singletonCImpl, 11));
      this.provideDatabaseProvider = DoubleCheck.provider(new SwitchingProvider<AppDatabase>(singletonCImpl, 14));
      this.weatherRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<WeatherRepository>(singletonCImpl, 10));
      this.secureStorageProvider = DoubleCheck.provider(new SwitchingProvider<SecureStorage>(singletonCImpl, 15));
    }

    @Override
    public Set<Boolean> getDisableFragmentGetContextFix() {
      return ImmutableSet.<Boolean>of();
    }

    @Override
    public ActivityRetainedComponentBuilder retainedComponentBuilder() {
      return new ActivityRetainedCBuilder(singletonCImpl);
    }

    @Override
    public ServiceComponentBuilder serviceComponentBuilder() {
      return new ServiceCBuilder(singletonCImpl);
    }

    @Override
    public void injectCompassApp(CompassApp compassApp) {
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // ro.pub.cs.systems.eim.compassapp.data.local.PreferencesRepository 
          return (T) new PreferencesRepository(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 1: // ro.pub.cs.systems.eim.compassapp.domain.compass.CompassSensorManager 
          return (T) new CompassSensorManager(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 2: // ro.pub.cs.systems.eim.compassapp.domain.compass.LocationProvider 
          return (T) new LocationProvider(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 3: // ro.pub.cs.systems.eim.compassapp.data.local.CitiesRepository 
          return (T) new CitiesRepository(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule), singletonCImpl.provideJsonProvider.get(), singletonCImpl.defaultDispatcherProvider.get());

          case 4: // kotlinx.serialization.json.Json 
          return (T) AppModule_ProvideJsonFactory.provideJson();

          case 5: // ro.pub.cs.systems.eim.compassapp.util.DefaultDispatcherProvider 
          return (T) new DefaultDispatcherProvider();

          case 6: // ro.pub.cs.systems.eim.compassapp.data.firebase.UserDataRepository 
          return (T) new UserDataRepository(singletonCImpl.provideFirestoreProvider.get(), singletonCImpl.authRepositoryProvider.get());

          case 7: // com.google.firebase.firestore.FirebaseFirestore 
          return (T) AppModule_ProvideFirestoreFactory.provideFirestore();

          case 8: // ro.pub.cs.systems.eim.compassapp.data.firebase.AuthRepository 
          return (T) new AuthRepository(singletonCImpl.provideFirebaseAuthProvider.get());

          case 9: // com.google.firebase.auth.FirebaseAuth 
          return (T) AppModule_ProvideFirebaseAuthFactory.provideFirebaseAuth();

          case 10: // ro.pub.cs.systems.eim.compassapp.data.remote.WeatherRepository 
          return (T) new WeatherRepository(singletonCImpl.provideWeatherApiProvider.get(), singletonCImpl.weatherDao(), singletonCImpl.defaultDispatcherProvider.get());

          case 11: // ro.pub.cs.systems.eim.compassapp.data.remote.WeatherApi 
          return (T) AppModule_ProvideWeatherApiFactory.provideWeatherApi(singletonCImpl.provideRetrofitProvider.get());

          case 12: // retrofit2.Retrofit 
          return (T) AppModule_ProvideRetrofitFactory.provideRetrofit(singletonCImpl.provideOkHttpProvider.get(), singletonCImpl.provideJsonProvider.get());

          case 13: // okhttp3.OkHttpClient 
          return (T) AppModule_ProvideOkHttpFactory.provideOkHttp();

          case 14: // ro.pub.cs.systems.eim.compassapp.data.local.db.AppDatabase 
          return (T) AppModule_ProvideDatabaseFactory.provideDatabase(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 15: // ro.pub.cs.systems.eim.compassapp.data.local.SecureStorage 
          return (T) new SecureStorage(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
