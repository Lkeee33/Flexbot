package com.amazon.maps.engagement.model.places;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlacesFeatureSpecificData.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JA\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/amazon/maps/engagement/model/places/PlacesFeatureSpecificData;", "", "addressId", "", "marketplaceId", "scannableId", "referenceId", PlaceEnrichmentDaoImpl.COL_PLACE_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAddressId", "()Ljava/lang/String;", "getMarketplaceId", "getScannableId", "getReferenceId", "getPlaceId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "MapsEngagementAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlacesFeatureSpecificData {
    private final String addressId;
    private final String marketplaceId;
    private final String placeId;
    private final String referenceId;
    private final String scannableId;

    public PlacesFeatureSpecificData(String addressId, String marketplaceId, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(marketplaceId, "marketplaceId");
        this.addressId = addressId;
        this.marketplaceId = marketplaceId;
        this.scannableId = str;
        this.referenceId = str2;
        this.placeId = str3;
    }

    public /* synthetic */ PlacesFeatureSpecificData(String str, String str2, String str3, String str4, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5);
    }

    public static /* synthetic */ PlacesFeatureSpecificData copy$default(PlacesFeatureSpecificData placesFeatureSpecificData, String str, String str2, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = placesFeatureSpecificData.addressId;
        }
        if ((i2 & 2) != 0) {
            str2 = placesFeatureSpecificData.marketplaceId;
        }
        if ((i2 & 4) != 0) {
            str3 = placesFeatureSpecificData.scannableId;
        }
        if ((i2 & 8) != 0) {
            str4 = placesFeatureSpecificData.referenceId;
        }
        if ((i2 & 16) != 0) {
            str5 = placesFeatureSpecificData.placeId;
        }
        String str6 = str5;
        String str7 = str3;
        return placesFeatureSpecificData.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMarketplaceId() {
        return this.marketplaceId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getScannableId() {
        return this.scannableId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getReferenceId() {
        return this.referenceId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPlaceId() {
        return this.placeId;
    }

    public final PlacesFeatureSpecificData copy(String addressId, String marketplaceId, String scannableId, String referenceId, String placeId) {
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(marketplaceId, "marketplaceId");
        return new PlacesFeatureSpecificData(addressId, marketplaceId, scannableId, referenceId, placeId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlacesFeatureSpecificData)) {
            return false;
        }
        PlacesFeatureSpecificData placesFeatureSpecificData = (PlacesFeatureSpecificData) other;
        return Intrinsics.areEqual(this.addressId, placesFeatureSpecificData.addressId) && Intrinsics.areEqual(this.marketplaceId, placesFeatureSpecificData.marketplaceId) && Intrinsics.areEqual(this.scannableId, placesFeatureSpecificData.scannableId) && Intrinsics.areEqual(this.referenceId, placesFeatureSpecificData.referenceId) && Intrinsics.areEqual(this.placeId, placesFeatureSpecificData.placeId);
    }

    public final String getAddressId() {
        return this.addressId;
    }

    public final String getMarketplaceId() {
        return this.marketplaceId;
    }

    public final String getPlaceId() {
        return this.placeId;
    }

    public final String getReferenceId() {
        return this.referenceId;
    }

    public final String getScannableId() {
        return this.scannableId;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.addressId.hashCode() * 31, 31, this.marketplaceId);
        String str = this.scannableId;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.referenceId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.placeId;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        String str = this.addressId;
        String str2 = this.marketplaceId;
        String str3 = this.scannableId;
        String str4 = this.referenceId;
        String str5 = this.placeId;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("PlacesFeatureSpecificData(addressId=", str, ", marketplaceId=", str2, ", scannableId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", referenceId=", str4, ", placeId=");
        return G$$ExternalSyntheticOutline0.m(sbM, str5, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
