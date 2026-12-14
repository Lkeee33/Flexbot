package com.amazon.rabbit.business.processrearrivalqrcodescan;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProcessReArrivalQRCodeScanInteractor.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u000b\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000eB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u000b\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/business/processrearrivalqrcodescan/ProcessReArrivalQRCodeScanEvent;", "", "<init>", "()V", "Init", "BarcodeScanned", "UpdateSessionSuccessfully", "UpdateSessionNetworkSyncFailError", "UpdateSessionDataSyncFailError", "HideLoader", "ShowLoader", "UpdateSessionQRCodeFailure", "UpdateSessionGenericFailureError", "UpdateSessionInvalidQRError", "UpdateSessionIncorrectLocationError", "Lcom/amazon/rabbit/business/processrearrivalqrcodescan/ProcessReArrivalQRCodeScanEvent$BarcodeScanned;", "Lcom/amazon/rabbit/business/processrearrivalqrcodescan/ProcessReArrivalQRCodeScanEvent$HideLoader;", "Lcom/amazon/rabbit/business/processrearrivalqrcodescan/ProcessReArrivalQRCodeScanEvent$Init;", "Lcom/amazon/rabbit/business/processrearrivalqrcodescan/ProcessReArrivalQRCodeScanEvent$ShowLoader;", "Lcom/amazon/rabbit/business/processrearrivalqrcodescan/ProcessReArrivalQRCodeScanEvent$UpdateSessionDataSyncFailError;", "Lcom/amazon/rabbit/business/processrearrivalqrcodescan/ProcessReArrivalQRCodeScanEvent$UpdateSessionGenericFailureError;", "Lcom/amazon/rabbit/business/processrearrivalqrcodescan/ProcessReArrivalQRCodeScanEvent$UpdateSessionIncorrectLocationError;", "Lcom/amazon/rabbit/business/processrearrivalqrcodescan/ProcessReArrivalQRCodeScanEvent$UpdateSessionInvalidQRError;", "Lcom/amazon/rabbit/business/processrearrivalqrcodescan/ProcessReArrivalQRCodeScanEvent$UpdateSessionNetworkSyncFailError;", "Lcom/amazon/rabbit/business/processrearrivalqrcodescan/ProcessReArrivalQRCodeScanEvent$UpdateSessionQRCodeFailure;", "Lcom/amazon/rabbit/business/processrearrivalqrcodescan/ProcessReArrivalQRCodeScanEvent$UpdateSessionSuccessfully;", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ProcessReArrivalQRCodeScanEvent {

    /* JADX INFO: compiled from: ProcessReArrivalQRCodeScanInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/business/processrearrivalqrcodescan/ProcessReArrivalQRCodeScanEvent$BarcodeScanned;", "Lcom/amazon/rabbit/business/processrearrivalqrcodescan/ProcessReArrivalQRCodeScanEvent;", OptionalModuleUtils.BARCODE, "", "<init>", "(Ljava/lang/String;)V", "getBarcode", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class BarcodeScanned extends ProcessReArrivalQRCodeScanEvent {
        private final String barcode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BarcodeScanned(String barcode) {
            super(null);
            Intrinsics.checkNotNullParameter(barcode, "barcode");
            this.barcode = barcode;
        }

        public static /* synthetic */ BarcodeScanned copy$default(BarcodeScanned barcodeScanned, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = barcodeScanned.barcode;
            }
            return barcodeScanned.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBarcode() {
            return this.barcode;
        }

        public final BarcodeScanned copy(String barcode) {
            Intrinsics.checkNotNullParameter(barcode, "barcode");
            return new BarcodeScanned(barcode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BarcodeScanned) && Intrinsics.areEqual(this.barcode, ((BarcodeScanned) other).barcode);
        }

        public final String getBarcode() {
            return this.barcode;
        }

        public int hashCode() {
            return this.barcode.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("BarcodeScanned(barcode=", this.barcode, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: ProcessReArrivalQRCodeScanInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/business/processrearrivalqrcodescan/ProcessReArrivalQRCodeScanEvent$HideLoader;", "Lcom/amazon/rabbit/business/processrearrivalqrcodescan/ProcessReArrivalQRCodeScanEvent;", "<init>", "()V", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class HideLoader extends ProcessReArrivalQRCodeScanEvent {
        public static final HideLoader INSTANCE = new HideLoader();

        private HideLoader() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ProcessReArrivalQRCodeScanInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/business/processrearrivalqrcodescan/ProcessReArrivalQRCodeScanEvent$Init;", "Lcom/amazon/rabbit/business/processrearrivalqrcodescan/ProcessReArrivalQRCodeScanEvent;", "<init>", "()V", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Init extends ProcessReArrivalQRCodeScanEvent {
        public static final Init INSTANCE = new Init();

        private Init() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ProcessReArrivalQRCodeScanInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/business/processrearrivalqrcodescan/ProcessReArrivalQRCodeScanEvent$ShowLoader;", "Lcom/amazon/rabbit/business/processrearrivalqrcodescan/ProcessReArrivalQRCodeScanEvent;", "<init>", "()V", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ShowLoader extends ProcessReArrivalQRCodeScanEvent {
        public static final ShowLoader INSTANCE = new ShowLoader();

        private ShowLoader() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ProcessReArrivalQRCodeScanInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/business/processrearrivalqrcodescan/ProcessReArrivalQRCodeScanEvent$UpdateSessionDataSyncFailError;", "Lcom/amazon/rabbit/business/processrearrivalqrcodescan/ProcessReArrivalQRCodeScanEvent;", "<init>", "()V", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class UpdateSessionDataSyncFailError extends ProcessReArrivalQRCodeScanEvent {
        public static final UpdateSessionDataSyncFailError INSTANCE = new UpdateSessionDataSyncFailError();

        private UpdateSessionDataSyncFailError() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ProcessReArrivalQRCodeScanInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/business/processrearrivalqrcodescan/ProcessReArrivalQRCodeScanEvent$UpdateSessionGenericFailureError;", "Lcom/amazon/rabbit/business/processrearrivalqrcodescan/ProcessReArrivalQRCodeScanEvent;", "<init>", "()V", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class UpdateSessionGenericFailureError extends ProcessReArrivalQRCodeScanEvent {
        public static final UpdateSessionGenericFailureError INSTANCE = new UpdateSessionGenericFailureError();

        private UpdateSessionGenericFailureError() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ProcessReArrivalQRCodeScanInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/business/processrearrivalqrcodescan/ProcessReArrivalQRCodeScanEvent$UpdateSessionIncorrectLocationError;", "Lcom/amazon/rabbit/business/processrearrivalqrcodescan/ProcessReArrivalQRCodeScanEvent;", "<init>", "()V", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class UpdateSessionIncorrectLocationError extends ProcessReArrivalQRCodeScanEvent {
        public static final UpdateSessionIncorrectLocationError INSTANCE = new UpdateSessionIncorrectLocationError();

        private UpdateSessionIncorrectLocationError() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ProcessReArrivalQRCodeScanInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/business/processrearrivalqrcodescan/ProcessReArrivalQRCodeScanEvent$UpdateSessionInvalidQRError;", "Lcom/amazon/rabbit/business/processrearrivalqrcodescan/ProcessReArrivalQRCodeScanEvent;", "<init>", "()V", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class UpdateSessionInvalidQRError extends ProcessReArrivalQRCodeScanEvent {
        public static final UpdateSessionInvalidQRError INSTANCE = new UpdateSessionInvalidQRError();

        private UpdateSessionInvalidQRError() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ProcessReArrivalQRCodeScanInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/business/processrearrivalqrcodescan/ProcessReArrivalQRCodeScanEvent$UpdateSessionNetworkSyncFailError;", "Lcom/amazon/rabbit/business/processrearrivalqrcodescan/ProcessReArrivalQRCodeScanEvent;", "<init>", "()V", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class UpdateSessionNetworkSyncFailError extends ProcessReArrivalQRCodeScanEvent {
        public static final UpdateSessionNetworkSyncFailError INSTANCE = new UpdateSessionNetworkSyncFailError();

        private UpdateSessionNetworkSyncFailError() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ProcessReArrivalQRCodeScanInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/business/processrearrivalqrcodescan/ProcessReArrivalQRCodeScanEvent$UpdateSessionQRCodeFailure;", "Lcom/amazon/rabbit/business/processrearrivalqrcodescan/ProcessReArrivalQRCodeScanEvent;", "error", "Lcom/amazon/rabbit/business/processrearrivalqrcodescan/QRCodeFailureModes;", "<init>", "(Lcom/amazon/rabbit/business/processrearrivalqrcodescan/QRCodeFailureModes;)V", "getError", "()Lcom/amazon/rabbit/business/processrearrivalqrcodescan/QRCodeFailureModes;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UpdateSessionQRCodeFailure extends ProcessReArrivalQRCodeScanEvent {
        private final QRCodeFailureModes error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateSessionQRCodeFailure(QRCodeFailureModes error) {
            super(null);
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
        }

        public static /* synthetic */ UpdateSessionQRCodeFailure copy$default(UpdateSessionQRCodeFailure updateSessionQRCodeFailure, QRCodeFailureModes qRCodeFailureModes, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                qRCodeFailureModes = updateSessionQRCodeFailure.error;
            }
            return updateSessionQRCodeFailure.copy(qRCodeFailureModes);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final QRCodeFailureModes getError() {
            return this.error;
        }

        public final UpdateSessionQRCodeFailure copy(QRCodeFailureModes error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new UpdateSessionQRCodeFailure(error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdateSessionQRCodeFailure) && this.error == ((UpdateSessionQRCodeFailure) other).error;
        }

        public final QRCodeFailureModes getError() {
            return this.error;
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        public String toString() {
            return "UpdateSessionQRCodeFailure(error=" + this.error + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ProcessReArrivalQRCodeScanInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/business/processrearrivalqrcodescan/ProcessReArrivalQRCodeScanEvent$UpdateSessionSuccessfully;", "Lcom/amazon/rabbit/business/processrearrivalqrcodescan/ProcessReArrivalQRCodeScanEvent;", "<init>", "()V", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class UpdateSessionSuccessfully extends ProcessReArrivalQRCodeScanEvent {
        public static final UpdateSessionSuccessfully INSTANCE = new UpdateSessionSuccessfully();

        private UpdateSessionSuccessfully() {
            super(null);
        }
    }

    private ProcessReArrivalQRCodeScanEvent() {
    }

    public /* synthetic */ ProcessReArrivalQRCodeScanEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
