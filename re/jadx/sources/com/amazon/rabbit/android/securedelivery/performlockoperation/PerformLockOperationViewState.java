package com.amazon.rabbit.android.securedelivery.performlockoperation;

import a.F$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.securedelivery.R;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PerformLockOperationInteractor.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performlockoperation/PerformLockOperationViewState;", "", "<init>", "()V", "Empty", "InProgress", CommunicationMetricFailedReason.SUCCESS, "Lcom/amazon/rabbit/android/securedelivery/performlockoperation/PerformLockOperationViewState$Empty;", "Lcom/amazon/rabbit/android/securedelivery/performlockoperation/PerformLockOperationViewState$InProgress;", "Lcom/amazon/rabbit/android/securedelivery/performlockoperation/PerformLockOperationViewState$Success;", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PerformLockOperationViewState {

    /* JADX INFO: compiled from: PerformLockOperationInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performlockoperation/PerformLockOperationViewState$Empty;", "Lcom/amazon/rabbit/android/securedelivery/performlockoperation/PerformLockOperationViewState;", "<init>", "()V", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Empty extends PerformLockOperationViewState {
        public static final Empty INSTANCE = new Empty();

        private Empty() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: PerformLockOperationInteractor.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performlockoperation/PerformLockOperationViewState$InProgress;", "Lcom/amazon/rabbit/android/securedelivery/performlockoperation/PerformLockOperationViewState;", "lockOperationImage", "", "lockOperationMessage", "isRecorded", "", ViewProps.BACKGROUND_COLOR, "<init>", "(IIZI)V", "getLockOperationImage", "()I", "getLockOperationMessage", "()Z", "getBackgroundColor", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class InProgress extends PerformLockOperationViewState {
        private final int backgroundColor;
        private final boolean isRecorded;
        private final int lockOperationImage;
        private final int lockOperationMessage;

        public InProgress(@DrawableRes int i2, @StringRes int i3, boolean z2, @ColorRes int i4) {
            super(null);
            this.lockOperationImage = i2;
            this.lockOperationMessage = i3;
            this.isRecorded = z2;
            this.backgroundColor = i4;
        }

        public /* synthetic */ InProgress(int i2, int i3, boolean z2, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2, i3, (i5 & 4) != 0 ? false : z2, (i5 & 8) != 0 ? R.color.contacting_lock_default : i4);
        }

        public static /* synthetic */ InProgress copy$default(InProgress inProgress, int i2, int i3, boolean z2, int i4, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                i2 = inProgress.lockOperationImage;
            }
            if ((i5 & 2) != 0) {
                i3 = inProgress.lockOperationMessage;
            }
            if ((i5 & 4) != 0) {
                z2 = inProgress.isRecorded;
            }
            if ((i5 & 8) != 0) {
                i4 = inProgress.backgroundColor;
            }
            return inProgress.copy(i2, i3, z2, i4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getLockOperationImage() {
            return this.lockOperationImage;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getLockOperationMessage() {
            return this.lockOperationMessage;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsRecorded() {
            return this.isRecorded;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getBackgroundColor() {
            return this.backgroundColor;
        }

        public final InProgress copy(@DrawableRes int lockOperationImage, @StringRes int lockOperationMessage, boolean isRecorded, @ColorRes int backgroundColor) {
            return new InProgress(lockOperationImage, lockOperationMessage, isRecorded, backgroundColor);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InProgress)) {
                return false;
            }
            InProgress inProgress = (InProgress) other;
            return this.lockOperationImage == inProgress.lockOperationImage && this.lockOperationMessage == inProgress.lockOperationMessage && this.isRecorded == inProgress.isRecorded && this.backgroundColor == inProgress.backgroundColor;
        }

        public final int getBackgroundColor() {
            return this.backgroundColor;
        }

        public final int getLockOperationImage() {
            return this.lockOperationImage;
        }

        public final int getLockOperationMessage() {
            return this.lockOperationMessage;
        }

        public int hashCode() {
            return Integer.hashCode(this.backgroundColor) + J$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline0.m(this.lockOperationMessage, Integer.hashCode(this.lockOperationImage) * 31, 31), 31, this.isRecorded);
        }

        public final boolean isRecorded() {
            return this.isRecorded;
        }

        public String toString() {
            int i2 = this.lockOperationImage;
            int i3 = this.lockOperationMessage;
            boolean z2 = this.isRecorded;
            int i4 = this.backgroundColor;
            StringBuilder sbM = Camera2CapturePipeline$$ExternalSyntheticOutline0.m("InProgress(lockOperationImage=", i2, ", lockOperationMessage=", i3, ", isRecorded=");
            sbM.append(z2);
            sbM.append(", backgroundColor=");
            sbM.append(i4);
            sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sbM.toString();
        }
    }

    /* JADX INFO: compiled from: PerformLockOperationInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performlockoperation/PerformLockOperationViewState$Success;", "Lcom/amazon/rabbit/android/securedelivery/performlockoperation/PerformLockOperationViewState;", "lockOperationImage", "", "lockOperationMessage", "backGroundColor", "<init>", "(III)V", "getLockOperationImage", "()I", "getLockOperationMessage", "getBackGroundColor", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Success extends PerformLockOperationViewState {
        private final int backGroundColor;
        private final int lockOperationImage;
        private final int lockOperationMessage;

        public Success(@DrawableRes int i2, @StringRes int i3, @ColorRes int i4) {
            super(null);
            this.lockOperationImage = i2;
            this.lockOperationMessage = i3;
            this.backGroundColor = i4;
        }

        public /* synthetic */ Success(int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2, i3, (i5 & 4) != 0 ? R.color.secure_delivery_success : i4);
        }

        public static /* synthetic */ Success copy$default(Success success, int i2, int i3, int i4, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                i2 = success.lockOperationImage;
            }
            if ((i5 & 2) != 0) {
                i3 = success.lockOperationMessage;
            }
            if ((i5 & 4) != 0) {
                i4 = success.backGroundColor;
            }
            return success.copy(i2, i3, i4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getLockOperationImage() {
            return this.lockOperationImage;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getLockOperationMessage() {
            return this.lockOperationMessage;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getBackGroundColor() {
            return this.backGroundColor;
        }

        public final Success copy(@DrawableRes int lockOperationImage, @StringRes int lockOperationMessage, @ColorRes int backGroundColor) {
            return new Success(lockOperationImage, lockOperationMessage, backGroundColor);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return this.lockOperationImage == success.lockOperationImage && this.lockOperationMessage == success.lockOperationMessage && this.backGroundColor == success.backGroundColor;
        }

        public final int getBackGroundColor() {
            return this.backGroundColor;
        }

        public final int getLockOperationImage() {
            return this.lockOperationImage;
        }

        public final int getLockOperationMessage() {
            return this.lockOperationMessage;
        }

        public int hashCode() {
            return Integer.hashCode(this.backGroundColor) + F$$ExternalSyntheticOutline0.m(this.lockOperationMessage, Integer.hashCode(this.lockOperationImage) * 31, 31);
        }

        public String toString() {
            return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.backGroundColor, Camera2CapturePipeline$$ExternalSyntheticOutline0.m("Success(lockOperationImage=", this.lockOperationImage, ", lockOperationMessage=", this.lockOperationMessage, ", backGroundColor="));
        }
    }

    private PerformLockOperationViewState() {
    }

    public /* synthetic */ PerformLockOperationViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
