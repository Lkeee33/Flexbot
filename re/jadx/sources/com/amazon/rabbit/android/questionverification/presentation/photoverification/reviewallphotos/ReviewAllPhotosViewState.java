package com.amazon.rabbit.android.questionverification.presentation.photoverification.reviewallphotos;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReviewAllPhotosInteractor.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/presentation/photoverification/reviewallphotos/ReviewAllPhotosViewState;", "", "<init>", "()V", "Idle", "DisplayReviewAllPhotos", "Lcom/amazon/rabbit/android/questionverification/presentation/photoverification/reviewallphotos/ReviewAllPhotosViewState$DisplayReviewAllPhotos;", "Lcom/amazon/rabbit/android/questionverification/presentation/photoverification/reviewallphotos/ReviewAllPhotosViewState$Idle;", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ReviewAllPhotosViewState {

    /* JADX INFO: compiled from: ReviewAllPhotosInteractor.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\r\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000eJ\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÀ\u0003¢\u0006\u0002\b\u0010J#\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/presentation/photoverification/reviewallphotos/ReviewAllPhotosViewState$DisplayReviewAllPhotos;", "Lcom/amazon/rabbit/android/questionverification/presentation/photoverification/reviewallphotos/ReviewAllPhotosViewState;", "contract", "Lcom/amazon/rabbit/android/questionverification/presentation/photoverification/reviewallphotos/ReviewAllPhotosContract;", "capturedImageAttributes", "", "Lcom/amazon/rabbit/android/questionverification/presentation/photoverification/reviewallphotos/PhotoAttributeWithFilePath;", "<init>", "(Lcom/amazon/rabbit/android/questionverification/presentation/photoverification/reviewallphotos/ReviewAllPhotosContract;Ljava/util/List;)V", "getContract$RabbitAndroidQuestionVerification_release", "()Lcom/amazon/rabbit/android/questionverification/presentation/photoverification/reviewallphotos/ReviewAllPhotosContract;", "getCapturedImageAttributes$RabbitAndroidQuestionVerification_release", "()Ljava/util/List;", "component1", "component1$RabbitAndroidQuestionVerification_release", "component2", "component2$RabbitAndroidQuestionVerification_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DisplayReviewAllPhotos extends ReviewAllPhotosViewState {
        private final List<PhotoAttributeWithFilePath> capturedImageAttributes;
        private final ReviewAllPhotosContract contract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisplayReviewAllPhotos(ReviewAllPhotosContract contract, List<PhotoAttributeWithFilePath> capturedImageAttributes) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            Intrinsics.checkNotNullParameter(capturedImageAttributes, "capturedImageAttributes");
            this.contract = contract;
            this.capturedImageAttributes = capturedImageAttributes;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DisplayReviewAllPhotos copy$default(DisplayReviewAllPhotos displayReviewAllPhotos, ReviewAllPhotosContract reviewAllPhotosContract, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                reviewAllPhotosContract = displayReviewAllPhotos.contract;
            }
            if ((i2 & 2) != 0) {
                list = displayReviewAllPhotos.capturedImageAttributes;
            }
            return displayReviewAllPhotos.copy(reviewAllPhotosContract, list);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidQuestionVerification_release, reason: from getter */
        public final ReviewAllPhotosContract getContract() {
            return this.contract;
        }

        public final List<PhotoAttributeWithFilePath> component2$RabbitAndroidQuestionVerification_release() {
            return this.capturedImageAttributes;
        }

        public final DisplayReviewAllPhotos copy(ReviewAllPhotosContract contract, List<PhotoAttributeWithFilePath> capturedImageAttributes) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            Intrinsics.checkNotNullParameter(capturedImageAttributes, "capturedImageAttributes");
            return new DisplayReviewAllPhotos(contract, capturedImageAttributes);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DisplayReviewAllPhotos)) {
                return false;
            }
            DisplayReviewAllPhotos displayReviewAllPhotos = (DisplayReviewAllPhotos) other;
            return Intrinsics.areEqual(this.contract, displayReviewAllPhotos.contract) && Intrinsics.areEqual(this.capturedImageAttributes, displayReviewAllPhotos.capturedImageAttributes);
        }

        public final List<PhotoAttributeWithFilePath> getCapturedImageAttributes$RabbitAndroidQuestionVerification_release() {
            return this.capturedImageAttributes;
        }

        public final ReviewAllPhotosContract getContract$RabbitAndroidQuestionVerification_release() {
            return this.contract;
        }

        public int hashCode() {
            return this.capturedImageAttributes.hashCode() + (this.contract.hashCode() * 31);
        }

        public String toString() {
            return "DisplayReviewAllPhotos(contract=" + this.contract + ", capturedImageAttributes=" + this.capturedImageAttributes + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ReviewAllPhotosInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/presentation/photoverification/reviewallphotos/ReviewAllPhotosViewState$Idle;", "Lcom/amazon/rabbit/android/questionverification/presentation/photoverification/reviewallphotos/ReviewAllPhotosViewState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Idle extends ReviewAllPhotosViewState {
        public static final Idle INSTANCE = new Idle();

        private Idle() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Idle);
        }

        public int hashCode() {
            return -209388514;
        }

        public String toString() {
            return "Idle";
        }
    }

    private ReviewAllPhotosViewState() {
    }

    public /* synthetic */ ReviewAllPhotosViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
