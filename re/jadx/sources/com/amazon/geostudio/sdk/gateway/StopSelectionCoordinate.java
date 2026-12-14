package com.amazon.geostudio.sdk.gateway;

import androidx.fragment.app.BackStackRecord$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.android.gms.internal.clearcut.zzbe$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: StopSelectionSnapshot.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/amazon/geostudio/sdk/gateway/StopSelectionCoordinate;", "", "latitude", "", "longitude", "<init>", "(DD)V", "getLatitude", "()D", "getLongitude", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StopSelectionCoordinate {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final double latitude;
    private final double longitude;

    /* JADX INFO: compiled from: StopSelectionSnapshot.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudio/sdk/gateway/StopSelectionCoordinate$Companion;", "", "<init>", "()V", "create", "Lcom/amazon/geostudio/sdk/gateway/StopSelectionCoordinate;", "latitude", "", "longitude", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final StopSelectionCoordinate create(double latitude, double longitude) {
            if (Math.abs(latitude) > Double.MAX_VALUE || Math.abs(longitude) > Double.MAX_VALUE || -90.0d > latitude || latitude > 90.0d || -180.0d > longitude || longitude > 180.0d) {
                return null;
            }
            return new StopSelectionCoordinate(latitude, longitude);
        }
    }

    public StopSelectionCoordinate(double d2, double d3) {
        this.latitude = d2;
        this.longitude = d3;
    }

    public static /* synthetic */ StopSelectionCoordinate copy$default(StopSelectionCoordinate stopSelectionCoordinate, double d2, double d3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d2 = stopSelectionCoordinate.latitude;
        }
        if ((i2 & 2) != 0) {
            d3 = stopSelectionCoordinate.longitude;
        }
        return stopSelectionCoordinate.copy(d2, d3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getLongitude() {
        return this.longitude;
    }

    public final StopSelectionCoordinate copy(double latitude, double longitude) {
        return new StopSelectionCoordinate(latitude, longitude);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StopSelectionCoordinate)) {
            return false;
        }
        StopSelectionCoordinate stopSelectionCoordinate = (StopSelectionCoordinate) other;
        return Double.compare(this.latitude, stopSelectionCoordinate.latitude) == 0 && Double.compare(this.longitude, stopSelectionCoordinate.longitude) == 0;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public int hashCode() {
        return Double.hashCode(this.longitude) + (Double.hashCode(this.latitude) * 31);
    }

    public String toString() {
        double d2 = this.latitude;
        return zzbe$$ExternalSyntheticOutline0.m(BackStackRecord$$ExternalSyntheticOutline0.m(d2, "StopSelectionCoordinate(latitude=", ", longitude="), this.longitude, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
