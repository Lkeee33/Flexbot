package com.amazon.rabbit.android.data.remoteconfig;

import com.amazon.rabbit.android.business.swa.containers.controllers.ShipperContainerMessagePayload;
import com.amazon.rabbit.android.log.RLog;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RemoteConfigFacade.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u001a\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u001c\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u001a\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007H'J\u0017\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0004\u001a\u00020\u0005H&¢\u0006\u0002\u0010\u000eJ!\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0002\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0011H\u0016J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00112\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u001a\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00112\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u001c\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u00112\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u001a\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00112\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0017J\u0017\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0004\u001a\u00020\u0011H\u0016¢\u0006\u0002\u0010\u0012J!\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0004\u001a\u00020\u00112\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0002\u0010\u0013J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u0011H\u0016J\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u00112\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;", "", "isFeatureEnabled", "", "feature", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteFeature;", "isoCountry", "", "isFeatureEnabledAvoidWeblab", "getStringAvoidWeblab", "isFeatureEnabledForServiceArea", ShipperContainerMessagePayload.SERVICE_AREA_ID, "getDoubleValue", "", "(Lcom/amazon/rabbit/android/data/remoteconfig/RemoteFeature;)Ljava/lang/Double;", "(Lcom/amazon/rabbit/android/data/remoteconfig/RemoteFeature;Ljava/lang/String;)Ljava/lang/Double;", "getString", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "(Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;)Ljava/lang/Double;", "(Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;Ljava/lang/String;)Ljava/lang/Double;", "update", "", "RabbitAndroidRemoteConfig-Public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RemoteConfigFacade {

    /* JADX INFO: compiled from: RemoteConfigFacade.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static Double getDoubleValue(RemoteConfigFacade remoteConfigFacade, RemoteConfigId feature) {
            Intrinsics.checkNotNullParameter(feature, "feature");
            return RemoteConfigFacade.super.getDoubleValue(feature);
        }

        @Deprecated
        public static Double getDoubleValue(RemoteConfigFacade remoteConfigFacade, RemoteConfigId feature, String str) {
            Intrinsics.checkNotNullParameter(feature, "feature");
            return RemoteConfigFacade.super.getDoubleValue(feature, str);
        }

        @Deprecated
        public static String getString(RemoteConfigFacade remoteConfigFacade, RemoteConfigId feature) {
            Intrinsics.checkNotNullParameter(feature, "feature");
            return RemoteConfigFacade.super.getString(feature);
        }

        @Deprecated
        public static String getString(RemoteConfigFacade remoteConfigFacade, RemoteConfigId feature, String str) {
            Intrinsics.checkNotNullParameter(feature, "feature");
            return RemoteConfigFacade.super.getString(feature, str);
        }

        @Deprecated
        public static String getStringAvoidWeblab(RemoteConfigFacade remoteConfigFacade, RemoteConfigId feature, String str) {
            Intrinsics.checkNotNullParameter(feature, "feature");
            return RemoteConfigFacade.super.getStringAvoidWeblab(feature, str);
        }

        @Deprecated
        public static String getStringAvoidWeblab(RemoteConfigFacade remoteConfigFacade, RemoteFeature feature, String str) {
            Intrinsics.checkNotNullParameter(feature, "feature");
            return RemoteConfigFacade.super.getStringAvoidWeblab(feature, str);
        }

        @Deprecated
        public static boolean isFeatureEnabled(RemoteConfigFacade remoteConfigFacade, RemoteConfigId feature) {
            Intrinsics.checkNotNullParameter(feature, "feature");
            return RemoteConfigFacade.super.isFeatureEnabled(feature);
        }

        @Deprecated
        public static boolean isFeatureEnabled(RemoteConfigFacade remoteConfigFacade, RemoteConfigId feature, String str) {
            Intrinsics.checkNotNullParameter(feature, "feature");
            return RemoteConfigFacade.super.isFeatureEnabled(feature, str);
        }

        @Deprecated
        public static boolean isFeatureEnabledAvoidWeblab(RemoteConfigFacade remoteConfigFacade, RemoteConfigId feature, String str) {
            Intrinsics.checkNotNullParameter(feature, "feature");
            return RemoteConfigFacade.super.isFeatureEnabledAvoidWeblab(feature, str);
        }

        @Deprecated
        public static boolean isFeatureEnabledAvoidWeblab(RemoteConfigFacade remoteConfigFacade, RemoteFeature feature, String str) {
            Intrinsics.checkNotNullParameter(feature, "feature");
            return RemoteConfigFacade.super.isFeatureEnabledAvoidWeblab(feature, str);
        }

        @Deprecated
        @Deprecated
        public static boolean isFeatureEnabledForServiceArea(RemoteConfigFacade remoteConfigFacade, RemoteConfigId feature, String str) {
            Intrinsics.checkNotNullParameter(feature, "feature");
            return RemoteConfigFacade.super.isFeatureEnabledForServiceArea(feature, str);
        }

        @Deprecated
        public static void update(RemoteConfigFacade remoteConfigFacade) {
            RemoteConfigFacade.super.update();
        }
    }

    default Double getDoubleValue(RemoteConfigId feature) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        if (feature instanceof RemoteFeature) {
            return getDoubleValue((RemoteFeature) feature);
        }
        return null;
    }

    default Double getDoubleValue(RemoteConfigId feature, String isoCountry) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        if (feature instanceof RemoteFeature) {
            return getDoubleValue((RemoteFeature) feature, isoCountry);
        }
        return null;
    }

    Double getDoubleValue(RemoteFeature feature);

    Double getDoubleValue(RemoteFeature feature, String isoCountry);

    default String getString(RemoteConfigId feature) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        if (feature instanceof RemoteFeature) {
            return getString((RemoteFeature) feature);
        }
        return null;
    }

    default String getString(RemoteConfigId feature, String isoCountry) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        if (feature instanceof RemoteFeature) {
            return getString((RemoteFeature) feature, isoCountry);
        }
        return null;
    }

    String getString(RemoteFeature feature);

    String getString(RemoteFeature feature, String isoCountry);

    default String getStringAvoidWeblab(RemoteConfigId feature, String isoCountry) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        if (feature instanceof RemoteFeature) {
            return getStringAvoidWeblab((RemoteFeature) feature, isoCountry);
        }
        return null;
    }

    default String getStringAvoidWeblab(RemoteFeature feature, String isoCountry) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        return null;
    }

    default boolean isFeatureEnabled(RemoteConfigId feature) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        if (feature instanceof RemoteFeature) {
            return isFeatureEnabled((RemoteFeature) feature);
        }
        return false;
    }

    default boolean isFeatureEnabled(RemoteConfigId feature, String isoCountry) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        if (feature instanceof RemoteFeature) {
            return isFeatureEnabled((RemoteFeature) feature, isoCountry);
        }
        return false;
    }

    boolean isFeatureEnabled(RemoteFeature feature);

    boolean isFeatureEnabled(RemoteFeature feature, String isoCountry);

    default boolean isFeatureEnabledAvoidWeblab(RemoteConfigId feature, String isoCountry) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        if (feature instanceof RemoteFeature) {
            return isFeatureEnabledAvoidWeblab((RemoteFeature) feature, isoCountry);
        }
        return false;
    }

    default boolean isFeatureEnabledAvoidWeblab(RemoteFeature feature, String isoCountry) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        return false;
    }

    @Deprecated
    default boolean isFeatureEnabledForServiceArea(RemoteConfigId feature, String serviceAreaId) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        if (feature instanceof RemoteFeature) {
            return isFeatureEnabledForServiceArea((RemoteFeature) feature, serviceAreaId);
        }
        return false;
    }

    @Deprecated
    boolean isFeatureEnabledForServiceArea(RemoteFeature feature, String serviceAreaId);

    default void update() {
        RLog.wtf("RemoteConfigFacade", "This method needs to be executed only from RemoteConfigFacadeDelegate", (Throwable) null);
    }
}
