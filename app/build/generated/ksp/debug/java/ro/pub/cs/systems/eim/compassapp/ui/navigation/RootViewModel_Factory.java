package ro.pub.cs.systems.eim.compassapp.ui.navigation;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import ro.pub.cs.systems.eim.compassapp.data.firebase.AuthRepository;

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
public final class RootViewModel_Factory implements Factory<RootViewModel> {
  private final Provider<AuthRepository> authProvider;

  public RootViewModel_Factory(Provider<AuthRepository> authProvider) {
    this.authProvider = authProvider;
  }

  @Override
  public RootViewModel get() {
    return newInstance(authProvider.get());
  }

  public static RootViewModel_Factory create(Provider<AuthRepository> authProvider) {
    return new RootViewModel_Factory(authProvider);
  }

  public static RootViewModel newInstance(AuthRepository auth) {
    return new RootViewModel(auth);
  }
}
