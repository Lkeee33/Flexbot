package com.amazon.gtsandroid.dagger;

import com.amazon.gtsandroid.GtsForegroundLocationServiceManager;
import com.amazon.gtsandroid.GtsForegroundLocationServiceManagerImpl;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes24.dex */
@Module(complete = false, includes = {}, injects = {}, library = true)
public class GeoTraceServiceDaggerModule {
    @Provides
    @Singleton
    public GtsForegroundLocationServiceManager provideGtsForegroundLocationServiceManager(GtsForegroundLocationServiceManagerImpl gtsForegroundLocationServiceManagerImpl) {
        return gtsForegroundLocationServiceManagerImpl;
    }
}
