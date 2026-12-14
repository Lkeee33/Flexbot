package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.scancontainerwithcamera;

import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.wastereturntostation.WADMGetMinimalContainerResponse;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanContainerWithCameraInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainerwithcamera/ScanContainerWithCameraCommand;", "", "<init>", "()V", "FinishScanContainer", "GetWasteContainerFromWadm", "DelegateHelpOptionClicked", "SwitchToManualEntry", "ShowScanErrorFeedback", "DispatchWADMErrorNotification", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainerwithcamera/ScanContainerWithCameraCommand$DelegateHelpOptionClicked;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainerwithcamera/ScanContainerWithCameraCommand$DispatchWADMErrorNotification;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainerwithcamera/ScanContainerWithCameraCommand$FinishScanContainer;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainerwithcamera/ScanContainerWithCameraCommand$GetWasteContainerFromWadm;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainerwithcamera/ScanContainerWithCameraCommand$ShowScanErrorFeedback;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainerwithcamera/ScanContainerWithCameraCommand$SwitchToManualEntry;", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ScanContainerWithCameraCommand {

    /* JADX INFO: compiled from: ScanContainerWithCameraInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainerwithcamera/ScanContainerWithCameraCommand$DelegateHelpOptionClicked;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainerwithcamera/ScanContainerWithCameraCommand;", "tag", "", "<init>", "(Ljava/lang/String;)V", "getTag", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DelegateHelpOptionClicked extends ScanContainerWithCameraCommand {
        private final String tag;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DelegateHelpOptionClicked(String tag) {
            super(null);
            Intrinsics.checkNotNullParameter(tag, "tag");
            this.tag = tag;
        }

        public static /* synthetic */ DelegateHelpOptionClicked copy$default(DelegateHelpOptionClicked delegateHelpOptionClicked, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = delegateHelpOptionClicked.tag;
            }
            return delegateHelpOptionClicked.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTag() {
            return this.tag;
        }

        public final DelegateHelpOptionClicked copy(String tag) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            return new DelegateHelpOptionClicked(tag);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DelegateHelpOptionClicked) && Intrinsics.areEqual(this.tag, ((DelegateHelpOptionClicked) other).tag);
        }

        public final String getTag() {
            return this.tag;
        }

        public int hashCode() {
            return this.tag.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("DelegateHelpOptionClicked(tag=", this.tag, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: ScanContainerWithCameraInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainerwithcamera/ScanContainerWithCameraCommand$DispatchWADMErrorNotification;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainerwithcamera/ScanContainerWithCameraCommand;", "<init>", "()V", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DispatchWADMErrorNotification extends ScanContainerWithCameraCommand {
        public static final DispatchWADMErrorNotification INSTANCE = new DispatchWADMErrorNotification();

        private DispatchWADMErrorNotification() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ScanContainerWithCameraInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainerwithcamera/ScanContainerWithCameraCommand$FinishScanContainer;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainerwithcamera/ScanContainerWithCameraCommand;", "scannedContainer", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wastereturntostation/WADMGetMinimalContainerResponse;", "<init>", "(Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wastereturntostation/WADMGetMinimalContainerResponse;)V", "getScannedContainer", "()Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wastereturntostation/WADMGetMinimalContainerResponse;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class FinishScanContainer extends ScanContainerWithCameraCommand {
        private final WADMGetMinimalContainerResponse scannedContainer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FinishScanContainer(WADMGetMinimalContainerResponse scannedContainer) {
            super(null);
            Intrinsics.checkNotNullParameter(scannedContainer, "scannedContainer");
            this.scannedContainer = scannedContainer;
        }

        public static /* synthetic */ FinishScanContainer copy$default(FinishScanContainer finishScanContainer, WADMGetMinimalContainerResponse wADMGetMinimalContainerResponse, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                wADMGetMinimalContainerResponse = finishScanContainer.scannedContainer;
            }
            return finishScanContainer.copy(wADMGetMinimalContainerResponse);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final WADMGetMinimalContainerResponse getScannedContainer() {
            return this.scannedContainer;
        }

        public final FinishScanContainer copy(WADMGetMinimalContainerResponse scannedContainer) {
            Intrinsics.checkNotNullParameter(scannedContainer, "scannedContainer");
            return new FinishScanContainer(scannedContainer);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FinishScanContainer) && Intrinsics.areEqual(this.scannedContainer, ((FinishScanContainer) other).scannedContainer);
        }

        public final WADMGetMinimalContainerResponse getScannedContainer() {
            return this.scannedContainer;
        }

        public int hashCode() {
            return this.scannedContainer.hashCode();
        }

        public String toString() {
            return "FinishScanContainer(scannedContainer=" + this.scannedContainer + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ScanContainerWithCameraInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainerwithcamera/ScanContainerWithCameraCommand$GetWasteContainerFromWadm;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainerwithcamera/ScanContainerWithCameraCommand;", "scannedContainerId", "", "<init>", "(Ljava/lang/String;)V", "getScannedContainerId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class GetWasteContainerFromWadm extends ScanContainerWithCameraCommand {
        private final String scannedContainerId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetWasteContainerFromWadm(String scannedContainerId) {
            super(null);
            Intrinsics.checkNotNullParameter(scannedContainerId, "scannedContainerId");
            this.scannedContainerId = scannedContainerId;
        }

        public static /* synthetic */ GetWasteContainerFromWadm copy$default(GetWasteContainerFromWadm getWasteContainerFromWadm, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = getWasteContainerFromWadm.scannedContainerId;
            }
            return getWasteContainerFromWadm.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getScannedContainerId() {
            return this.scannedContainerId;
        }

        public final GetWasteContainerFromWadm copy(String scannedContainerId) {
            Intrinsics.checkNotNullParameter(scannedContainerId, "scannedContainerId");
            return new GetWasteContainerFromWadm(scannedContainerId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GetWasteContainerFromWadm) && Intrinsics.areEqual(this.scannedContainerId, ((GetWasteContainerFromWadm) other).scannedContainerId);
        }

        public final String getScannedContainerId() {
            return this.scannedContainerId;
        }

        public int hashCode() {
            return this.scannedContainerId.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("GetWasteContainerFromWadm(scannedContainerId=", this.scannedContainerId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: ScanContainerWithCameraInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainerwithcamera/ScanContainerWithCameraCommand$ShowScanErrorFeedback;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainerwithcamera/ScanContainerWithCameraCommand;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ShowScanErrorFeedback extends ScanContainerWithCameraCommand {
        private final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowScanErrorFeedback(String message) {
            super(null);
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
        }

        public static /* synthetic */ ShowScanErrorFeedback copy$default(ShowScanErrorFeedback showScanErrorFeedback, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = showScanErrorFeedback.message;
            }
            return showScanErrorFeedback.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final ShowScanErrorFeedback copy(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new ShowScanErrorFeedback(message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowScanErrorFeedback) && Intrinsics.areEqual(this.message, ((ShowScanErrorFeedback) other).message);
        }

        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("ShowScanErrorFeedback(message=", this.message, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: ScanContainerWithCameraInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainerwithcamera/ScanContainerWithCameraCommand$SwitchToManualEntry;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainerwithcamera/ScanContainerWithCameraCommand;", "<init>", "()V", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SwitchToManualEntry extends ScanContainerWithCameraCommand {
        public static final SwitchToManualEntry INSTANCE = new SwitchToManualEntry();

        private SwitchToManualEntry() {
            super(null);
        }
    }

    private ScanContainerWithCameraCommand() {
    }

    public /* synthetic */ ScanContainerWithCameraCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
