package com.amazon.rabbit.android.questionverification.presentation.photoverification.reviewallphotos;

import a.Z$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReviewAllPhotosContract.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0011J\u000e\u0010\u0012\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0013J\u000e\u0010\u0014\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0015J\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÀ\u0003¢\u0006\u0002\b\u0017J7\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/presentation/photoverification/reviewallphotos/ReviewAllPhotosContract;", "", "workflowType", "", "stopId", "addressId", "capturedPhotoIds", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getWorkflowType$RabbitAndroidQuestionVerification_release", "()Ljava/lang/String;", "getStopId$RabbitAndroidQuestionVerification_release", "getAddressId$RabbitAndroidQuestionVerification_release", "getCapturedPhotoIds$RabbitAndroidQuestionVerification_release", "()Ljava/util/List;", "component1", "component1$RabbitAndroidQuestionVerification_release", "component2", "component2$RabbitAndroidQuestionVerification_release", "component3", "component3$RabbitAndroidQuestionVerification_release", "component4", "component4$RabbitAndroidQuestionVerification_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReviewAllPhotosContract {
    private final String addressId;
    private final List<String> capturedPhotoIds;
    private final String stopId;
    private final String workflowType;

    public ReviewAllPhotosContract(String workflowType, String stopId, String addressId, List<String> capturedPhotoIds) {
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(capturedPhotoIds, "capturedPhotoIds");
        this.workflowType = workflowType;
        this.stopId = stopId;
        this.addressId = addressId;
        this.capturedPhotoIds = capturedPhotoIds;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReviewAllPhotosContract copy$default(ReviewAllPhotosContract reviewAllPhotosContract, String str, String str2, String str3, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = reviewAllPhotosContract.workflowType;
        }
        if ((i2 & 2) != 0) {
            str2 = reviewAllPhotosContract.stopId;
        }
        if ((i2 & 4) != 0) {
            str3 = reviewAllPhotosContract.addressId;
        }
        if ((i2 & 8) != 0) {
            list = reviewAllPhotosContract.capturedPhotoIds;
        }
        return reviewAllPhotosContract.copy(str, str2, str3, list);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidQuestionVerification_release, reason: from getter */
    public final String getWorkflowType() {
        return this.workflowType;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidQuestionVerification_release, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidQuestionVerification_release, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    public final List<String> component4$RabbitAndroidQuestionVerification_release() {
        return this.capturedPhotoIds;
    }

    public final ReviewAllPhotosContract copy(String workflowType, String stopId, String addressId, List<String> capturedPhotoIds) {
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(capturedPhotoIds, "capturedPhotoIds");
        return new ReviewAllPhotosContract(workflowType, stopId, addressId, capturedPhotoIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReviewAllPhotosContract)) {
            return false;
        }
        ReviewAllPhotosContract reviewAllPhotosContract = (ReviewAllPhotosContract) other;
        return Intrinsics.areEqual(this.workflowType, reviewAllPhotosContract.workflowType) && Intrinsics.areEqual(this.stopId, reviewAllPhotosContract.stopId) && Intrinsics.areEqual(this.addressId, reviewAllPhotosContract.addressId) && Intrinsics.areEqual(this.capturedPhotoIds, reviewAllPhotosContract.capturedPhotoIds);
    }

    public final String getAddressId$RabbitAndroidQuestionVerification_release() {
        return this.addressId;
    }

    public final List<String> getCapturedPhotoIds$RabbitAndroidQuestionVerification_release() {
        return this.capturedPhotoIds;
    }

    public final String getStopId$RabbitAndroidQuestionVerification_release() {
        return this.stopId;
    }

    public final String getWorkflowType$RabbitAndroidQuestionVerification_release() {
        return this.workflowType;
    }

    public int hashCode() {
        return this.capturedPhotoIds.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.workflowType.hashCode() * 31, 31, this.stopId), 31, this.addressId);
    }

    public String toString() {
        String str = this.workflowType;
        String str2 = this.stopId;
        return Z$$ExternalSyntheticOutline0.m(this.addressId, ", capturedPhotoIds=", CrashDetailKeys.CLOSED_PARENTHESIS, MetricSchema$$ExternalSyntheticOutline2.m("ReviewAllPhotosContract(workflowType=", str, ", stopId=", str2, ", addressId="), this.capturedPhotoIds);
    }
}
