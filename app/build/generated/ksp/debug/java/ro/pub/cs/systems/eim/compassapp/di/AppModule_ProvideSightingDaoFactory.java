package ro.pub.cs.systems.eim.compassapp.di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import ro.pub.cs.systems.eim.compassapp.data.local.db.AppDatabase;
import ro.pub.cs.systems.eim.compassapp.data.local.db.SightingDao;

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
public final class AppModule_ProvideSightingDaoFactory implements Factory<SightingDao> {
  private final Provider<AppDatabase> dbProvider;

  public AppModule_ProvideSightingDaoFactory(Provider<AppDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public SightingDao get() {
    return provideSightingDao(dbProvider.get());
  }

  public static AppModule_ProvideSightingDaoFactory create(Provider<AppDatabase> dbProvider) {
    return new AppModule_ProvideSightingDaoFactory(dbProvider);
  }

  public static SightingDao provideSightingDao(AppDatabase db) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideSightingDao(db));
  }
}
