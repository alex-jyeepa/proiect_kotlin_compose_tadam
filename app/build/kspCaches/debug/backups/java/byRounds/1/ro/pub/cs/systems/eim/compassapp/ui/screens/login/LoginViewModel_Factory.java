package ro.pub.cs.systems.eim.compassapp.ui.screens.login;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import ro.pub.cs.systems.eim.compassapp.data.firebase.AuthRepository;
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
public final class LoginViewModel_Factory implements Factory<LoginViewModel> {
  private final Provider<AuthRepository> authProvider;

  private final Provider<SecureStorage> secureStorageProvider;

  public LoginViewModel_Factory(Provider<AuthRepository> authProvider,
      Provider<SecureStorage> secureStorageProvider) {
    this.authProvider = authProvider;
    this.secureStorageProvider = secureStorageProvider;
  }

  @Override
  public LoginViewModel get() {
    return newInstance(authProvider.get(), secureStorageProvider.get());
  }

  public static LoginViewModel_Factory create(Provider<AuthRepository> authProvider,
      Provider<SecureStorage> secureStorageProvider) {
    return new LoginViewModel_Factory(authProvider, secureStorageProvider);
  }

  public static LoginViewModel newInstance(AuthRepository auth, SecureStorage secureStorage) {
    return new LoginViewModel(auth, secureStorage);
  }
}
