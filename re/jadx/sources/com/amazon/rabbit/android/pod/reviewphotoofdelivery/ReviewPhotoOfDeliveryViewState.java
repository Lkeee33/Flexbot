package com.amazon.rabbit.android.pod.reviewphotoofdelivery;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReviewPhotoOfDeliveryInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/pod/reviewphotoofdelivery/ReviewPhotoOfDeliveryViewState;", "", "<init>", "()V", "Idle", "Review", "Lcom/amazon/rabbit/android/pod/reviewphotoofdelivery/ReviewPhotoOfDeliveryViewState$Idle;", "Lcom/amazon/rabbit/android/pod/reviewphotoofdelivery/ReviewPhotoOfDeliveryViewState$Review;", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ReviewPhotoOfDeliveryViewState {

    /* JADX INFO: compiled from: ReviewPhotoOfDeliveryInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/pod/reviewphotoofdelivery/ReviewPhotoOfDeliveryViewState$Idle;", "Lcom/amazon/rabbit/android/pod/reviewphotoofdelivery/ReviewPhotoOfDeliveryViewState;", "<init>", "()V", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Idle extends ReviewPhotoOfDeliveryViewState {
        public static final Idle INSTANCE = new Idle();

        private Idle() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ReviewPhotoOfDeliveryInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0011J\u000e\u0010\u0012\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0013J\u000e\u0010\u0014\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0015J\u000e\u0010\u0016\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0017J\u000e\u0010\u0018\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0019J;\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u0006\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0014\u0010\u0007\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\""}, d2 = {"Lcom/amazon/rabbit/android/pod/reviewphotoofdelivery/ReviewPhotoOfDeliveryViewState$Review;", "Lcom/amazon/rabbit/android/pod/reviewphotoofdelivery/ReviewPhotoOfDeliveryViewState;", "filePath", "", "stopId", "addressId", "photoId", "workflowType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFilePath$RabbitAndroidStandardDelivery_release", "()Ljava/lang/String;", "getStopId$RabbitAndroidStandardDelivery_release", "getAddressId$RabbitAndroidStandardDelivery_release", "getPhotoId$RabbitAndroidStandardDelivery_release", "getWorkflowType$RabbitAndroidStandardDelivery_release", "component1", "component1$RabbitAndroidStandardDelivery_release", "component2", "component2$RabbitAndroidStandardDelivery_release", "component3", "component3$RabbitAndroidStandardDelivery_release", "component4", "component4$RabbitAndroidStandardDelivery_release", "component5", "component5$RabbitAndroidStandardDelivery_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Review extends ReviewPhotoOfDeliveryViewState {
        private final String addressId;
        private final String filePath;
        private final String photoId;
        private final String stopId;
        private final String workflowType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Review(String filePath, String stopId, String addressId, String photoId, String workflowType) {
            super(null);
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            Intrinsics.checkNotNullParameter(stopId, "stopId");
            Intrinsics.checkNotNullParameter(addressId, "addressId");
            Intrinsics.checkNotNullParameter(photoId, "photoId");
            Intrinsics.checkNotNullParameter(workflowType, "workflowType");
            this.filePath = filePath;
            this.stopId = stopId;
            this.addressId = addressId;
            this.photoId = photoId;
            this.workflowType = workflowType;
        }

        public static /* synthetic */ Review copy$default(Review review, String str, String str2, String str3, String str4, String str5, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = review.filePath;
            }
            if ((i2 & 2) != 0) {
                str2 = review.stopId;
            }
            if ((i2 & 4) != 0) {
                str3 = review.addressId;
            }
            if ((i2 & 8) != 0) {
                str4 = review.photoId;
            }
            if ((i2 & 16) != 0) {
                str5 = review.workflowType;
            }
            String str6 = str5;
            String str7 = str3;
            return review.copy(str, str2, str7, str4, str6);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidStandardDelivery_release, reason: from getter */
        public final String getFilePath() {
            return this.filePath;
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
        public final String getPhotoId() {
            return this.photoId;
        }

        /* JADX INFO: renamed from: component5$RabbitAndroidStandardDelivery_release, reason: from getter */
        public final String getWorkflowType() {
            return this.workflowType;
        }

        public final Review copy(String filePath, String stopId, String addressId, String photoId, String workflowType) {
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            Intrinsics.checkNotNullParameter(stopId, "stopId");
            Intrinsics.checkNotNullParameter(addressId, "addressId");
            Intrinsics.checkNotNullParameter(photoId, "photoId");
            Intrinsics.checkNotNullParameter(workflowType, "workflowType");
            return new Review(filePath, stopId, addressId, photoId, workflowType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Review)) {
                return false;
            }
            Review review = (Review) other;
            return Intrinsics.areEqual(this.filePath, review.filePath) && Intrinsics.areEqual(this.stopId, review.stopId) && Intrinsics.areEqual(this.addressId, review.addressId) && Intrinsics.areEqual(this.photoId, review.photoId) && Intrinsics.areEqual(this.workflowType, review.workflowType);
        }

        public final String getAddressId$RabbitAndroidStandardDelivery_release() {
            return this.addressId;
        }

        public final String getFilePath$RabbitAndroidStandardDelivery_release() {
            return this.filePath;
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
            return this.workflowType.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.filePath.hashCode() * 31, 31, this.stopId), 31, this.addressId), 31, this.photoId);
        }

        public String toString() {
            String str = this.filePath;
            String str2 = this.stopId;
            String str3 = this.addressId;
            String str4 = this.photoId;
            String str5 = this.workflowType;
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("Review(filePath=", str, ", stopId=", str2, ", addressId=");
            MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", photoId=", str4, ", workflowType=");
            return G$$ExternalSyntheticOutline0.m(sbM, str5, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private ReviewPhotoOfDeliveryViewState() {
    }

    public /* synthetic */ ReviewPhotoOfDeliveryViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
