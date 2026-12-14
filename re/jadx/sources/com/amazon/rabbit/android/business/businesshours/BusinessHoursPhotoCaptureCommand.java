package com.amazon.rabbit.android.business.businesshours;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BusinessHoursPhotoCaptureInteractor.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureCommand;", "", "<init>", "()V", "ResumeCamera", "PauseCamera", "CompletePhotoCapture", "LaunchPhotoReview", "DetachPhotoReview", "Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureCommand$CompletePhotoCapture;", "Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureCommand$DetachPhotoReview;", "Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureCommand$LaunchPhotoReview;", "Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureCommand$PauseCamera;", "Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureCommand$ResumeCamera;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BusinessHoursPhotoCaptureCommand {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: BusinessHoursPhotoCaptureInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureCommand$CompletePhotoCapture;", "Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureCommand;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CompletePhotoCapture extends BusinessHoursPhotoCaptureCommand {
        public static final int $stable = 0;
        public static final CompletePhotoCapture INSTANCE = new CompletePhotoCapture();

        private CompletePhotoCapture() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: BusinessHoursPhotoCaptureInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureCommand$DetachPhotoReview;", "Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureCommand;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DetachPhotoReview extends BusinessHoursPhotoCaptureCommand {
        public static final int $stable = 0;
        public static final DetachPhotoReview INSTANCE = new DetachPhotoReview();

        private DetachPhotoReview() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: BusinessHoursPhotoCaptureInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureCommand$LaunchPhotoReview;", "Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureCommand;", "bitmap", "Landroid/graphics/Bitmap;", "<init>", "(Landroid/graphics/Bitmap;)V", "getBitmap", "()Landroid/graphics/Bitmap;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LaunchPhotoReview extends BusinessHoursPhotoCaptureCommand {
        public static final int $stable = 8;
        private final Bitmap bitmap;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LaunchPhotoReview(Bitmap bitmap) {
            super(null);
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            this.bitmap = bitmap;
        }

        public static /* synthetic */ LaunchPhotoReview copy$default(LaunchPhotoReview launchPhotoReview, Bitmap bitmap, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                bitmap = launchPhotoReview.bitmap;
            }
            return launchPhotoReview.copy(bitmap);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        public final LaunchPhotoReview copy(Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            return new LaunchPhotoReview(bitmap);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LaunchPhotoReview) && Intrinsics.areEqual(this.bitmap, ((LaunchPhotoReview) other).bitmap);
        }

        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        public int hashCode() {
            return this.bitmap.hashCode();
        }

        public String toString() {
            return "LaunchPhotoReview(bitmap=" + this.bitmap + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: BusinessHoursPhotoCaptureInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureCommand$PauseCamera;", "Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureCommand;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PauseCamera extends BusinessHoursPhotoCaptureCommand {
        public static final int $stable = 0;
        public static final PauseCamera INSTANCE = new PauseCamera();

        private PauseCamera() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: BusinessHoursPhotoCaptureInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureCommand$ResumeCamera;", "Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureCommand;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ResumeCamera extends BusinessHoursPhotoCaptureCommand {
        public static final int $stable = 0;
        public static final ResumeCamera INSTANCE = new ResumeCamera();

        private ResumeCamera() {
            super(null);
        }
    }

    private BusinessHoursPhotoCaptureCommand() {
    }

    public /* synthetic */ BusinessHoursPhotoCaptureCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
