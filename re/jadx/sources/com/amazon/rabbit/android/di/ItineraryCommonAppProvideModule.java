package com.amazon.rabbit.android.di;

import com.amazon.rabbit.android.data.stops.AppPropertiesProvider;
import com.amazon.rabbit.android.data.sync.ItinerarySyncScheduler;
import com.amazon.rabbit.android.data.sync.ItinerarySyncSchedulerImpl;
import com.amazon.rabbit.platform.properties.AppProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItineraryCommonAppProvideModule.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0017J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0017¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/di/ItineraryCommonAppProvideModule;", "", "provideAppPropertiesProvider", "Lcom/amazon/rabbit/android/data/stops/AppPropertiesProvider;", "appProperties", "Lcom/amazon/rabbit/platform/properties/AppProperties;", "provideItinerarySyncScheduler", "Lcom/amazon/rabbit/android/data/sync/ItinerarySyncScheduler;", "impl", "Lcom/amazon/rabbit/android/data/sync/ItinerarySyncSchedulerImpl;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ItineraryCommonAppProvideModule {

    /* JADX INFO: compiled from: ItineraryCommonAppProvideModule.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static AppPropertiesProvider provideAppPropertiesProvider(ItineraryCommonAppProvideModule itineraryCommonAppProvideModule, AppProperties appProperties) {
            Intrinsics.checkNotNullParameter(appProperties, "appProperties");
            return ItineraryCommonAppProvideModule.super.provideAppPropertiesProvider(appProperties);
        }

        @Deprecated
        public static ItinerarySyncScheduler provideItinerarySyncScheduler(ItineraryCommonAppProvideModule itineraryCommonAppProvideModule, ItinerarySyncSchedulerImpl impl) {
            Intrinsics.checkNotNullParameter(impl, "impl");
            return ItineraryCommonAppProvideModule.super.provideItinerarySyncScheduler(impl);
        }
    }

    default AppPropertiesProvider provideAppPropertiesProvider(AppProperties appProperties) {
        Intrinsics.checkNotNullParameter(appProperties, "appProperties");
        return new AppPropertiesProvider(appProperties) { // from class: com.amazon.rabbit.android.di.ItineraryCommonAppProvideModule.provideAppPropertiesProvider.1
            private final boolean isDebug;

            {
                this.isDebug = appProperties.isDebug();
            }

            @Override // com.amazon.rabbit.android.data.stops.AppPropertiesProvider
            /* JADX INFO: renamed from: isDebug, reason: from getter */
            public boolean getIsDebug() {
                return this.isDebug;
            }
        };
    }

    default ItinerarySyncScheduler provideItinerarySyncScheduler(ItinerarySyncSchedulerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
