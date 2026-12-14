package com.amazon.rabbit.android.shared.geofence;

import dagger.Module;
import dagger.Provides;

/* JADX INFO: loaded from: classes11.dex */
@Module(complete = false, library = true)
public class GeofenceModule {
    @Provides
    public GeofenceManager provideGeofenceManager(RabbitGeofenceManager rabbitGeofenceManager) {
        return rabbitGeofenceManager;
    }
}
