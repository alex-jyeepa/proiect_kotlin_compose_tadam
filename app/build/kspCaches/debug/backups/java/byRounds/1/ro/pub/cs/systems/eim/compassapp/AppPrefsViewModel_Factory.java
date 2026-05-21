package ro.pub.cs.systems.eim.compassapp;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import ro.pub.cs.systems.eim.compassapp.data.local.PreferencesRepository;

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
public final class AppPrefsViewModel_Factory implements Factory<AppPrefsViewModel> {
  private final Provider<PreferencesRepository> prefsProvider;

  public AppPrefsViewModel_Factory(Provider<PreferencesRepository> prefsProvider) {
    this.prefsProvider = prefsProvider;
  }

  @Override
  public AppPrefsViewModel get() {
    return newInstance(prefsProvider.get());
  }

  public static AppPrefsViewModel_Factory create(Provider<PreferencesRepository> prefsProvider) {
    return new AppPrefsViewModel_Factory(prefsProvider);
  }

  public static AppPrefsViewModel newInstance(PreferencesRepository prefs) {
    return new AppPrefsViewModel(prefs);
  }
}
