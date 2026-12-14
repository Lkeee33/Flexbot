package com.amazon.rabbit.android.shared.deliveryinstructionfeedback;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoopSpecificData.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/shared/deliveryinstructionfeedback/LoopSpecificData;", "Ljava/io/Serializable;", "scannableId", "", "addressId", "referenceId", PlaceEnrichmentDaoImpl.COL_PLACE_ID, "marketplaceId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getScannableId", "()Ljava/lang/String;", "getAddressId", "getReferenceId", "getPlaceId", "getMarketplaceId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LoopSpecificData implements Serializable {
    public static final int $stable = 0;
    private final String addressId;
    private final String marketplaceId;
    private final String placeId;
    private final String referenceId;
    private final String scannableId;

    public LoopSpecificData(String scannableId, String addressId, String referenceId, String placeId, String marketplaceId) {
        Intrinsics.checkNotNullParameter(scannableId, "scannableId");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(referenceId, "referenceId");
        Intrinsics.checkNotNullParameter(placeId, "placeId");
        Intrinsics.checkNotNullParameter(marketplaceId, "marketplaceId");
        this.scannableId = scannableId;
        this.addressId = addressId;
        this.referenceId = referenceId;
        this.placeId = placeId;
        this.marketplaceId = marketplaceId;
    }

    public static /* synthetic */ LoopSpecificData copy$default(LoopSpecificData loopSpecificData, String str, String str2, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = loopSpecificData.scannableId;
        }
        if ((i2 & 2) != 0) {
            str2 = loopSpecificData.addressId;
        }
        if ((i2 & 4) != 0) {
            str3 = loopSpecificData.referenceId;
        }
        if ((i2 & 8) != 0) {
            str4 = loopSpecificData.placeId;
        }
        if ((i2 & 16) != 0) {
            str5 = loopSpecificData.marketplaceId;
        }
        String str6 = str5;
        String str7 = str3;
        return loopSpecificData.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getScannableId() {
        return this.scannableId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getReferenceId() {
        return this.referenceId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPlaceId() {
        return this.placeId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMarketplaceId() {
        return this.marketplaceId;
    }

    public final LoopSpecificData copy(String scannableId, String addressId, String referenceId, String placeId, String marketplaceId) {
        Intrinsics.checkNotNullParameter(scannableId, "scannableId");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(referenceId, "referenceId");
        Intrinsics.checkNotNullParameter(placeId, "placeId");
        Intrinsics.checkNotNullParameter(marketplaceId, "marketplaceId");
        return new LoopSpecificData(scannableId, addressId, referenceId, placeId, marketplaceId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoopSpecificData)) {
            return false;
        }
        LoopSpecificData loopSpecificData = (LoopSpecificData) other;
        return Intrinsics.areEqual(this.scannableId, loopSpecificData.scannableId) && Intrinsics.areEqual(this.addressId, loopSpecificData.addressId) && Intrinsics.areEqual(this.referenceId, loopSpecificData.referenceId) && Intrinsics.areEqual(this.placeId, loopSpecificData.placeId) && Intrinsics.areEqual(this.marketplaceId, loopSpecificData.marketplaceId);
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
        return this.marketplaceId.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.scannableId.hashCode() * 31, 31, this.addressId), 31, this.referenceId), 31, this.placeId);
    }

    public String toString() {
        String str = this.scannableId;
        String str2 = this.addressId;
        String str3 = this.referenceId;
        String str4 = this.placeId;
        String str5 = this.marketplaceId;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("LoopSpecificData(scannableId=", str, ", addressId=", str2, ", referenceId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", placeId=", str4, ", marketplaceId=");
        return G$$ExternalSyntheticOutline0.m(sbM, str5, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
