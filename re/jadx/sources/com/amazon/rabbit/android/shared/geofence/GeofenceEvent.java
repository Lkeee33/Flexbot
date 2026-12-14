package com.amazon.rabbit.android.shared.geofence;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeofenceEvent.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/shared/geofence/GeofenceEvent;", "", "geofenceEventType", "Lcom/amazon/rabbit/android/shared/geofence/GeofenceEventType;", "geofence", "Lcom/amazon/rabbit/android/shared/geofence/Geofence;", "<init>", "(Lcom/amazon/rabbit/android/shared/geofence/GeofenceEventType;Lcom/amazon/rabbit/android/shared/geofence/Geofence;)V", "getGeofenceEventType", "()Lcom/amazon/rabbit/android/shared/geofence/GeofenceEventType;", "getGeofence", "()Lcom/amazon/rabbit/android/shared/geofence/Geofence;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GeofenceEvent {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Geofence geofence;
    private final GeofenceEventType geofenceEventType;

    /* JADX INFO: compiled from: GeofenceEvent.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/shared/geofence/GeofenceEvent$Companion;", "", "<init>", "()V", "entered", "Lcom/amazon/rabbit/android/shared/geofence/GeofenceEvent;", "geofence", "Lcom/amazon/rabbit/android/shared/geofence/Geofence;", "exited", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GeofenceEvent entered(Geofence geofence) {
            Intrinsics.checkNotNullParameter(geofence, "geofence");
            return new GeofenceEvent(GeofenceEventType.ENTERED, geofence);
        }

        public final GeofenceEvent exited(Geofence geofence) {
            Intrinsics.checkNotNullParameter(geofence, "geofence");
            return new GeofenceEvent(GeofenceEventType.EXITED, geofence);
        }
    }

    public GeofenceEvent(GeofenceEventType geofenceEventType, Geofence geofence) {
        Intrinsics.checkNotNullParameter(geofenceEventType, "geofenceEventType");
        Intrinsics.checkNotNullParameter(geofence, "geofence");
        this.geofenceEventType = geofenceEventType;
        this.geofence = geofence;
    }

    public static /* synthetic */ GeofenceEvent copy$default(GeofenceEvent geofenceEvent, GeofenceEventType geofenceEventType, Geofence geofence, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            geofenceEventType = geofenceEvent.geofenceEventType;
        }
        if ((i2 & 2) != 0) {
            geofence = geofenceEvent.geofence;
        }
        return geofenceEvent.copy(geofenceEventType, geofence);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GeofenceEventType getGeofenceEventType() {
        return this.geofenceEventType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Geofence getGeofence() {
        return this.geofence;
    }

    public final GeofenceEvent copy(GeofenceEventType geofenceEventType, Geofence geofence) {
        Intrinsics.checkNotNullParameter(geofenceEventType, "geofenceEventType");
        Intrinsics.checkNotNullParameter(geofence, "geofence");
        return new GeofenceEvent(geofenceEventType, geofence);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeofenceEvent)) {
            return false;
        }
        GeofenceEvent geofenceEvent = (GeofenceEvent) other;
        return this.geofenceEventType == geofenceEvent.geofenceEventType && Intrinsics.areEqual(this.geofence, geofenceEvent.geofence);
    }

    public final Geofence getGeofence() {
        return this.geofence;
    }

    public final GeofenceEventType getGeofenceEventType() {
        return this.geofenceEventType;
    }

    public int hashCode() {
        return this.geofence.hashCode() + (this.geofenceEventType.hashCode() * 31);
    }

    public String toString() {
        return "GeofenceEvent(geofenceEventType=" + this.geofenceEventType + ", geofence=" + this.geofence + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
