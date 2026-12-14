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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureEvent;", "", "<init>", "()V", "ScreenLaunched", "OnViewResumed", "OnViewPaused", "SkipButtonClicked", "ShutterButtonClicked", "BitmapCaptured", "UsePhotoSelected", "RetakePhotoSelected", "Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureEvent$BitmapCaptured;", "Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureEvent$OnViewPaused;", "Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureEvent$OnViewResumed;", "Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureEvent$RetakePhotoSelected;", "Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureEvent$ScreenLaunched;", "Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureEvent$ShutterButtonClicked;", "Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureEvent$SkipButtonClicked;", "Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureEvent$UsePhotoSelected;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BusinessHoursPhotoCaptureEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: BusinessHoursPhotoCaptureInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureEvent$BitmapCaptured;", "Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureEvent;", "bitmap", "Landroid/graphics/Bitmap;", "rotationDegrees", "", "<init>", "(Landroid/graphics/Bitmap;F)V", "getBitmap", "()Landroid/graphics/Bitmap;", "getRotationDegrees", "()F", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class BitmapCaptured extends BusinessHoursPhotoCaptureEvent {
        public static final int $stable = 8;
        private final Bitmap bitmap;
        private final float rotationDegrees;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BitmapCaptured(Bitmap bitmap, float f2) {
            super(null);
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            this.bitmap = bitmap;
            this.rotationDegrees = f2;
        }

        public static /* synthetic */ BitmapCaptured copy$default(BitmapCaptured bitmapCaptured, Bitmap bitmap, float f2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                bitmap = bitmapCaptured.bitmap;
            }
            if ((i2 & 2) != 0) {
                f2 = bitmapCaptured.rotationDegrees;
            }
            return bitmapCaptured.copy(bitmap, f2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final float getRotationDegrees() {
            return this.rotationDegrees;
        }

        public final BitmapCaptured copy(Bitmap bitmap, float rotationDegrees) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            return new BitmapCaptured(bitmap, rotationDegrees);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BitmapCaptured)) {
                return false;
            }
            BitmapCaptured bitmapCaptured = (BitmapCaptured) other;
            return Intrinsics.areEqual(this.bitmap, bitmapCaptured.bitmap) && Float.compare(this.rotationDegrees, bitmapCaptured.rotationDegrees) == 0;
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
            return "BitmapCaptured(bitmap=" + this.bitmap + ", rotationDegrees=" + this.rotationDegrees + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: BusinessHoursPhotoCaptureInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureEvent$OnViewPaused;", "Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnViewPaused extends BusinessHoursPhotoCaptureEvent {
        public static final int $stable = 0;
        public static final OnViewPaused INSTANCE = new OnViewPaused();

        private OnViewPaused() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: BusinessHoursPhotoCaptureInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureEvent$OnViewResumed;", "Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnViewResumed extends BusinessHoursPhotoCaptureEvent {
        public static final int $stable = 0;
        public static final OnViewResumed INSTANCE = new OnViewResumed();

        private OnViewResumed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: BusinessHoursPhotoCaptureInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureEvent$RetakePhotoSelected;", "Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RetakePhotoSelected extends BusinessHoursPhotoCaptureEvent {
        public static final int $stable = 0;
        public static final RetakePhotoSelected INSTANCE = new RetakePhotoSelected();

        private RetakePhotoSelected() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: BusinessHoursPhotoCaptureInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureEvent$ScreenLaunched;", "Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ScreenLaunched extends BusinessHoursPhotoCaptureEvent {
        public static final int $stable = 0;
        public static final ScreenLaunched INSTANCE = new ScreenLaunched();

        private ScreenLaunched() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: BusinessHoursPhotoCaptureInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureEvent$ShutterButtonClicked;", "Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ShutterButtonClicked extends BusinessHoursPhotoCaptureEvent {
        public static final int $stable = 0;
        public static final ShutterButtonClicked INSTANCE = new ShutterButtonClicked();

        private ShutterButtonClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: BusinessHoursPhotoCaptureInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureEvent$SkipButtonClicked;", "Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SkipButtonClicked extends BusinessHoursPhotoCaptureEvent {
        public static final int $stable = 0;
        public static final SkipButtonClicked INSTANCE = new SkipButtonClicked();

        private SkipButtonClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: BusinessHoursPhotoCaptureInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureEvent$UsePhotoSelected;", "Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class UsePhotoSelected extends BusinessHoursPhotoCaptureEvent {
        public static final int $stable = 0;
        public static final UsePhotoSelected INSTANCE = new UsePhotoSelected();

        private UsePhotoSelected() {
            super(null);
        }
    }

    private BusinessHoursPhotoCaptureEvent() {
    }

    public /* synthetic */ BusinessHoursPhotoCaptureEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
