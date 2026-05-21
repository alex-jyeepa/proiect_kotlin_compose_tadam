package ro.pub.cs.systems.eim.compassapp.di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import ro.pub.cs.systems.eim.compassapp.data.local.db.AppDatabase;
import ro.pub.cs.systems.eim.compassapp.data.local.db.WeatherDao;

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
public final class AppModule_ProvideWeatherDaoFactory implements Factory<WeatherDao> {
  private final Provider<AppDatabase> dbProvider;

  public AppModule_ProvideWeatherDaoFactory(Provider<AppDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public WeatherDao get() {
    return provideWeatherDao(dbProvider.get());
  }

  public static AppModule_ProvideWeatherDaoFactory create(Provider<AppDatabase> dbProvider) {
    return new AppModule_ProvideWeatherDaoFactory(dbProvider);
  }

  public static WeatherDao provideWeatherDao(AppDatabase db) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideWeatherDao(db));
  }
}
