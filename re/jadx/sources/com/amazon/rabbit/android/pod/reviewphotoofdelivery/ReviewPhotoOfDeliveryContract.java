package com.amazon.rabbit.android.pod.reviewphotoofdelivery;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReviewPhotoOfDeliveryContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000e\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000fJ\u000e\u0010\u0010\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0011J\u000e\u0010\u0012\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0013J\u000e\u0010\u0014\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0015J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0014\u0010\u0006\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/pod/reviewphotoofdelivery/ReviewPhotoOfDeliveryContract;", "", "photoId", "", "stopId", "addressId", "workflowType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPhotoId$RabbitAndroidStandardDelivery_release", "()Ljava/lang/String;", "getStopId$RabbitAndroidStandardDelivery_release", "getAddressId$RabbitAndroidStandardDelivery_release", "getWorkflowType$RabbitAndroidStandardDelivery_release", "component1", "component1$RabbitAndroidStandardDelivery_release", "component2", "component2$RabbitAndroidStandardDelivery_release", "component3", "component3$RabbitAndroidStandardDelivery_release", "component4", "component4$RabbitAndroidStandardDelivery_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReviewPhotoOfDeliveryContract {
    private final String addressId;
    private final String photoId;
    private final String stopId;
    private final String workflowType;

    public ReviewPhotoOfDeliveryContract(String photoId, String stopId, String addressId, String workflowType) {
        Intrinsics.checkNotNullParameter(photoId, "photoId");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        this.photoId = photoId;
        this.stopId = stopId;
        this.addressId = addressId;
        this.workflowType = workflowType;
    }

    public static /* synthetic */ ReviewPhotoOfDeliveryContract copy$default(ReviewPhotoOfDeliveryContract reviewPhotoOfDeliveryContract, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = reviewPhotoOfDeliveryContract.photoId;
        }
        if ((i2 & 2) != 0) {
            str2 = reviewPhotoOfDeliveryContract.stopId;
        }
        if ((i2 & 4) != 0) {
            str3 = reviewPhotoOfDeliveryContract.addressId;
        }
        if ((i2 & 8) != 0) {
            str4 = reviewPhotoOfDeliveryContract.workflowType;
        }
        return reviewPhotoOfDeliveryContract.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidStandardDelivery_release, reason: from getter */
    public final String getPhotoId() {
        return this.photoId;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidStandardDelivery_release, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidStandardDelivery_release, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: component4$RabbitAndroidStandardDelivery_release, reason: from getter */
    public final String getWorkflowType() {
        return this.workflowType;
    }

    public final ReviewPhotoOfDeliveryContract copy(String photoId, String stopId, String addressId, String workflowType) {
        Intrinsics.checkNotNullParameter(photoId, "photoId");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        return new ReviewPhotoOfDeliveryContract(photoId, stopId, addressId, workflowType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReviewPhotoOfDeliveryContract)) {
            return false;
        }
        ReviewPhotoOfDeliveryContract reviewPhotoOfDeliveryContract = (ReviewPhotoOfDeliveryContract) other;
        return Intrinsics.areEqual(this.photoId, reviewPhotoOfDeliveryContract.photoId) && Intrinsics.areEqual(this.stopId, reviewPhotoOfDeliveryContract.stopId) && Intrinsics.areEqual(this.addressId, reviewPhotoOfDeliveryContract.addressId) && Intrinsics.areEqual(this.workflowType, reviewPhotoOfDeliveryContract.workflowType);
    }

    public final String getAddressId$RabbitAndroidStandardDelivery_release() {
        return this.addressId;
    }

    public final String getPhotoId$RabbitAndroidStandardDelivery_release() {
        return this.photoId;
    }

    public final String getStopId$RabbitAndroidStandardDelivery_release() {
        return this.stopId;
    }

    public final String getWorkflowType$RabbitAndroidStandardDelivery_release() {
        return this.workflowType;
    }

    public int hashCode() {
        return this.workflowType.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.photoId.hashCode() * 31, 31, this.stopId), 31, this.addressId);
    }

    public String toString() {
        String str = this.photoId;
        String str2 = this.stopId;
        return C0742g$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("ReviewPhotoOfDeliveryContract(photoId=", str, ", stopId=", str2, ", addressId="), this.addressId, ", workflowType=", this.workflowType, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
