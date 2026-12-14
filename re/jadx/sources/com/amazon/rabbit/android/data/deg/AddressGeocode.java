package com.amazon.rabbit.android.data.deg;

import androidx.fragment.app.BackStackRecord$$ExternalSyntheticOutline0;
import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlinx.serialization.Serializable;

/* JADX INFO: compiled from: AddressGeocode.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/data/deg/AddressGeocode;", "", "latitude", "", "longitude", "scope", "", "<init>", "(DDI)V", "getLatitude", "()D", "getLongitude", "getScope", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class AddressGeocode {
    private final double latitude;
    private final double longitude;
    private final int scope;

    public AddressGeocode(double d2, double d3, int i2) {
        this.latitude = d2;
        this.longitude = d3;
        this.scope = i2;
    }

    public static /* synthetic */ AddressGeocode copy$default(AddressGeocode addressGeocode, double d2, double d3, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            d2 = addressGeocode.latitude;
        }
        double d4 = d2;
        if ((i3 & 2) != 0) {
            d3 = addressGeocode.longitude;
        }
        double d5 = d3;
        if ((i3 & 4) != 0) {
            i2 = addressGeocode.scope;
        }
        return addressGeocode.copy(d4, d5, i2);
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
    public final int getScope() {
        return this.scope;
    }

    public final AddressGeocode copy(double latitude, double longitude, int scope) {
        return new AddressGeocode(latitude, longitude, scope);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddressGeocode)) {
            return false;
        }
        AddressGeocode addressGeocode = (AddressGeocode) other;
        return Double.compare(this.latitude, addressGeocode.latitude) == 0 && Double.compare(this.longitude, addressGeocode.longitude) == 0 && this.scope == addressGeocode.scope;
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

    public int hashCode() {
        return Integer.hashCode(this.scope) + ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.longitude, Double.hashCode(this.latitude) * 31, 31);
    }

    public String toString() {
        double d2 = this.latitude;
        double d3 = this.longitude;
        int i2 = this.scope;
        StringBuilder sbM = BackStackRecord$$ExternalSyntheticOutline0.m(d2, "AddressGeocode(latitude=", ", longitude=");
        sbM.append(d3);
        sbM.append(", scope=");
        sbM.append(i2);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
