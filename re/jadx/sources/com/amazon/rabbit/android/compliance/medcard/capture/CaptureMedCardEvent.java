package com.amazon.rabbit.android.compliance.medcard.capture;

import android.graphics.Bitmap;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CaptureMedCardInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/compliance/medcard/capture/CaptureMedCardEvent;", "", "<init>", "()V", "ViewPaused", "ViewResumed", "ShutterButtonClicked", "UsePhotoSelected", "RetakePhotoSelected", "Lcom/amazon/rabbit/android/compliance/medcard/capture/CaptureMedCardEvent$RetakePhotoSelected;", "Lcom/amazon/rabbit/android/compliance/medcard/capture/CaptureMedCardEvent$ShutterButtonClicked;", "Lcom/amazon/rabbit/android/compliance/medcard/capture/CaptureMedCardEvent$UsePhotoSelected;", "Lcom/amazon/rabbit/android/compliance/medcard/capture/CaptureMedCardEvent$ViewPaused;", "Lcom/amazon/rabbit/android/compliance/medcard/capture/CaptureMedCardEvent$ViewResumed;", "RabbitDriverDocumentVerification-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class CaptureMedCardEvent {

    /* JADX INFO: compiled from: CaptureMedCardInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/compliance/medcard/capture/CaptureMedCardEvent$RetakePhotoSelected;", "Lcom/amazon/rabbit/android/compliance/medcard/capture/CaptureMedCardEvent;", "<init>", "()V", "RabbitDriverDocumentVerification-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RetakePhotoSelected extends CaptureMedCardEvent {
        public static final RetakePhotoSelected INSTANCE = new RetakePhotoSelected();

        private RetakePhotoSelected() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: CaptureMedCardInteractor.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/compliance/medcard/capture/CaptureMedCardEvent$ShutterButtonClicked;", "Lcom/amazon/rabbit/android/compliance/medcard/capture/CaptureMedCardEvent;", "bitmap", "Landroid/graphics/Bitmap;", "rotationDegrees", "", "<init>", "(Landroid/graphics/Bitmap;F)V", "getBitmap", "()Landroid/graphics/Bitmap;", "getRotationDegrees", "()F", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverDocumentVerification-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ShutterButtonClicked extends CaptureMedCardEvent {
        private final Bitmap bitmap;
        private final float rotationDegrees;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShutterButtonClicked(Bitmap bitmap, float f2) {
            super(null);
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            this.bitmap = bitmap;
            this.rotationDegrees = f2;
        }

        public static /* synthetic */ ShutterButtonClicked copy$default(ShutterButtonClicked shutterButtonClicked, Bitmap bitmap, float f2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                bitmap = shutterButtonClicked.bitmap;
            }
            if ((i2 & 2) != 0) {
                f2 = shutterButtonClicked.rotationDegrees;
            }
            return shutterButtonClicked.copy(bitmap, f2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final float getRotationDegrees() {
            return this.rotationDegrees;
        }

        public final ShutterButtonClicked copy(Bitmap bitmap, float rotationDegrees) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            return new ShutterButtonClicked(bitmap, rotationDegrees);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShutterButtonClicked)) {
                return false;
            }
            ShutterButtonClicked shutterButtonClicked = (ShutterButtonClicked) other;
            return Intrinsics.areEqual(this.bitmap, shutterButtonClicked.bitmap) && Float.compare(this.rotationDegrees, shutterButtonClicked.rotationDegrees) == 0;
        }

        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        public final float getRotationDegrees() {
            return this.rotationDegrees;
        }

        public int hashCode() {
            return Float.hashCode(this.rotationDegrees) + (this.bitmap.hashCode() * 31);
        }

        public String toString() {
            return "ShutterButtonClicked(bitmap=" + this.bitmap + ", rotationDegrees=" + this.rotationDegrees + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: CaptureMedCardInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/compliance/medcard/capture/CaptureMedCardEvent$UsePhotoSelected;", "Lcom/amazon/rabbit/android/compliance/medcard/capture/CaptureMedCardEvent;", "bitmap", "Landroid/graphics/Bitmap;", "<init>", "(Landroid/graphics/Bitmap;)V", "getBitmap", "()Landroid/graphics/Bitmap;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverDocumentVerification-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UsePhotoSelected extends CaptureMedCardEvent {
        private final Bitmap bitmap;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UsePhotoSelected(Bitmap bitmap) {
            super(null);
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            this.bitmap = bitmap;
        }

        public static /* synthetic */ UsePhotoSelected copy$default(UsePhotoSelected usePhotoSelected, Bitmap bitmap, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                bitmap = usePhotoSelected.bitmap;
            }
            return usePhotoSelected.copy(bitmap);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        public final UsePhotoSelected copy(Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            return new UsePhotoSelected(bitmap);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UsePhotoSelected) && Intrinsics.areEqual(this.bitmap, ((UsePhotoSelected) other).bitmap);
        }

        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        public int hashCode() {
            return this.bitmap.hashCode();
        }

        public String toString() {
            return "UsePhotoSelected(bitmap=" + this.bitmap + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: CaptureMedCardInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/compliance/medcard/capture/CaptureMedCardEvent$ViewPaused;", "Lcom/amazon/rabbit/android/compliance/medcard/capture/CaptureMedCardEvent;", "<init>", "()V", "RabbitDriverDocumentVerification-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ViewPaused extends CaptureMedCardEvent {
        public static final ViewPaused INSTANCE = new ViewPaused();

        private ViewPaused() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: CaptureMedCardInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/compliance/medcard/capture/CaptureMedCardEvent$ViewResumed;", "Lcom/amazon/rabbit/android/compliance/medcard/capture/CaptureMedCardEvent;", "<init>", "()V", "RabbitDriverDocumentVerification-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ViewResumed extends CaptureMedCardEvent {
        public static final ViewResumed INSTANCE = new ViewResumed();

        private ViewResumed() {
            super(null);
        }
    }

    private CaptureMedCardEvent() {
    }

    public /* synthetic */ CaptureMedCardEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
