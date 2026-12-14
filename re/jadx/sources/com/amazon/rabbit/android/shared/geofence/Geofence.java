package com.amazon.rabbit.android.shared.geofence;

import a.G$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.BackStackRecord$$ExternalSyntheticOutline0;
import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.crypto.tink.aead.AesGcmSivProtoSerialization$$ExternalSyntheticLambda1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Geofence.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/shared/geofence/Geofence;", "", "latitude", "", "longitude", "radius", "name", "", "<init>", "(DDDLjava/lang/String;)V", "getLatitude", "()D", "getLongitude", "getRadius", "getName", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Geofence {
    public static final int $stable = 0;
    private final double latitude;
    private final double longitude;
    private final String name;
    private final double radius;

    public Geofence(double d2, double d3, double d4, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.latitude = d2;
        this.longitude = d3;
        this.radius = d4;
        this.name = name;
    }

    public /* synthetic */ Geofence(double d2, double d3, double d4, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(d2, d3, d4, (i2 & 8) != 0 ? AesGcmSivProtoSerialization$$ExternalSyntheticLambda1.m("toString(...)") : str);
    }

    public static /* synthetic */ Geofence copy$default(Geofence geofence, double d2, double d3, double d4, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d2 = geofence.latitude;
        }
        double d5 = d2;
        if ((i2 & 2) != 0) {
            d3 = geofence.longitude;
        }
        double d6 = d3;
        if ((i2 & 4) != 0) {
            d4 = geofence.radius;
        }
        double d7 = d4;
        if ((i2 & 8) != 0) {
            str = geofence.name;
        }
        return geofence.copy(d5, d6, d7, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getLongitude() {
        return this.longitude;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getRadius() {
        return this.radius;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final Geofence copy(double latitude, double longitude, double radius, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new Geofence(latitude, longitude, radius, name);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Geofence)) {
            return false;
        }
        Geofence geofence = (Geofence) other;
        return Double.compare(this.latitude, geofence.latitude) == 0 && Double.compare(this.longitude, geofence.longitude) == 0 && Double.compare(this.radius, geofence.radius) == 0 && Intrinsics.areEqual(this.name, geofence.name);
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public final String getName() {
        return this.name;
    }

    public final double getRadius() {
        return this.radius;
    }

    public int hashCode() {
        return this.name.hashCode() + ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.radius, ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.longitude, Double.hashCode(this.latitude) * 31, 31), 31);
    }

    public String toString() {
        double d2 = this.latitude;
        double d3 = this.longitude;
        double d4 = this.radius;
        String str = this.name;
        StringBuilder sbM = BackStackRecord$$ExternalSyntheticOutline0.m(d2, "Geofence(latitude=", ", longitude=");
        sbM.append(d3);
        FtsTableInfo$$ExternalSyntheticOutline0.m(d4, ", radius=", ", name=", sbM);
        return G$$ExternalSyntheticOutline0.m(sbM, str, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
