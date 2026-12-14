package com.amazon.rabbit.android.compliance.medcard.capture;

import android.graphics.Bitmap;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CaptureMedCardInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/compliance/medcard/capture/CaptureMedCardCommand;", "", "<init>", "()V", "PauseCamera", "ResumeCamera", "LaunchPhotoReview", "Complete", "Lcom/amazon/rabbit/android/compliance/medcard/capture/CaptureMedCardCommand$Complete;", "Lcom/amazon/rabbit/android/compliance/medcard/capture/CaptureMedCardCommand$LaunchPhotoReview;", "Lcom/amazon/rabbit/android/compliance/medcard/capture/CaptureMedCardCommand$PauseCamera;", "Lcom/amazon/rabbit/android/compliance/medcard/capture/CaptureMedCardCommand$ResumeCamera;", "RabbitDriverDocumentVerification-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class CaptureMedCardCommand {

    /* JADX INFO: compiled from: CaptureMedCardInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/compliance/medcard/capture/CaptureMedCardCommand$Complete;", "Lcom/amazon/rabbit/android/compliance/medcard/capture/CaptureMedCardCommand;", "result", "Lcom/amazon/rabbit/android/compliance/medcard/capture/CaptureMedCardResult;", "<init>", "(Lcom/amazon/rabbit/android/compliance/medcard/capture/CaptureMedCardResult;)V", "getResult", "()Lcom/amazon/rabbit/android/compliance/medcard/capture/CaptureMedCardResult;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverDocumentVerification-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends CaptureMedCardCommand {
        private final CaptureMedCardResult result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(CaptureMedCardResult result) {
            super(null);
            Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, CaptureMedCardResult captureMedCardResult, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                captureMedCardResult = complete.result;
            }
            return complete.copy(captureMedCardResult);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CaptureMedCardResult getResult() {
            return this.result;
        }

        public final Complete copy(CaptureMedCardResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            return new Complete(result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && Intrinsics.areEqual(this.result, ((Complete) other).result);
        }

        public final CaptureMedCardResult getResult() {
            return this.result;
        }

        public int hashCode() {
            return this.result.hashCode();
        }

        public String toString() {
            return "Complete(result=" + this.result + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: CaptureMedCardInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/compliance/medcard/capture/CaptureMedCardCommand$LaunchPhotoReview;", "Lcom/amazon/rabbit/android/compliance/medcard/capture/CaptureMedCardCommand;", "bitmap", "Landroid/graphics/Bitmap;", "<init>", "(Landroid/graphics/Bitmap;)V", "getBitmap", "()Landroid/graphics/Bitmap;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverDocumentVerification-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LaunchPhotoReview extends CaptureMedCardCommand {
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

    /* JADX INFO: compiled from: CaptureMedCardInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/compliance/medcard/capture/CaptureMedCardCommand$PauseCamera;", "Lcom/amazon/rabbit/android/compliance/medcard/capture/CaptureMedCardCommand;", "<init>", "()V", "RabbitDriverDocumentVerification-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PauseCamera extends CaptureMedCardCommand {
        public static final PauseCamera INSTANCE = new PauseCamera();

        private PauseCamera() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: CaptureMedCardInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/compliance/medcard/capture/CaptureMedCardCommand$ResumeCamera;", "Lcom/amazon/rabbit/android/compliance/medcard/capture/CaptureMedCardCommand;", "<init>", "()V", "RabbitDriverDocumentVerification-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ResumeCamera extends CaptureMedCardCommand {
        public static final ResumeCamera INSTANCE = new ResumeCamera();

        private ResumeCamera() {
            super(null);
        }
    }

    private CaptureMedCardCommand() {
    }

    public /* synthetic */ CaptureMedCardCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
