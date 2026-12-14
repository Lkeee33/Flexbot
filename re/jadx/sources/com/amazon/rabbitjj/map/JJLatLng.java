package com.amazon.rabbitjj.map;

import androidx.fragment.app.BackStackRecord$$ExternalSyntheticOutline0;
import com.amazon.flex.scheduling.offers.offerdetails.OfferGroupMetricKeys;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.android.gms.internal.clearcut.zzbe$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: MapSnapshotProvider.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B)\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001e\u0010\u0007\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u001e\u0010\b\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbitjj/map/JJLatLng;", "", "latitude", "", "longitude", "<init>", "(DD)V", "bearing", "accuracy", "(DDDD)V", "getLatitude", "()D", "getLongitude", "value", "getBearing", "getAccuracy", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class JJLatLng {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final JJLatLng EMPTY = new JJLatLng(0.0d, 0.0d);
    private double accuracy;
    private double bearing;
    private final double latitude;
    private final double longitude;

    /* JADX INFO: compiled from: MapSnapshotProvider.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbitjj/map/JJLatLng$Companion;", "", "<init>", "()V", OfferGroupMetricKeys.EMPTY, "Lcom/amazon/rabbitjj/map/JJLatLng;", "getEMPTY", "()Lcom/amazon/rabbitjj/map/JJLatLng;", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final JJLatLng getEMPTY() {
            return JJLatLng.EMPTY;
        }
    }

    public JJLatLng(double d2, double d3) {
        this.latitude = d2;
        this.longitude = d3;
    }

    public JJLatLng(double d2, double d3, double d4, double d5) {
        this(d2, d3);
        this.bearing = d4;
        this.accuracy = d5;
    }

    public static /* synthetic */ JJLatLng copy$default(JJLatLng jJLatLng, double d2, double d3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d2 = jJLatLng.latitude;
        }
        if ((i2 & 2) != 0) {
            d3 = jJLatLng.longitude;
        }
        return jJLatLng.copy(d2, d3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getLongitude() {
        return this.longitude;
    }

    public final JJLatLng copy(double latitude, double longitude) {
        return new JJLatLng(latitude, longitude);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JJLatLng)) {
            return false;
        }
        JJLatLng jJLatLng = (JJLatLng) other;
        return Double.compare(this.latitude, jJLatLng.latitude) == 0 && Double.compare(this.longitude, jJLatLng.longitude) == 0;
    }

    public final double getAccuracy() {
        return this.accuracy;
    }

    public final double getBearing() {
        return this.bearing;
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
        return zzbe$$ExternalSyntheticOutline0.m(BackStackRecord$$ExternalSyntheticOutline0.m(d2, "JJLatLng(latitude=", ", longitude="), this.longitude, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
