package com.amazon.rabbit.android.geofence.offlinegeofenceguardrail;

import com.amazon.rabbit.android.delivery.util.StandardDeliveryMetrics;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OfflineGeofenceGuardrailsConfigProvider.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00062\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/geofence/offlinegeofenceguardrail/OfflineGeofenceGuardrails;", "", "<init>", "()V", StandardDeliveryMetrics.NONE, "Thresholds", "Companion", "Lcom/amazon/rabbit/android/geofence/offlinegeofenceguardrail/OfflineGeofenceGuardrails$None;", "Lcom/amazon/rabbit/android/geofence/offlinegeofenceguardrail/OfflineGeofenceGuardrails$Thresholds;", "RabbitAndroidGeofence-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class OfflineGeofenceGuardrails {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: OfflineGeofenceGuardrailsConfigProvider.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/geofence/offlinegeofenceguardrail/OfflineGeofenceGuardrails$Companion;", "", "<init>", "()V", "from", "Lcom/amazon/rabbit/android/geofence/offlinegeofenceguardrail/OfflineGeofenceGuardrails;", "featureThreshold", "Lcom/amazon/rabbit/android/geofence/offlinegeofenceguardrail/OfflineGeofenceThresholds;", "RabbitAndroidGeofence-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final OfflineGeofenceGuardrails from(OfflineGeofenceThresholds featureThreshold) {
            Intrinsics.checkNotNullParameter(featureThreshold, "featureThreshold");
            if (!featureThreshold.isEnabled()) {
                return None.INSTANCE;
            }
            if (featureThreshold.getDistanceToDeliveryPoint() != null && featureThreshold.getGpsAccuracy() != null) {
                return new Thresholds(featureThreshold.getDistanceToDeliveryPoint().floatValue(), featureThreshold.getGpsAccuracy().floatValue());
            }
            RLog.w(Companion.class.getSimpleName(), "Missing threshold values:distance=" + featureThreshold.getDistanceToDeliveryPoint() + ",accuracy=" + featureThreshold.getGpsAccuracy(), (Throwable) null);
            return None.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: OfflineGeofenceGuardrailsConfigProvider.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/geofence/offlinegeofenceguardrail/OfflineGeofenceGuardrails$None;", "Lcom/amazon/rabbit/android/geofence/offlinegeofenceguardrail/OfflineGeofenceGuardrails;", "<init>", "()V", "RabbitAndroidGeofence-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class None extends OfflineGeofenceGuardrails {
        public static final None INSTANCE = new None();

        private None() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: OfflineGeofenceGuardrailsConfigProvider.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/geofence/offlinegeofenceguardrail/OfflineGeofenceGuardrails$Thresholds;", "Lcom/amazon/rabbit/android/geofence/offlinegeofenceguardrail/OfflineGeofenceGuardrails;", "distanceToDeliveryPointThreshold", "", "gpsAccuracyThreshold", "<init>", "(FF)V", "getDistanceToDeliveryPointThreshold", "()F", "getGpsAccuracyThreshold", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidGeofence-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Thresholds extends OfflineGeofenceGuardrails {
        private final float distanceToDeliveryPointThreshold;
        private final float gpsAccuracyThreshold;

        public Thresholds(float f2, float f3) {
            super(null);
            this.distanceToDeliveryPointThreshold = f2;
            this.gpsAccuracyThreshold = f3;
        }

        public static /* synthetic */ Thresholds copy$default(Thresholds thresholds, float f2, float f3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                f2 = thresholds.distanceToDeliveryPointThreshold;
            }
            if ((i2 & 2) != 0) {
                f3 = thresholds.gpsAccuracyThreshold;
            }
            return thresholds.copy(f2, f3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final float getDistanceToDeliveryPointThreshold() {
            return this.distanceToDeliveryPointThreshold;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final float getGpsAccuracyThreshold() {
            return this.gpsAccuracyThreshold;
        }

        public final Thresholds copy(float distanceToDeliveryPointThreshold, float gpsAccuracyThreshold) {
            return new Thresholds(distanceToDeliveryPointThreshold, gpsAccuracyThreshold);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Thresholds)) {
                return false;
            }
            Thresholds thresholds = (Thresholds) other;
            return Float.compare(this.distanceToDeliveryPointThreshold, thresholds.distanceToDeliveryPointThreshold) == 0 && Float.compare(this.gpsAccuracyThreshold, thresholds.gpsAccuracyThreshold) == 0;
        }

        public final float getDistanceToDeliveryPointThreshold() {
            return this.distanceToDeliveryPointThreshold;
        }

        public final float getGpsAccuracyThreshold() {
            return this.gpsAccuracyThreshold;
        }

        public int hashCode() {
            return Float.hashCode(this.gpsAccuracyThreshold) + (Float.hashCode(this.distanceToDeliveryPointThreshold) * 31);
        }

        public String toString() {
            return "Thresholds(distanceToDeliveryPointThreshold=" + this.distanceToDeliveryPointThreshold + ", gpsAccuracyThreshold=" + this.gpsAccuracyThreshold + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private OfflineGeofenceGuardrails() {
    }

    public /* synthetic */ OfflineGeofenceGuardrails(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
