package com.amazon.rabbit.android.geofence.statemachineutil;

import a.F$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.material.icons.automirrored.filled.ExitToAppKt$$ExternalSyntheticOutline0;
import androidx.fragment.app.BackStackRecord$$ExternalSyntheticOutline0;
import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeocodeModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020\tHÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011¨\u0006\""}, d2 = {"Lcom/amazon/rabbit/android/geofence/statemachineutil/GeocodeModel;", "", "latitude", "", "longitude", "geocodeConfidence", "", "tolerance", "scope", "", "geocodeType", "<init>", "(DDLjava/lang/String;DILjava/lang/String;)V", "getLatitude", "()D", "getLongitude", "getGeocodeConfidence", "()Ljava/lang/String;", "getTolerance", "getScope", "()I", "getGeocodeType", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "RabbitAndroidGeofence-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GeocodeModel {
    private final String geocodeConfidence;
    private final String geocodeType;
    private final double latitude;
    private final double longitude;
    private final int scope;
    private final double tolerance;

    public GeocodeModel(double d2, double d3, String geocodeConfidence, double d4, int i2, String geocodeType) {
        Intrinsics.checkNotNullParameter(geocodeConfidence, "geocodeConfidence");
        Intrinsics.checkNotNullParameter(geocodeType, "geocodeType");
        this.latitude = d2;
        this.longitude = d3;
        this.geocodeConfidence = geocodeConfidence;
        this.tolerance = d4;
        this.scope = i2;
        this.geocodeType = geocodeType;
    }

    public static /* synthetic */ GeocodeModel copy$default(GeocodeModel geocodeModel, double d2, double d3, String str, double d4, int i2, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            d2 = geocodeModel.latitude;
        }
        double d5 = d2;
        if ((i3 & 2) != 0) {
            d3 = geocodeModel.longitude;
        }
        double d6 = d3;
        if ((i3 & 4) != 0) {
            str = geocodeModel.geocodeConfidence;
        }
        return geocodeModel.copy(d5, d6, str, (i3 & 8) != 0 ? geocodeModel.tolerance : d4, (i3 & 16) != 0 ? geocodeModel.scope : i2, (i3 & 32) != 0 ? geocodeModel.geocodeType : str2);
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
    public final String getGeocodeConfidence() {
        return this.geocodeConfidence;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getTolerance() {
        return this.tolerance;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getScope() {
        return this.scope;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getGeocodeType() {
        return this.geocodeType;
    }

    public final GeocodeModel copy(double latitude, double longitude, String geocodeConfidence, double tolerance, int scope, String geocodeType) {
        Intrinsics.checkNotNullParameter(geocodeConfidence, "geocodeConfidence");
        Intrinsics.checkNotNullParameter(geocodeType, "geocodeType");
        return new GeocodeModel(latitude, longitude, geocodeConfidence, tolerance, scope, geocodeType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeocodeModel)) {
            return false;
        }
        GeocodeModel geocodeModel = (GeocodeModel) other;
        return Double.compare(this.latitude, geocodeModel.latitude) == 0 && Double.compare(this.longitude, geocodeModel.longitude) == 0 && Intrinsics.areEqual(this.geocodeConfidence, geocodeModel.geocodeConfidence) && Double.compare(this.tolerance, geocodeModel.tolerance) == 0 && this.scope == geocodeModel.scope && Intrinsics.areEqual(this.geocodeType, geocodeModel.geocodeType);
    }

    public final String getGeocodeConfidence() {
        return this.geocodeConfidence;
    }

    public final String getGeocodeType() {
        return this.geocodeType;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public final int getScope() {
        return this.scope;
    }

    public final double getTolerance() {
        return this.tolerance;
    }

    public int hashCode() {
        return this.geocodeType.hashCode() + F$$ExternalSyntheticOutline0.m(this.scope, ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.tolerance, c$$ExternalSyntheticOutline0.m(ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.longitude, Double.hashCode(this.latitude) * 31, 31), 31, this.geocodeConfidence), 31), 31);
    }

    public String toString() {
        double d2 = this.latitude;
        double d3 = this.longitude;
        String str = this.geocodeConfidence;
        double d4 = this.tolerance;
        int i2 = this.scope;
        String str2 = this.geocodeType;
        StringBuilder sbM = BackStackRecord$$ExternalSyntheticOutline0.m(d2, "GeocodeModel(latitude=", ", longitude=");
        ExitToAppKt$$ExternalSyntheticOutline0.m(d3, ", geocodeConfidence=", str, sbM);
        FtsTableInfo$$ExternalSyntheticOutline0.m(d4, ", tolerance=", ", scope=", sbM);
        sbM.append(i2);
        sbM.append(", geocodeType=");
        sbM.append(str2);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
