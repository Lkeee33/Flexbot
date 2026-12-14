package com.amazon.geostudio.sdk.gateway;

import android.util.Log;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IncidentContextSnapshot.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB%\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0010J2\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÀ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010¨\u0006 "}, d2 = {"Lcom/amazon/geostudio/sdk/gateway/IncidentReporterLocation;", "", "coordinate", "Lcom/amazon/geostudio/sdk/gateway/StopSelectionCoordinate;", "horizontalAccuracyMeters", "", "capturedAtMillis", "", "<init>", "(Lcom/amazon/geostudio/sdk/gateway/StopSelectionCoordinate;Ljava/lang/Double;Ljava/lang/Long;)V", "getCoordinate", "()Lcom/amazon/geostudio/sdk/gateway/StopSelectionCoordinate;", "getHorizontalAccuracyMeters", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getCapturedAtMillis", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "copy", "copy$GeoStudioAndroidSDK_release", "(Lcom/amazon/geostudio/sdk/gateway/StopSelectionCoordinate;Ljava/lang/Double;Ljava/lang/Long;)Lcom/amazon/geostudio/sdk/gateway/IncidentReporterLocation;", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class IncidentReporterLocation {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "IncidentReporterLocation";
    private final Long capturedAtMillis;
    private final StopSelectionCoordinate coordinate;
    private final Double horizontalAccuracyMeters;

    /* JADX INFO: compiled from: IncidentContextSnapshot.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/amazon/geostudio/sdk/gateway/IncidentReporterLocation$Companion;", "", "<init>", "()V", "TAG", "", "create", "Lcom/amazon/geostudio/sdk/gateway/IncidentReporterLocation;", "latitude", "", "longitude", "horizontalAccuracyMeters", "capturedAtMillis", "", "(DDLjava/lang/Double;Ljava/lang/Long;)Lcom/amazon/geostudio/sdk/gateway/IncidentReporterLocation;", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ IncidentReporterLocation create$default(Companion companion, double d2, double d3, Double d4, Long l2, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                d4 = null;
            }
            if ((i2 & 8) != 0) {
                l2 = null;
            }
            return companion.create(d2, d3, d4, l2);
        }

        /* JADX WARN: Code duplicated, block: B:12:0x002b  */
        public final IncidentReporterLocation create(double latitude, double longitude, Double horizontalAccuracyMeters, Long capturedAtMillis) {
            StopSelectionCoordinate stopSelectionCoordinateCreate = StopSelectionCoordinate.INSTANCE.create(latitude, longitude);
            if (stopSelectionCoordinateCreate == null) {
                Log.e(IncidentReporterLocation.TAG, "incident_context_snapshot: rejected out-of-range location");
                return null;
            }
            if (horizontalAccuracyMeters != null) {
                double dDoubleValue = horizontalAccuracyMeters.doubleValue();
                if (Math.abs(dDoubleValue) > Double.MAX_VALUE || dDoubleValue <= 0.0d) {
                    horizontalAccuracyMeters = null;
                }
            } else {
                horizontalAccuracyMeters = null;
            }
            return new IncidentReporterLocation(stopSelectionCoordinateCreate, horizontalAccuracyMeters, capturedAtMillis);
        }
    }

    public IncidentReporterLocation(StopSelectionCoordinate coordinate, Double d2, Long l2) {
        Intrinsics.checkNotNullParameter(coordinate, "coordinate");
        this.coordinate = coordinate;
        this.horizontalAccuracyMeters = d2;
        this.capturedAtMillis = l2;
    }

    public static /* synthetic */ IncidentReporterLocation copy$GeoStudioAndroidSDK_release$default(IncidentReporterLocation incidentReporterLocation, StopSelectionCoordinate stopSelectionCoordinate, Double d2, Long l2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            stopSelectionCoordinate = incidentReporterLocation.coordinate;
        }
        if ((i2 & 2) != 0) {
            d2 = incidentReporterLocation.horizontalAccuracyMeters;
        }
        if ((i2 & 4) != 0) {
            l2 = incidentReporterLocation.capturedAtMillis;
        }
        return incidentReporterLocation.copy$GeoStudioAndroidSDK_release(stopSelectionCoordinate, d2, l2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final StopSelectionCoordinate getCoordinate() {
        return this.coordinate;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getHorizontalAccuracyMeters() {
        return this.horizontalAccuracyMeters;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getCapturedAtMillis() {
        return this.capturedAtMillis;
    }

    public final IncidentReporterLocation copy$GeoStudioAndroidSDK_release(StopSelectionCoordinate coordinate, Double horizontalAccuracyMeters, Long capturedAtMillis) {
        Intrinsics.checkNotNullParameter(coordinate, "coordinate");
        return new IncidentReporterLocation(coordinate, horizontalAccuracyMeters, capturedAtMillis);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IncidentReporterLocation)) {
            return false;
        }
        IncidentReporterLocation incidentReporterLocation = (IncidentReporterLocation) other;
        return Intrinsics.areEqual(this.coordinate, incidentReporterLocation.coordinate) && Intrinsics.areEqual((Object) this.horizontalAccuracyMeters, (Object) incidentReporterLocation.horizontalAccuracyMeters) && Intrinsics.areEqual(this.capturedAtMillis, incidentReporterLocation.capturedAtMillis);
    }

    public final Long getCapturedAtMillis() {
        return this.capturedAtMillis;
    }

    public final StopSelectionCoordinate getCoordinate() {
        return this.coordinate;
    }

    public final Double getHorizontalAccuracyMeters() {
        return this.horizontalAccuracyMeters;
    }

    public int hashCode() {
        int iHashCode = this.coordinate.hashCode() * 31;
        Double d2 = this.horizontalAccuracyMeters;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        Long l2 = this.capturedAtMillis;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public String toString() {
        StopSelectionCoordinate stopSelectionCoordinate = this.coordinate;
        Double d2 = this.horizontalAccuracyMeters;
        Long l2 = this.capturedAtMillis;
        StringBuilder sb = new StringBuilder("IncidentReporterLocation(coordinate=");
        sb.append(stopSelectionCoordinate);
        sb.append(", horizontalAccuracyMeters=");
        sb.append(d2);
        sb.append(", capturedAtMillis=");
        return j$a$$ExternalSyntheticOutline0.m(sb, l2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
