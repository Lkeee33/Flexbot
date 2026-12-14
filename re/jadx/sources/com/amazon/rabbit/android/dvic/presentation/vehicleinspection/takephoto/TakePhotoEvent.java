package com.amazon.rabbit.android.dvic.presentation.vehicleinspection.takephoto;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.dvic.models.PhotoError;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TakePhotoContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\f\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoEvent;", "", "<init>", "()V", "BackPressed", "ScreenLaunched", "OnViewResumed", "OnViewPaused", "OnBind", "ShutterButtonClicked", "BitmapCaptured", "RetakeButtonClicked", "UsePhotoButtonClicked", "SkipPhotoButtonClicked", "PhotoSendToStoreFinished", "Error", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoEvent$BackPressed;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoEvent$BitmapCaptured;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoEvent$Error;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoEvent$OnBind;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoEvent$OnViewPaused;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoEvent$OnViewResumed;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoEvent$PhotoSendToStoreFinished;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoEvent$RetakeButtonClicked;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoEvent$ScreenLaunched;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoEvent$ShutterButtonClicked;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoEvent$SkipPhotoButtonClicked;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoEvent$UsePhotoButtonClicked;", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class TakePhotoEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: TakePhotoContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoEvent$BackPressed;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class BackPressed extends TakePhotoEvent {
        public static final int $stable = 0;
        public static final BackPressed INSTANCE = new BackPressed();

        private BackPressed() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof BackPressed);
        }

        public int hashCode() {
            return 1406191669;
        }

        public String toString() {
            return "BackPressed";
        }
    }

    /* JADX INFO: compiled from: TakePhotoContract.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoEvent$BitmapCaptured;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoEvent;", "bitmap", "Landroid/graphics/Bitmap;", "rotationDegrees", "", "<init>", "(Landroid/graphics/Bitmap;I)V", "getBitmap", "()Landroid/graphics/Bitmap;", "getRotationDegrees", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class BitmapCaptured extends TakePhotoEvent {
        public static final int $stable = 8;
        private final Bitmap bitmap;
        private final int rotationDegrees;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BitmapCaptured(Bitmap bitmap, int i2) {
            super(null);
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            this.bitmap = bitmap;
            this.rotationDegrees = i2;
        }

        public static /* synthetic */ BitmapCaptured copy$default(BitmapCaptured bitmapCaptured, Bitmap bitmap, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                bitmap = bitmapCaptured.bitmap;
            }
            if ((i3 & 2) != 0) {
                i2 = bitmapCaptured.rotationDegrees;
            }
            return bitmapCaptured.copy(bitmap, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getRotationDegrees() {
            return this.rotationDegrees;
        }

        public final BitmapCaptured copy(Bitmap bitmap, int rotationDegrees) {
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
            return Intrinsics.areEqual(this.bitmap, bitmapCaptured.bitmap) && this.rotationDegrees == bitmapCaptured.rotationDegrees;
        }

        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        public final int getRotationDegrees() {
            return this.rotationDegrees;
        }

        public int hashCode() {
            return Integer.hashCode(this.rotationDegrees) + (this.bitmap.hashCode() * 31);
        }

        public String toString() {
            return "BitmapCaptured(bitmap=" + this.bitmap + ", rotationDegrees=" + this.rotationDegrees + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: TakePhotoContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoEvent$Error;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoEvent;", "errorMessage", "Lcom/amazon/rabbit/android/dvic/models/PhotoError;", "<init>", "(Lcom/amazon/rabbit/android/dvic/models/PhotoError;)V", "getErrorMessage", "()Lcom/amazon/rabbit/android/dvic/models/PhotoError;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Error extends TakePhotoEvent {
        public static final int $stable = 0;
        private final PhotoError errorMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(PhotoError errorMessage) {
            super(null);
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            this.errorMessage = errorMessage;
        }

        public static /* synthetic */ Error copy$default(Error error, PhotoError photoError, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                photoError = error.errorMessage;
            }
            return error.copy(photoError);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PhotoError getErrorMessage() {
            return this.errorMessage;
        }

        public final Error copy(PhotoError errorMessage) {
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            return new Error(errorMessage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && this.errorMessage == ((Error) other).errorMessage;
        }

        public final PhotoError getErrorMessage() {
            return this.errorMessage;
        }

        public int hashCode() {
            return this.errorMessage.hashCode();
        }

        public String toString() {
            return "Error(errorMessage=" + this.errorMessage + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: TakePhotoContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoEvent$OnBind;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OnBind extends TakePhotoEvent {
        public static final int $stable = 0;
        public static final OnBind INSTANCE = new OnBind();

        private OnBind() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OnBind);
        }

        public int hashCode() {
            return -581197950;
        }

        public String toString() {
            return "OnBind";
        }
    }

    /* JADX INFO: compiled from: TakePhotoContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoEvent$OnViewPaused;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OnViewPaused extends TakePhotoEvent {
        public static final int $stable = 0;
        public static final OnViewPaused INSTANCE = new OnViewPaused();

        private OnViewPaused() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OnViewPaused);
        }

        public int hashCode() {
            return -221469768;
        }

        public String toString() {
            return "OnViewPaused";
        }
    }

    /* JADX INFO: compiled from: TakePhotoContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoEvent$OnViewResumed;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OnViewResumed extends TakePhotoEvent {
        public static final int $stable = 0;
        public static final OnViewResumed INSTANCE = new OnViewResumed();

        private OnViewResumed() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OnViewResumed);
        }

        public int hashCode() {
            return -682851187;
        }

        public String toString() {
            return "OnViewResumed";
        }
    }

    /* JADX INFO: compiled from: TakePhotoContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoEvent$PhotoSendToStoreFinished;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PhotoSendToStoreFinished extends TakePhotoEvent {
        public static final int $stable = 0;
        public static final PhotoSendToStoreFinished INSTANCE = new PhotoSendToStoreFinished();

        private PhotoSendToStoreFinished() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PhotoSendToStoreFinished);
        }

        public int hashCode() {
            return -1873831740;
        }

        public String toString() {
            return "PhotoSendToStoreFinished";
        }
    }

    /* JADX INFO: compiled from: TakePhotoContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoEvent$RetakeButtonClicked;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RetakeButtonClicked extends TakePhotoEvent {
        public static final int $stable = 0;
        public static final RetakeButtonClicked INSTANCE = new RetakeButtonClicked();

        private RetakeButtonClicked() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof RetakeButtonClicked);
        }

        public int hashCode() {
            return 402154101;
        }

        public String toString() {
            return "RetakeButtonClicked";
        }
    }

    /* JADX INFO: compiled from: TakePhotoContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoEvent$ScreenLaunched;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ScreenLaunched extends TakePhotoEvent {
        public static final int $stable = 0;
        public static final ScreenLaunched INSTANCE = new ScreenLaunched();

        private ScreenLaunched() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ScreenLaunched);
        }

        public int hashCode() {
            return 1739580132;
        }

        public String toString() {
            return "ScreenLaunched";
        }
    }

    /* JADX INFO: compiled from: TakePhotoContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoEvent$ShutterButtonClicked;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ShutterButtonClicked extends TakePhotoEvent {
        public static final int $stable = 0;
        public static final ShutterButtonClicked INSTANCE = new ShutterButtonClicked();

        private ShutterButtonClicked() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ShutterButtonClicked);
        }

        public int hashCode() {
            return 491156462;
        }

        public String toString() {
            return "ShutterButtonClicked";
        }
    }

    /* JADX INFO: compiled from: TakePhotoContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoEvent$SkipPhotoButtonClicked;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SkipPhotoButtonClicked extends TakePhotoEvent {
        public static final int $stable = 0;
        public static final SkipPhotoButtonClicked INSTANCE = new SkipPhotoButtonClicked();

        private SkipPhotoButtonClicked() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof SkipPhotoButtonClicked);
        }

        public int hashCode() {
            return 2018675752;
        }

        public String toString() {
            return "SkipPhotoButtonClicked";
        }
    }

    /* JADX INFO: compiled from: TakePhotoContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoEvent$UsePhotoButtonClicked;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UsePhotoButtonClicked extends TakePhotoEvent {
        public static final int $stable = 0;
        public static final UsePhotoButtonClicked INSTANCE = new UsePhotoButtonClicked();

        private UsePhotoButtonClicked() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof UsePhotoButtonClicked);
        }

        public int hashCode() {
            return 1705074660;
        }

        public String toString() {
            return "UsePhotoButtonClicked";
        }
    }

    private TakePhotoEvent() {
    }

    public /* synthetic */ TakePhotoEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
