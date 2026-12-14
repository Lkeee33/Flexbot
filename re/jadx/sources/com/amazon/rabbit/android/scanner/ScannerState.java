package com.amazon.rabbit.android.scanner;

import androidx.annotation.StringRes;
import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BarcodeObserver.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\f\r\u000e\u000f\u0010\u0011B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u0004\u0018\u00010\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\u0082\u0001\u0006\u0012\u0013\u0014\u0015\u0016\u0017¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/scanner/ScannerState;", "", "<init>", "()V", "scanFeedbackTextId", "", "getScanFeedbackTextId", "()Ljava/lang/Integer;", "scannableId", "", "getScannableId", "()Ljava/lang/String;", CommunicationMetricFailedReason.SUCCESS, "Loading", "Error", "Warning", "PauseScanning", "Ready", "Lcom/amazon/rabbit/android/scanner/ScannerState$Error;", "Lcom/amazon/rabbit/android/scanner/ScannerState$Loading;", "Lcom/amazon/rabbit/android/scanner/ScannerState$PauseScanning;", "Lcom/amazon/rabbit/android/scanner/ScannerState$Ready;", "Lcom/amazon/rabbit/android/scanner/ScannerState$Success;", "Lcom/amazon/rabbit/android/scanner/ScannerState$Warning;", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ScannerState {

    /* JADX INFO: compiled from: BarcodeObserver.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J$\u0010\u000f\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0005HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/scanner/ScannerState$Error;", "Lcom/amazon/rabbit/android/scanner/ScannerState;", "scanFeedbackTextId", "", "scannableId", "", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;)V", "getScanFeedbackTextId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getScannableId", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/String;)Lcom/amazon/rabbit/android/scanner/ScannerState$Error;", "equals", "", "other", "", "hashCode", "toString", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Error extends ScannerState {
        private final Integer scanFeedbackTextId;
        private final String scannableId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(@StringRes Integer num, String scannableId) {
            super(null);
            Intrinsics.checkNotNullParameter(scannableId, "scannableId");
            this.scanFeedbackTextId = num;
            this.scannableId = scannableId;
        }

        public static /* synthetic */ Error copy$default(Error error, Integer num, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                num = error.scanFeedbackTextId;
            }
            if ((i2 & 2) != 0) {
                str = error.scannableId;
            }
            return error.copy(num, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getScanFeedbackTextId() {
            return this.scanFeedbackTextId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getScannableId() {
            return this.scannableId;
        }

        public final Error copy(@StringRes Integer scanFeedbackTextId, String scannableId) {
            Intrinsics.checkNotNullParameter(scannableId, "scannableId");
            return new Error(scanFeedbackTextId, scannableId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return Intrinsics.areEqual(this.scanFeedbackTextId, error.scanFeedbackTextId) && Intrinsics.areEqual(this.scannableId, error.scannableId);
        }

        @Override // com.amazon.rabbit.android.scanner.ScannerState
        public Integer getScanFeedbackTextId() {
            return this.scanFeedbackTextId;
        }

        @Override // com.amazon.rabbit.android.scanner.ScannerState
        public String getScannableId() {
            return this.scannableId;
        }

        public int hashCode() {
            Integer num = this.scanFeedbackTextId;
            return this.scannableId.hashCode() + ((num == null ? 0 : num.hashCode()) * 31);
        }

        public String toString() {
            return "Error(scanFeedbackTextId=" + this.scanFeedbackTextId + ", scannableId=" + this.scannableId + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: BarcodeObserver.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J$\u0010\u000f\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0005HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/scanner/ScannerState$Loading;", "Lcom/amazon/rabbit/android/scanner/ScannerState;", "scanFeedbackTextId", "", "scannableId", "", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;)V", "getScanFeedbackTextId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getScannableId", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/String;)Lcom/amazon/rabbit/android/scanner/ScannerState$Loading;", "equals", "", "other", "", "hashCode", "toString", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Loading extends ScannerState {
        private final Integer scanFeedbackTextId;
        private final String scannableId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Loading(@StringRes Integer num, String scannableId) {
            super(null);
            Intrinsics.checkNotNullParameter(scannableId, "scannableId");
            this.scanFeedbackTextId = num;
            this.scannableId = scannableId;
        }

        public static /* synthetic */ Loading copy$default(Loading loading, Integer num, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                num = loading.scanFeedbackTextId;
            }
            if ((i2 & 2) != 0) {
                str = loading.scannableId;
            }
            return loading.copy(num, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getScanFeedbackTextId() {
            return this.scanFeedbackTextId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getScannableId() {
            return this.scannableId;
        }

        public final Loading copy(@StringRes Integer scanFeedbackTextId, String scannableId) {
            Intrinsics.checkNotNullParameter(scannableId, "scannableId");
            return new Loading(scanFeedbackTextId, scannableId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Loading)) {
                return false;
            }
            Loading loading = (Loading) other;
            return Intrinsics.areEqual(this.scanFeedbackTextId, loading.scanFeedbackTextId) && Intrinsics.areEqual(this.scannableId, loading.scannableId);
        }

        @Override // com.amazon.rabbit.android.scanner.ScannerState
        public Integer getScanFeedbackTextId() {
            return this.scanFeedbackTextId;
        }

        @Override // com.amazon.rabbit.android.scanner.ScannerState
        public String getScannableId() {
            return this.scannableId;
        }

        public int hashCode() {
            Integer num = this.scanFeedbackTextId;
            return this.scannableId.hashCode() + ((num == null ? 0 : num.hashCode()) * 31);
        }

        public String toString() {
            return "Loading(scanFeedbackTextId=" + this.scanFeedbackTextId + ", scannableId=" + this.scannableId + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: BarcodeObserver.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J&\u0010\u000f\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0005HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/scanner/ScannerState$PauseScanning;", "Lcom/amazon/rabbit/android/scanner/ScannerState;", "scanFeedbackTextId", "", "scannableId", "", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;)V", "getScanFeedbackTextId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getScannableId", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/String;)Lcom/amazon/rabbit/android/scanner/ScannerState$PauseScanning;", "equals", "", "other", "", "hashCode", "toString", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PauseScanning extends ScannerState {
        private final Integer scanFeedbackTextId;
        private final String scannableId;

        /* JADX WARN: Multi-variable type inference failed */
        public PauseScanning() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public PauseScanning(@StringRes Integer num, String str) {
            super(null);
            this.scanFeedbackTextId = num;
            this.scannableId = str;
        }

        public /* synthetic */ PauseScanning(Integer num, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : num, (i2 & 2) != 0 ? null : str);
        }

        public static /* synthetic */ PauseScanning copy$default(PauseScanning pauseScanning, Integer num, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                num = pauseScanning.scanFeedbackTextId;
            }
            if ((i2 & 2) != 0) {
                str = pauseScanning.scannableId;
            }
            return pauseScanning.copy(num, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getScanFeedbackTextId() {
            return this.scanFeedbackTextId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getScannableId() {
            return this.scannableId;
        }

        public final PauseScanning copy(@StringRes Integer scanFeedbackTextId, String scannableId) {
            return new PauseScanning(scanFeedbackTextId, scannableId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PauseScanning)) {
                return false;
            }
            PauseScanning pauseScanning = (PauseScanning) other;
            return Intrinsics.areEqual(this.scanFeedbackTextId, pauseScanning.scanFeedbackTextId) && Intrinsics.areEqual(this.scannableId, pauseScanning.scannableId);
        }

        @Override // com.amazon.rabbit.android.scanner.ScannerState
        public Integer getScanFeedbackTextId() {
            return this.scanFeedbackTextId;
        }

        @Override // com.amazon.rabbit.android.scanner.ScannerState
        public String getScannableId() {
            return this.scannableId;
        }

        public int hashCode() {
            Integer num = this.scanFeedbackTextId;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            String str = this.scannableId;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "PauseScanning(scanFeedbackTextId=" + this.scanFeedbackTextId + ", scannableId=" + this.scannableId + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: BarcodeObserver.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J&\u0010\u000f\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0005HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/scanner/ScannerState$Ready;", "Lcom/amazon/rabbit/android/scanner/ScannerState;", "scanFeedbackTextId", "", "scannableId", "", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;)V", "getScanFeedbackTextId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getScannableId", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/String;)Lcom/amazon/rabbit/android/scanner/ScannerState$Ready;", "equals", "", "other", "", "hashCode", "toString", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Ready extends ScannerState {
        private final Integer scanFeedbackTextId;
        private final String scannableId;

        /* JADX WARN: Multi-variable type inference failed */
        public Ready() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public Ready(@StringRes Integer num, String str) {
            super(null);
            this.scanFeedbackTextId = num;
            this.scannableId = str;
        }

        public /* synthetic */ Ready(Integer num, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : num, (i2 & 2) != 0 ? null : str);
        }

        public static /* synthetic */ Ready copy$default(Ready ready, Integer num, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                num = ready.scanFeedbackTextId;
            }
            if ((i2 & 2) != 0) {
                str = ready.scannableId;
            }
            return ready.copy(num, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getScanFeedbackTextId() {
            return this.scanFeedbackTextId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getScannableId() {
            return this.scannableId;
        }

        public final Ready copy(@StringRes Integer scanFeedbackTextId, String scannableId) {
            return new Ready(scanFeedbackTextId, scannableId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Ready)) {
                return false;
            }
            Ready ready = (Ready) other;
            return Intrinsics.areEqual(this.scanFeedbackTextId, ready.scanFeedbackTextId) && Intrinsics.areEqual(this.scannableId, ready.scannableId);
        }

        @Override // com.amazon.rabbit.android.scanner.ScannerState
        public Integer getScanFeedbackTextId() {
            return this.scanFeedbackTextId;
        }

        @Override // com.amazon.rabbit.android.scanner.ScannerState
        public String getScannableId() {
            return this.scannableId;
        }

        public int hashCode() {
            Integer num = this.scanFeedbackTextId;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            String str = this.scannableId;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "Ready(scanFeedbackTextId=" + this.scanFeedbackTextId + ", scannableId=" + this.scannableId + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: BarcodeObserver.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J$\u0010\u000f\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0005HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/scanner/ScannerState$Success;", "Lcom/amazon/rabbit/android/scanner/ScannerState;", "scanFeedbackTextId", "", "scannableId", "", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;)V", "getScanFeedbackTextId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getScannableId", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/String;)Lcom/amazon/rabbit/android/scanner/ScannerState$Success;", "equals", "", "other", "", "hashCode", "toString", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Success extends ScannerState {
        private final Integer scanFeedbackTextId;
        private final String scannableId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(@StringRes Integer num, String scannableId) {
            super(null);
            Intrinsics.checkNotNullParameter(scannableId, "scannableId");
            this.scanFeedbackTextId = num;
            this.scannableId = scannableId;
        }

        public static /* synthetic */ Success copy$default(Success success, Integer num, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                num = success.scanFeedbackTextId;
            }
            if ((i2 & 2) != 0) {
                str = success.scannableId;
            }
            return success.copy(num, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getScanFeedbackTextId() {
            return this.scanFeedbackTextId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getScannableId() {
            return this.scannableId;
        }

        public final Success copy(@StringRes Integer scanFeedbackTextId, String scannableId) {
            Intrinsics.checkNotNullParameter(scannableId, "scannableId");
            return new Success(scanFeedbackTextId, scannableId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return Intrinsics.areEqual(this.scanFeedbackTextId, success.scanFeedbackTextId) && Intrinsics.areEqual(this.scannableId, success.scannableId);
        }

        @Override // com.amazon.rabbit.android.scanner.ScannerState
        public Integer getScanFeedbackTextId() {
            return this.scanFeedbackTextId;
        }

        @Override // com.amazon.rabbit.android.scanner.ScannerState
        public String getScannableId() {
            return this.scannableId;
        }

        public int hashCode() {
            Integer num = this.scanFeedbackTextId;
            return this.scannableId.hashCode() + ((num == null ? 0 : num.hashCode()) * 31);
        }

        public String toString() {
            return "Success(scanFeedbackTextId=" + this.scanFeedbackTextId + ", scannableId=" + this.scannableId + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: BarcodeObserver.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J$\u0010\u000f\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0005HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/scanner/ScannerState$Warning;", "Lcom/amazon/rabbit/android/scanner/ScannerState;", "scanFeedbackTextId", "", "scannableId", "", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;)V", "getScanFeedbackTextId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getScannableId", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/String;)Lcom/amazon/rabbit/android/scanner/ScannerState$Warning;", "equals", "", "other", "", "hashCode", "toString", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Warning extends ScannerState {
        private final Integer scanFeedbackTextId;
        private final String scannableId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Warning(@StringRes Integer num, String scannableId) {
            super(null);
            Intrinsics.checkNotNullParameter(scannableId, "scannableId");
            this.scanFeedbackTextId = num;
            this.scannableId = scannableId;
        }

        public static /* synthetic */ Warning copy$default(Warning warning, Integer num, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                num = warning.scanFeedbackTextId;
            }
            if ((i2 & 2) != 0) {
                str = warning.scannableId;
            }
            return warning.copy(num, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getScanFeedbackTextId() {
            return this.scanFeedbackTextId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getScannableId() {
            return this.scannableId;
        }

        public final Warning copy(@StringRes Integer scanFeedbackTextId, String scannableId) {
            Intrinsics.checkNotNullParameter(scannableId, "scannableId");
            return new Warning(scanFeedbackTextId, scannableId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Warning)) {
                return false;
            }
            Warning warning = (Warning) other;
            return Intrinsics.areEqual(this.scanFeedbackTextId, warning.scanFeedbackTextId) && Intrinsics.areEqual(this.scannableId, warning.scannableId);
        }

        @Override // com.amazon.rabbit.android.scanner.ScannerState
        public Integer getScanFeedbackTextId() {
            return this.scanFeedbackTextId;
        }

        @Override // com.amazon.rabbit.android.scanner.ScannerState
        public String getScannableId() {
            return this.scannableId;
        }

        public int hashCode() {
            Integer num = this.scanFeedbackTextId;
            return this.scannableId.hashCode() + ((num == null ? 0 : num.hashCode()) * 31);
        }

        public String toString() {
            return "Warning(scanFeedbackTextId=" + this.scanFeedbackTextId + ", scannableId=" + this.scannableId + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private ScannerState() {
    }

    public /* synthetic */ ScannerState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract Integer getScanFeedbackTextId();

    public abstract String getScannableId();
}
