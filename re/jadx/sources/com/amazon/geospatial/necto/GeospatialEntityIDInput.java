package com.amazon.geospatial.necto;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NectoResponseData.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/geospatial/necto/GeospatialEntityIDInput;", "", "addressID", "", "placeID", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAddressID", "()Ljava/lang/String;", "getPlaceID", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GeospatialEntityIDInput {
    private final String addressID;
    private final String placeID;

    public GeospatialEntityIDInput(String str, String str2) {
        this.addressID = str;
        this.placeID = str2;
    }

    public static /* synthetic */ GeospatialEntityIDInput copy$default(GeospatialEntityIDInput geospatialEntityIDInput, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = geospatialEntityIDInput.addressID;
        }
        if ((i2 & 2) != 0) {
            str2 = geospatialEntityIDInput.placeID;
        }
        return geospatialEntityIDInput.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAddressID() {
        return this.addressID;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPlaceID() {
        return this.placeID;
    }

    public final GeospatialEntityIDInput copy(String addressID, String placeID) {
        return new GeospatialEntityIDInput(addressID, placeID);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeospatialEntityIDInput)) {
            return false;
        }
        GeospatialEntityIDInput geospatialEntityIDInput = (GeospatialEntityIDInput) other;
        return Intrinsics.areEqual(this.addressID, geospatialEntityIDInput.addressID) && Intrinsics.areEqual(this.placeID, geospatialEntityIDInput.placeID);
    }

    public final String getAddressID() {
        return this.addressID;
    }

    public final String getPlaceID() {
        return this.placeID;
    }

    public int hashCode() {
        String str = this.addressID;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.placeID;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("GeospatialEntityIDInput(addressID=", this.addressID, ", placeID=", this.placeID, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
