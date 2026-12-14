package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.scanwastecontainer;

import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.wastereturntostation.WADMGetMinimalContainerResponse;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanWasteContainerInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scanwastecontainer/ScanWasteContainerCommand;", "", "<init>", "()V", "FinishScanWasteContainer", "GetWasteContainerFromWadm", "DelegateHelpOptionClicked", "SwitchToCamera", "DispatchWADMErrorNotification", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scanwastecontainer/ScanWasteContainerCommand$DelegateHelpOptionClicked;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scanwastecontainer/ScanWasteContainerCommand$DispatchWADMErrorNotification;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scanwastecontainer/ScanWasteContainerCommand$FinishScanWasteContainer;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scanwastecontainer/ScanWasteContainerCommand$GetWasteContainerFromWadm;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scanwastecontainer/ScanWasteContainerCommand$SwitchToCamera;", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ScanWasteContainerCommand {

    /* JADX INFO: compiled from: ScanWasteContainerInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scanwastecontainer/ScanWasteContainerCommand$DelegateHelpOptionClicked;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scanwastecontainer/ScanWasteContainerCommand;", "tag", "", "<init>", "(Ljava/lang/String;)V", "getTag", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DelegateHelpOptionClicked extends ScanWasteContainerCommand {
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

    /* JADX INFO: compiled from: ScanWasteContainerInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scanwastecontainer/ScanWasteContainerCommand$DispatchWADMErrorNotification;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scanwastecontainer/ScanWasteContainerCommand;", "<init>", "()V", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DispatchWADMErrorNotification extends ScanWasteContainerCommand {
        public static final DispatchWADMErrorNotification INSTANCE = new DispatchWADMErrorNotification();

        private DispatchWADMErrorNotification() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ScanWasteContainerInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scanwastecontainer/ScanWasteContainerCommand$FinishScanWasteContainer;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scanwastecontainer/ScanWasteContainerCommand;", "scannedContainer", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wastereturntostation/WADMGetMinimalContainerResponse;", "<init>", "(Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wastereturntostation/WADMGetMinimalContainerResponse;)V", "getScannedContainer", "()Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wastereturntostation/WADMGetMinimalContainerResponse;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class FinishScanWasteContainer extends ScanWasteContainerCommand {
        private final WADMGetMinimalContainerResponse scannedContainer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FinishScanWasteContainer(WADMGetMinimalContainerResponse scannedContainer) {
            super(null);
            Intrinsics.checkNotNullParameter(scannedContainer, "scannedContainer");
            this.scannedContainer = scannedContainer;
        }

        public static /* synthetic */ FinishScanWasteContainer copy$default(FinishScanWasteContainer finishScanWasteContainer, WADMGetMinimalContainerResponse wADMGetMinimalContainerResponse, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                wADMGetMinimalContainerResponse = finishScanWasteContainer.scannedContainer;
            }
            return finishScanWasteContainer.copy(wADMGetMinimalContainerResponse);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final WADMGetMinimalContainerResponse getScannedContainer() {
            return this.scannedContainer;
        }

        public final FinishScanWasteContainer copy(WADMGetMinimalContainerResponse scannedContainer) {
            Intrinsics.checkNotNullParameter(scannedContainer, "scannedContainer");
            return new FinishScanWasteContainer(scannedContainer);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FinishScanWasteContainer) && Intrinsics.areEqual(this.scannedContainer, ((FinishScanWasteContainer) other).scannedContainer);
        }

        public final WADMGetMinimalContainerResponse getScannedContainer() {
            return this.scannedContainer;
        }

        public int hashCode() {
            return this.scannedContainer.hashCode();
        }

        public String toString() {
            return "FinishScanWasteContainer(scannedContainer=" + this.scannedContainer + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ScanWasteContainerInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scanwastecontainer/ScanWasteContainerCommand$GetWasteContainerFromWadm;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scanwastecontainer/ScanWasteContainerCommand;", "scannedContainerId", "", "<init>", "(Ljava/lang/String;)V", "getScannedContainerId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class GetWasteContainerFromWadm extends ScanWasteContainerCommand {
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

    /* JADX INFO: compiled from: ScanWasteContainerInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scanwastecontainer/ScanWasteContainerCommand$SwitchToCamera;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scanwastecontainer/ScanWasteContainerCommand;", "<init>", "()V", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SwitchToCamera extends ScanWasteContainerCommand {
        public static final SwitchToCamera INSTANCE = new SwitchToCamera();

        private SwitchToCamera() {
            super(null);
        }
    }

    private ScanWasteContainerCommand() {
    }

    public /* synthetic */ ScanWasteContainerCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
