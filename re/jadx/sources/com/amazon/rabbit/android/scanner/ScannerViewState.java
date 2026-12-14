package com.amazon.rabbit.android.scanner;

import com.amazon.rabbit.android.bunny.DeltaItinerarySyncManager;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.shared.ValidationType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScannerViewState.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB3\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J:\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0014\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/android/scanner/ScannerViewState;", "", "flashlightOn", "", "scanFeedbackTextId", "", "validationType", "Lcom/amazon/rabbit/android/shared/ValidationType;", "isScannerEnabled", "<init>", "(ZLjava/lang/Integer;Lcom/amazon/rabbit/android/shared/ValidationType;Z)V", "getFlashlightOn", "()Z", "getScanFeedbackTextId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getValidationType", "()Lcom/amazon/rabbit/android/shared/ValidationType;", "component1", "component2", "component3", "component4", "copy", "(ZLjava/lang/Integer;Lcom/amazon/rabbit/android/shared/ValidationType;Z)Lcom/amazon/rabbit/android/scanner/ScannerViewState;", "equals", "other", "hashCode", "toString", "", "Factory", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ScannerViewState {

    /* JADX INFO: renamed from: Factory, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean flashlightOn;
    private final boolean isScannerEnabled;
    private final Integer scanFeedbackTextId;
    private final ValidationType validationType;

    /* JADX INFO: renamed from: com.amazon.rabbit.android.scanner.ScannerViewState$Factory, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ScannerViewState.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u001d\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u001d\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u001d\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/scanner/ScannerViewState$Factory;", "", "<init>", "()V", "ready", "Lcom/amazon/rabbit/android/scanner/ScannerViewState;", "flashlightOn", "", "loading", "scanFeedbackTextId", "", "(ZLjava/lang/Integer;)Lcom/amazon/rabbit/android/scanner/ScannerViewState;", "success", DeltaItinerarySyncManager.METRIC_ITINERARY_SYNC_ATTEMPT_FAILURE, "warning", "pauseScanning", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ScannerViewState failure(boolean flashlightOn, Integer scanFeedbackTextId) {
            return new ScannerViewState(flashlightOn, scanFeedbackTextId, ValidationType.FAILURE, false, 8, null);
        }

        public final ScannerViewState loading(boolean flashlightOn, Integer scanFeedbackTextId) {
            return new ScannerViewState(flashlightOn, scanFeedbackTextId, ValidationType.LOADING, false, 8, null);
        }

        public final ScannerViewState pauseScanning(boolean flashlightOn) {
            return new ScannerViewState(flashlightOn, null, null, false, 14, null);
        }

        public final ScannerViewState ready(boolean flashlightOn) {
            return new ScannerViewState(flashlightOn, null, null, true, 6, null);
        }

        public final ScannerViewState success(boolean flashlightOn, Integer scanFeedbackTextId) {
            return new ScannerViewState(flashlightOn, scanFeedbackTextId, ValidationType.SUCCESS, false, 8, null);
        }

        public final ScannerViewState warning(boolean flashlightOn, Integer scanFeedbackTextId) {
            return new ScannerViewState(flashlightOn, scanFeedbackTextId, ValidationType.WARNING, false, 8, null);
        }
    }

    public ScannerViewState() {
        this(false, null, null, false, 15, null);
    }

    public ScannerViewState(boolean z2, Integer num, ValidationType validationType, boolean z3) {
        this.flashlightOn = z2;
        this.scanFeedbackTextId = num;
        this.validationType = validationType;
        this.isScannerEnabled = z3;
    }

    public /* synthetic */ ScannerViewState(boolean z2, Integer num, ValidationType validationType, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z2, (i2 & 2) != 0 ? null : num, (i2 & 4) != 0 ? null : validationType, (i2 & 8) != 0 ? false : z3);
    }

    public static /* synthetic */ ScannerViewState copy$default(ScannerViewState scannerViewState, boolean z2, Integer num, ValidationType validationType, boolean z3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = scannerViewState.flashlightOn;
        }
        if ((i2 & 2) != 0) {
            num = scannerViewState.scanFeedbackTextId;
        }
        if ((i2 & 4) != 0) {
            validationType = scannerViewState.validationType;
        }
        if ((i2 & 8) != 0) {
            z3 = scannerViewState.isScannerEnabled;
        }
        return scannerViewState.copy(z2, num, validationType, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getFlashlightOn() {
        return this.flashlightOn;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getScanFeedbackTextId() {
        return this.scanFeedbackTextId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ValidationType getValidationType() {
        return this.validationType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsScannerEnabled() {
        return this.isScannerEnabled;
    }

    public final ScannerViewState copy(boolean flashlightOn, Integer scanFeedbackTextId, ValidationType validationType, boolean isScannerEnabled) {
        return new ScannerViewState(flashlightOn, scanFeedbackTextId, validationType, isScannerEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScannerViewState)) {
            return false;
        }
        ScannerViewState scannerViewState = (ScannerViewState) other;
        return this.flashlightOn == scannerViewState.flashlightOn && Intrinsics.areEqual(this.scanFeedbackTextId, scannerViewState.scanFeedbackTextId) && this.validationType == scannerViewState.validationType && this.isScannerEnabled == scannerViewState.isScannerEnabled;
    }

    public final boolean getFlashlightOn() {
        return this.flashlightOn;
    }

    public final Integer getScanFeedbackTextId() {
        return this.scanFeedbackTextId;
    }

    public final ValidationType getValidationType() {
        return this.validationType;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.flashlightOn) * 31;
        Integer num = this.scanFeedbackTextId;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        ValidationType validationType = this.validationType;
        return Boolean.hashCode(this.isScannerEnabled) + ((iHashCode2 + (validationType != null ? validationType.hashCode() : 0)) * 31);
    }

    public final boolean isScannerEnabled() {
        return this.isScannerEnabled;
    }

    public String toString() {
        return "ScannerViewState(flashlightOn=" + this.flashlightOn + ", scanFeedbackTextId=" + this.scanFeedbackTextId + ", validationType=" + this.validationType + ", isScannerEnabled=" + this.isScannerEnabled + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
