package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.wasteworkflowmanager;

import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.scancontainerwithcamera.ScanContainerWithCameraContract;
import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.scanwastecontainer.ScanWasteContainerContract;
import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.selectwaste.SelectWasteContract;
import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.wasteform.wasteformreview.WasteFormReviewContract;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WasteWorkflowManagerInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteworkflowmanager/WasteWorkflowManagerCommand;", "", "<init>", "()V", "DetachCurrentAttachedChildRouter", "AttachSelectWaste", "AttachScanWasteContainer", "AttachScanContainerWithCamera", "AttachReviewForm", "ContinueToReturnsFlow", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteworkflowmanager/WasteWorkflowManagerCommand$AttachReviewForm;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteworkflowmanager/WasteWorkflowManagerCommand$AttachScanContainerWithCamera;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteworkflowmanager/WasteWorkflowManagerCommand$AttachScanWasteContainer;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteworkflowmanager/WasteWorkflowManagerCommand$AttachSelectWaste;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteworkflowmanager/WasteWorkflowManagerCommand$ContinueToReturnsFlow;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteworkflowmanager/WasteWorkflowManagerCommand$DetachCurrentAttachedChildRouter;", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class WasteWorkflowManagerCommand {

    /* JADX INFO: compiled from: WasteWorkflowManagerInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteworkflowmanager/WasteWorkflowManagerCommand$AttachReviewForm;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteworkflowmanager/WasteWorkflowManagerCommand;", "contract", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteform/wasteformreview/WasteFormReviewContract;", "<init>", "(Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteform/wasteformreview/WasteFormReviewContract;)V", "getContract", "()Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteform/wasteformreview/WasteFormReviewContract;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AttachReviewForm extends WasteWorkflowManagerCommand {
        private final WasteFormReviewContract contract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AttachReviewForm(WasteFormReviewContract contract) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
        }

        public static /* synthetic */ AttachReviewForm copy$default(AttachReviewForm attachReviewForm, WasteFormReviewContract wasteFormReviewContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                wasteFormReviewContract = attachReviewForm.contract;
            }
            return attachReviewForm.copy(wasteFormReviewContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final WasteFormReviewContract getContract() {
            return this.contract;
        }

        public final AttachReviewForm copy(WasteFormReviewContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new AttachReviewForm(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AttachReviewForm) && Intrinsics.areEqual(this.contract, ((AttachReviewForm) other).contract);
        }

        public final WasteFormReviewContract getContract() {
            return this.contract;
        }

        public int hashCode() {
            return this.contract.hashCode();
        }

        public String toString() {
            return "AttachReviewForm(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: WasteWorkflowManagerInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteworkflowmanager/WasteWorkflowManagerCommand$AttachScanContainerWithCamera;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteworkflowmanager/WasteWorkflowManagerCommand;", "contract", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainerwithcamera/ScanContainerWithCameraContract;", "<init>", "(Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainerwithcamera/ScanContainerWithCameraContract;)V", "getContract", "()Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainerwithcamera/ScanContainerWithCameraContract;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AttachScanContainerWithCamera extends WasteWorkflowManagerCommand {
        private final ScanContainerWithCameraContract contract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AttachScanContainerWithCamera(ScanContainerWithCameraContract contract) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
        }

        public static /* synthetic */ AttachScanContainerWithCamera copy$default(AttachScanContainerWithCamera attachScanContainerWithCamera, ScanContainerWithCameraContract scanContainerWithCameraContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                scanContainerWithCameraContract = attachScanContainerWithCamera.contract;
            }
            return attachScanContainerWithCamera.copy(scanContainerWithCameraContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ScanContainerWithCameraContract getContract() {
            return this.contract;
        }

        public final AttachScanContainerWithCamera copy(ScanContainerWithCameraContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new AttachScanContainerWithCamera(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AttachScanContainerWithCamera) && Intrinsics.areEqual(this.contract, ((AttachScanContainerWithCamera) other).contract);
        }

        public final ScanContainerWithCameraContract getContract() {
            return this.contract;
        }

        public int hashCode() {
            return this.contract.hashCode();
        }

        public String toString() {
            return "AttachScanContainerWithCamera(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: WasteWorkflowManagerInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteworkflowmanager/WasteWorkflowManagerCommand$AttachScanWasteContainer;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteworkflowmanager/WasteWorkflowManagerCommand;", "contract", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scanwastecontainer/ScanWasteContainerContract;", "showScanLink", "", "<init>", "(Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scanwastecontainer/ScanWasteContainerContract;Z)V", "getContract", "()Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scanwastecontainer/ScanWasteContainerContract;", "getShowScanLink", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AttachScanWasteContainer extends WasteWorkflowManagerCommand {
        private final ScanWasteContainerContract contract;
        private final boolean showScanLink;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AttachScanWasteContainer(ScanWasteContainerContract contract, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
            this.showScanLink = z2;
        }

        public /* synthetic */ AttachScanWasteContainer(ScanWasteContainerContract scanWasteContainerContract, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(scanWasteContainerContract, (i2 & 2) != 0 ? false : z2);
        }

        public static /* synthetic */ AttachScanWasteContainer copy$default(AttachScanWasteContainer attachScanWasteContainer, ScanWasteContainerContract scanWasteContainerContract, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                scanWasteContainerContract = attachScanWasteContainer.contract;
            }
            if ((i2 & 2) != 0) {
                z2 = attachScanWasteContainer.showScanLink;
            }
            return attachScanWasteContainer.copy(scanWasteContainerContract, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ScanWasteContainerContract getContract() {
            return this.contract;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getShowScanLink() {
            return this.showScanLink;
        }

        public final AttachScanWasteContainer copy(ScanWasteContainerContract contract, boolean showScanLink) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new AttachScanWasteContainer(contract, showScanLink);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AttachScanWasteContainer)) {
                return false;
            }
            AttachScanWasteContainer attachScanWasteContainer = (AttachScanWasteContainer) other;
            return Intrinsics.areEqual(this.contract, attachScanWasteContainer.contract) && this.showScanLink == attachScanWasteContainer.showScanLink;
        }

        public final ScanWasteContainerContract getContract() {
            return this.contract;
        }

        public final boolean getShowScanLink() {
            return this.showScanLink;
        }

        public int hashCode() {
            return Boolean.hashCode(this.showScanLink) + (this.contract.hashCode() * 31);
        }

        public String toString() {
            return "AttachScanWasteContainer(contract=" + this.contract + ", showScanLink=" + this.showScanLink + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: WasteWorkflowManagerInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteworkflowmanager/WasteWorkflowManagerCommand$AttachSelectWaste;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteworkflowmanager/WasteWorkflowManagerCommand;", "contract", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/selectwaste/SelectWasteContract;", "<init>", "(Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/selectwaste/SelectWasteContract;)V", "getContract", "()Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/selectwaste/SelectWasteContract;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AttachSelectWaste extends WasteWorkflowManagerCommand {
        private final SelectWasteContract contract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AttachSelectWaste(SelectWasteContract contract) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
        }

        public static /* synthetic */ AttachSelectWaste copy$default(AttachSelectWaste attachSelectWaste, SelectWasteContract selectWasteContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                selectWasteContract = attachSelectWaste.contract;
            }
            return attachSelectWaste.copy(selectWasteContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SelectWasteContract getContract() {
            return this.contract;
        }

        public final AttachSelectWaste copy(SelectWasteContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new AttachSelectWaste(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AttachSelectWaste) && Intrinsics.areEqual(this.contract, ((AttachSelectWaste) other).contract);
        }

        public final SelectWasteContract getContract() {
            return this.contract;
        }

        public int hashCode() {
            return this.contract.hashCode();
        }

        public String toString() {
            return "AttachSelectWaste(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: WasteWorkflowManagerInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteworkflowmanager/WasteWorkflowManagerCommand$ContinueToReturnsFlow;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteworkflowmanager/WasteWorkflowManagerCommand;", "<init>", "()V", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ContinueToReturnsFlow extends WasteWorkflowManagerCommand {
        public static final ContinueToReturnsFlow INSTANCE = new ContinueToReturnsFlow();

        private ContinueToReturnsFlow() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: WasteWorkflowManagerInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteworkflowmanager/WasteWorkflowManagerCommand$DetachCurrentAttachedChildRouter;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteworkflowmanager/WasteWorkflowManagerCommand;", "<init>", "()V", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DetachCurrentAttachedChildRouter extends WasteWorkflowManagerCommand {
        public static final DetachCurrentAttachedChildRouter INSTANCE = new DetachCurrentAttachedChildRouter();

        private DetachCurrentAttachedChildRouter() {
            super(null);
        }
    }

    private WasteWorkflowManagerCommand() {
    }

    public /* synthetic */ WasteWorkflowManagerCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
