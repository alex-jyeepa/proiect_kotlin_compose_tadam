package ro.pub.cs.systems.eim.compassapp.ui.screens.settings;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import ro.pub.cs.systems.eim.compassapp.data.firebase.AuthRepository;
import ro.pub.cs.systems.eim.compassapp.data.local.PreferencesRepository;
import ro.pub.cs.systems.eim.compassapp.data.local.SecureStorage;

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
public final class SettingsViewModel_Factory implements Factory<SettingsViewModel> {
  private final Provider<PreferencesRepository> prefsRepoProvider;

  private final Provider<AuthRepository> authProvider;

  private final Provider<SecureStorage> secureStorageProvider;

  public SettingsViewModel_Factory(Provider<PreferencesRepository> prefsRepoProvider,
      Provider<AuthRepository> authProvider, Provider<SecureStorage> secureStorageProvider) {
    this.prefsRepoProvider = prefsRepoProvider;
    this.authProvider = authProvider;
    this.secureStorageProvider = secureStorageProvider;
  }

  @Override
  public SettingsViewModel get() {
    return newInstance(prefsRepoProvider.get(), authProvider.get(), secureStorageProvider.get());
  }

  public static SettingsViewModel_Factory create(Provider<PreferencesRepository> prefsRepoProvider,
      Provider<AuthRepository> authProvider, Provider<SecureStorage> secureStorageProvider) {
    return new SettingsViewModel_Factory(prefsRepoProvider, authProvider, secureStorageProvider);
  }

  public static SettingsViewModel newInstance(PreferencesRepository prefsRepo, AuthRepository auth,
      SecureStorage secureStorage) {
    return new SettingsViewModel(prefsRepo, auth, secureStorage);
  }
}
