package com.amazon.rabbit.android.reusablephotocomponent.batchimageinfoformatter;

import a.B$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.collection.ArraySet$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.LaunchSecureDeliveryWorkflowStateMachineActivity;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AddressIdImageMetadata.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0014\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0015J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u0017J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003JS\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006#"}, d2 = {"Lcom/amazon/rabbit/android/reusablephotocomponent/batchimageinfoformatter/AddressIdImageMetadata;", "", "addressId", "", PlaceEnrichmentDaoImpl.COL_PLACE_ID, "imageType", "trClientId", LaunchSecureDeliveryWorkflowStateMachineActivity.TR_IDS_EXTRA, "", "trackingIds", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getAddressId$RabbitReusablePhotoComponent_Kotlin_release", "()Ljava/lang/String;", "getPlaceId$RabbitReusablePhotoComponent_Kotlin_release", "getImageType", "getTrClientId", "getTrIds", "()Ljava/util/List;", "getTrackingIds", "component1", "component1$RabbitReusablePhotoComponent_Kotlin_release", "component2", "component2$RabbitReusablePhotoComponent_Kotlin_release", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitReusablePhotoComponent-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AddressIdImageMetadata {
    private final String addressId;
    private final String imageType;
    private final String placeId;
    private final String trClientId;
    private final List<String> trIds;
    private final List<String> trackingIds;

    public AddressIdImageMetadata(String addressId, String str, String imageType, String trClientId, List<String> trIds, List<String> trackingIds) {
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(imageType, "imageType");
        Intrinsics.checkNotNullParameter(trClientId, "trClientId");
        Intrinsics.checkNotNullParameter(trIds, "trIds");
        Intrinsics.checkNotNullParameter(trackingIds, "trackingIds");
        this.addressId = addressId;
        this.placeId = str;
        this.imageType = imageType;
        this.trClientId = trClientId;
        this.trIds = trIds;
        this.trackingIds = trackingIds;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AddressIdImageMetadata copy$default(AddressIdImageMetadata addressIdImageMetadata, String str, String str2, String str3, String str4, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = addressIdImageMetadata.addressId;
        }
        if ((i2 & 2) != 0) {
            str2 = addressIdImageMetadata.placeId;
        }
        if ((i2 & 4) != 0) {
            str3 = addressIdImageMetadata.imageType;
        }
        if ((i2 & 8) != 0) {
            str4 = addressIdImageMetadata.trClientId;
        }
        if ((i2 & 16) != 0) {
            list = addressIdImageMetadata.trIds;
        }
        if ((i2 & 32) != 0) {
            list2 = addressIdImageMetadata.trackingIds;
        }
        List list3 = list;
        List list4 = list2;
        return addressIdImageMetadata.copy(str, str2, str3, str4, list3, list4);
    }

    /* JADX INFO: renamed from: component1$RabbitReusablePhotoComponent_Kotlin_release, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: component2$RabbitReusablePhotoComponent_Kotlin_release, reason: from getter */
    public final String getPlaceId() {
        return this.placeId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getImageType() {
        return this.imageType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTrClientId() {
        return this.trClientId;
    }

    public final List<String> component5() {
        return this.trIds;
    }

    public final List<String> component6() {
        return this.trackingIds;
    }

    public final AddressIdImageMetadata copy(String addressId, String placeId, String imageType, String trClientId, List<String> trIds, List<String> trackingIds) {
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(imageType, "imageType");
        Intrinsics.checkNotNullParameter(trClientId, "trClientId");
        Intrinsics.checkNotNullParameter(trIds, "trIds");
        Intrinsics.checkNotNullParameter(trackingIds, "trackingIds");
        return new AddressIdImageMetadata(addressId, placeId, imageType, trClientId, trIds, trackingIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddressIdImageMetadata)) {
            return false;
        }
        AddressIdImageMetadata addressIdImageMetadata = (AddressIdImageMetadata) other;
        return Intrinsics.areEqual(this.addressId, addressIdImageMetadata.addressId) && Intrinsics.areEqual(this.placeId, addressIdImageMetadata.placeId) && Intrinsics.areEqual(this.imageType, addressIdImageMetadata.imageType) && Intrinsics.areEqual(this.trClientId, addressIdImageMetadata.trClientId) && Intrinsics.areEqual(this.trIds, addressIdImageMetadata.trIds) && Intrinsics.areEqual(this.trackingIds, addressIdImageMetadata.trackingIds);
    }

    public final String getAddressId$RabbitReusablePhotoComponent_Kotlin_release() {
        return this.addressId;
    }

    public final String getImageType() {
        return this.imageType;
    }

    public final String getPlaceId$RabbitReusablePhotoComponent_Kotlin_release() {
        return this.placeId;
    }

    public final String getTrClientId() {
        return this.trClientId;
    }

    public final List<String> getTrIds() {
        return this.trIds;
    }

    public final List<String> getTrackingIds() {
        return this.trackingIds;
    }

    public int hashCode() {
        int iHashCode = this.addressId.hashCode() * 31;
        String str = this.placeId;
        return this.trackingIds.hashCode() + B$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.imageType), 31, this.trClientId), 31, this.trIds);
    }

    public String toString() {
        String str = this.addressId;
        String str2 = this.placeId;
        String str3 = this.imageType;
        String str4 = this.trClientId;
        List<String> list = this.trIds;
        List<String> list2 = this.trackingIds;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("AddressIdImageMetadata(addressId=", str, ", placeId=", str2, ", imageType=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", trClientId=", str4, ", trIds=");
        return ArraySet$$ExternalSyntheticOutline0.m(sbM, list, ", trackingIds=", list2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
