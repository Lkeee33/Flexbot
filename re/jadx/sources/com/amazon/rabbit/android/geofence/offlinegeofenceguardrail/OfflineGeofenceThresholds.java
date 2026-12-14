package com.amazon.rabbit.android.geofence.offlinegeofenceguardrail;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: OfflineGeofenceGuardrailsConfigProvider.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0002)*B'\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bB7\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J0\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0014\u0010\u001c\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004J%\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0001¢\u0006\u0002\b(R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u0012\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u0012\u0012\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011R\u001c\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0005\u0010\u0016¨\u0006+"}, d2 = {"Lcom/amazon/rabbit/android/geofence/offlinegeofenceguardrail/OfflineGeofenceThresholds;", "", "distanceToDeliveryPoint", "", "gpsAccuracy", "isEnabled", "", "<init>", "(Ljava/lang/Float;Ljava/lang/Float;Z)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/Float;Ljava/lang/Float;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getDistanceToDeliveryPoint$annotations", "()V", "getDistanceToDeliveryPoint", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getGpsAccuracy$annotations", "getGpsAccuracy", "isEnabled$annotations", "()Z", "component1", "component2", "component3", "copy", "(Ljava/lang/Float;Ljava/lang/Float;Z)Lcom/amazon/rabbit/android/geofence/offlinegeofenceguardrail/OfflineGeofenceThresholds;", "equals", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$RabbitAndroidGeofence_Kotlin_release", "$serializer", "Companion", "RabbitAndroidGeofence-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class OfflineGeofenceThresholds {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Float distanceToDeliveryPoint;
    private final Float gpsAccuracy;
    private final boolean isEnabled;

    /* JADX INFO: compiled from: OfflineGeofenceGuardrailsConfigProvider.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/geofence/offlinegeofenceguardrail/OfflineGeofenceThresholds$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/rabbit/android/geofence/offlinegeofenceguardrail/OfflineGeofenceThresholds;", "RabbitAndroidGeofence-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<OfflineGeofenceThresholds> serializer() {
            return OfflineGeofenceThresholds$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ OfflineGeofenceThresholds(int i2, Float f2, Float f3, boolean z2, SerializationConstructorMarker serializationConstructorMarker) {
        if (4 != (i2 & 4)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 4, OfflineGeofenceThresholds$$serializer.INSTANCE.getDescriptor());
        }
        if ((i2 & 1) == 0) {
            this.distanceToDeliveryPoint = null;
        } else {
            this.distanceToDeliveryPoint = f2;
        }
        if ((i2 & 2) == 0) {
            this.gpsAccuracy = null;
        } else {
            this.gpsAccuracy = f3;
        }
        this.isEnabled = z2;
    }

    public OfflineGeofenceThresholds(Float f2, Float f3, boolean z2) {
        this.distanceToDeliveryPoint = f2;
        this.gpsAccuracy = f3;
        this.isEnabled = z2;
    }

    public /* synthetic */ OfflineGeofenceThresholds(Float f2, Float f3, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : f2, (i2 & 2) != 0 ? null : f3, z2);
    }

    public static /* synthetic */ OfflineGeofenceThresholds copy$default(OfflineGeofenceThresholds offlineGeofenceThresholds, Float f2, Float f3, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f2 = offlineGeofenceThresholds.distanceToDeliveryPoint;
        }
        if ((i2 & 2) != 0) {
            f3 = offlineGeofenceThresholds.gpsAccuracy;
        }
        if ((i2 & 4) != 0) {
            z2 = offlineGeofenceThresholds.isEnabled;
        }
        return offlineGeofenceThresholds.copy(f2, f3, z2);
    }

    public static /* synthetic */ void getDistanceToDeliveryPoint$annotations() {
    }

    public static /* synthetic */ void getGpsAccuracy$annotations() {
    }

    public static /* synthetic */ void isEnabled$annotations() {
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$RabbitAndroidGeofence_Kotlin_release(OfflineGeofenceThresholds self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.distanceToDeliveryPoint != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, FloatSerializer.INSTANCE, self.distanceToDeliveryPoint);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.gpsAccuracy != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, FloatSerializer.INSTANCE, self.gpsAccuracy);
        }
        output.encodeBooleanElement(serialDesc, 2, self.isEnabled);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Float getDistanceToDeliveryPoint() {
        return this.distanceToDeliveryPoint;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Float getGpsAccuracy() {
        return this.gpsAccuracy;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    public final OfflineGeofenceThresholds copy(Float distanceToDeliveryPoint, Float gpsAccuracy, boolean isEnabled) {
        return new OfflineGeofenceThresholds(distanceToDeliveryPoint, gpsAccuracy, isEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfflineGeofenceThresholds)) {
            return false;
        }
        OfflineGeofenceThresholds offlineGeofenceThresholds = (OfflineGeofenceThresholds) other;
        return Intrinsics.areEqual((Object) this.distanceToDeliveryPoint, (Object) offlineGeofenceThresholds.distanceToDeliveryPoint) && Intrinsics.areEqual((Object) this.gpsAccuracy, (Object) offlineGeofenceThresholds.gpsAccuracy) && this.isEnabled == offlineGeofenceThresholds.isEnabled;
    }

    public final Float getDistanceToDeliveryPoint() {
        return this.distanceToDeliveryPoint;
    }

    public final Float getGpsAccuracy() {
        return this.gpsAccuracy;
    }

    public int hashCode() {
        Float f2 = this.distanceToDeliveryPoint;
        int iHashCode = (f2 == null ? 0 : f2.hashCode()) * 31;
        Float f3 = this.gpsAccuracy;
        return Boolean.hashCode(this.isEnabled) + ((iHashCode + (f3 != null ? f3.hashCode() : 0)) * 31);
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    public String toString() {
        Float f2 = this.distanceToDeliveryPoint;
        Float f3 = this.gpsAccuracy;
        boolean z2 = this.isEnabled;
        StringBuilder sb = new StringBuilder("OfflineGeofenceThresholds(distanceToDeliveryPoint=");
        sb.append(f2);
        sb.append(", gpsAccuracy=");
        sb.append(f3);
        sb.append(", isEnabled=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
