package com.amazon.rabbit.android.onroad.presentation.selectpackages;

import a.L$$ExternalSyntheticOutline0;
import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.onroad.presentation.selectcheckboxes.SelectCheckboxesContract;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectPackagesInteractor.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesCommand;", "", "<init>", "()V", "AttachSelectCheckboxes", "ShowGuardrailsModal", "ClearRadioRows", "Complete", "ShowScanEvidenceHardblock", "RecordScanEvidenceShadow", "Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesCommand$AttachSelectCheckboxes;", "Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesCommand$ClearRadioRows;", "Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesCommand$Complete;", "Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesCommand$RecordScanEvidenceShadow;", "Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesCommand$ShowGuardrailsModal;", "Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesCommand$ShowScanEvidenceHardblock;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SelectPackagesCommand {

    /* JADX INFO: compiled from: SelectPackagesInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesCommand$AttachSelectCheckboxes;", "Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesCommand;", "contract", "Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/SelectCheckboxesContract;", "<init>", "(Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/SelectCheckboxesContract;)V", "getContract$RabbitAndroidOnRoad_release", "()Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/SelectCheckboxesContract;", "component1", "component1$RabbitAndroidOnRoad_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AttachSelectCheckboxes extends SelectPackagesCommand {
        private final SelectCheckboxesContract contract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AttachSelectCheckboxes(SelectCheckboxesContract contract) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
        }

        public static /* synthetic */ AttachSelectCheckboxes copy$default(AttachSelectCheckboxes attachSelectCheckboxes, SelectCheckboxesContract selectCheckboxesContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                selectCheckboxesContract = attachSelectCheckboxes.contract;
            }
            return attachSelectCheckboxes.copy(selectCheckboxesContract);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidOnRoad_release, reason: from getter */
        public final SelectCheckboxesContract getContract() {
            return this.contract;
        }

        public final AttachSelectCheckboxes copy(SelectCheckboxesContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new AttachSelectCheckboxes(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AttachSelectCheckboxes) && Intrinsics.areEqual(this.contract, ((AttachSelectCheckboxes) other).contract);
        }

        public final SelectCheckboxesContract getContract$RabbitAndroidOnRoad_release() {
            return this.contract;
        }

        public int hashCode() {
            return this.contract.hashCode();
        }

        public String toString() {
            return "AttachSelectCheckboxes(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: SelectPackagesInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesCommand$ClearRadioRows;", "Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ClearRadioRows extends SelectPackagesCommand {
        public static final ClearRadioRows INSTANCE = new ClearRadioRows();

        private ClearRadioRows() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ClearRadioRows);
        }

        public int hashCode() {
            return -1135124707;
        }

        public String toString() {
            return "ClearRadioRows";
        }
    }

    /* JADX INFO: compiled from: SelectPackagesInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÀ\u0003¢\u0006\u0002\b\nJ\u0019\u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0004HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesCommand$Complete;", "Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesCommand;", "selectedIds", "", "", "<init>", "(Ljava/util/Set;)V", "getSelectedIds$RabbitAndroidOnRoad_release", "()Ljava/util/Set;", "component1", "component1$RabbitAndroidOnRoad_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends SelectPackagesCommand {
        private final Set<String> selectedIds;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(Set<String> selectedIds) {
            super(null);
            Intrinsics.checkNotNullParameter(selectedIds, "selectedIds");
            this.selectedIds = selectedIds;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Complete copy$default(Complete complete, Set set, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                set = complete.selectedIds;
            }
            return complete.copy(set);
        }

        public final Set<String> component1$RabbitAndroidOnRoad_release() {
            return this.selectedIds;
        }

        public final Complete copy(Set<String> selectedIds) {
            Intrinsics.checkNotNullParameter(selectedIds, "selectedIds");
            return new Complete(selectedIds);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && Intrinsics.areEqual(this.selectedIds, ((Complete) other).selectedIds);
        }

        public final Set<String> getSelectedIds$RabbitAndroidOnRoad_release() {
            return this.selectedIds;
        }

        public int hashCode() {
            return this.selectedIds.hashCode();
        }

        public String toString() {
            return L$$ExternalSyntheticOutline0.m("Complete(selectedIds=", CrashDetailKeys.CLOSED_PARENTHESIS, this.selectedIds);
        }
    }

    /* JADX INFO: compiled from: SelectPackagesInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000bJ\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesCommand$RecordScanEvidenceShadow;", "Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesCommand;", "scannableId", "", "trId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getScannableId$RabbitAndroidOnRoad_release", "()Ljava/lang/String;", "getTrId$RabbitAndroidOnRoad_release", "component1", "component1$RabbitAndroidOnRoad_release", "component2", "component2$RabbitAndroidOnRoad_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RecordScanEvidenceShadow extends SelectPackagesCommand {
        private final String scannableId;
        private final String trId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RecordScanEvidenceShadow(String scannableId, String trId) {
            super(null);
            Intrinsics.checkNotNullParameter(scannableId, "scannableId");
            Intrinsics.checkNotNullParameter(trId, "trId");
            this.scannableId = scannableId;
            this.trId = trId;
        }

        public static /* synthetic */ RecordScanEvidenceShadow copy$default(RecordScanEvidenceShadow recordScanEvidenceShadow, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = recordScanEvidenceShadow.scannableId;
            }
            if ((i2 & 2) != 0) {
                str2 = recordScanEvidenceShadow.trId;
            }
            return recordScanEvidenceShadow.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidOnRoad_release, reason: from getter */
        public final String getScannableId() {
            return this.scannableId;
        }

        /* JADX INFO: renamed from: component2$RabbitAndroidOnRoad_release, reason: from getter */
        public final String getTrId() {
            return this.trId;
        }

        public final RecordScanEvidenceShadow copy(String scannableId, String trId) {
            Intrinsics.checkNotNullParameter(scannableId, "scannableId");
            Intrinsics.checkNotNullParameter(trId, "trId");
            return new RecordScanEvidenceShadow(scannableId, trId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RecordScanEvidenceShadow)) {
                return false;
            }
            RecordScanEvidenceShadow recordScanEvidenceShadow = (RecordScanEvidenceShadow) other;
            return Intrinsics.areEqual(this.scannableId, recordScanEvidenceShadow.scannableId) && Intrinsics.areEqual(this.trId, recordScanEvidenceShadow.trId);
        }

        public final String getScannableId$RabbitAndroidOnRoad_release() {
            return this.scannableId;
        }

        public final String getTrId$RabbitAndroidOnRoad_release() {
            return this.trId;
        }

        public int hashCode() {
            return this.trId.hashCode() + (this.scannableId.hashCode() * 31);
        }

        public String toString() {
            return Q$$ExternalSyntheticOutline0.m("RecordScanEvidenceShadow(scannableId=", this.scannableId, ", trId=", this.trId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: SelectPackagesInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesCommand$ShowGuardrailsModal;", "Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesCommand;", "contract", "Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesContract;", "<init>", "(Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesContract;)V", "getContract$RabbitAndroidOnRoad_release", "()Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesContract;", "component1", "component1$RabbitAndroidOnRoad_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ShowGuardrailsModal extends SelectPackagesCommand {
        private final SelectPackagesContract contract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowGuardrailsModal(SelectPackagesContract contract) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
        }

        public static /* synthetic */ ShowGuardrailsModal copy$default(ShowGuardrailsModal showGuardrailsModal, SelectPackagesContract selectPackagesContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                selectPackagesContract = showGuardrailsModal.contract;
            }
            return showGuardrailsModal.copy(selectPackagesContract);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidOnRoad_release, reason: from getter */
        public final SelectPackagesContract getContract() {
            return this.contract;
        }

        public final ShowGuardrailsModal copy(SelectPackagesContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new ShowGuardrailsModal(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowGuardrailsModal) && Intrinsics.areEqual(this.contract, ((ShowGuardrailsModal) other).contract);
        }

        public final SelectPackagesContract getContract$RabbitAndroidOnRoad_release() {
            return this.contract;
        }

        public int hashCode() {
            return this.contract.hashCode();
        }

        public String toString() {
            return "ShowGuardrailsModal(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: SelectPackagesInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000bJ\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesCommand$ShowScanEvidenceHardblock;", "Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesCommand;", "scannableId", "", "trId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getScannableId$RabbitAndroidOnRoad_release", "()Ljava/lang/String;", "getTrId$RabbitAndroidOnRoad_release", "component1", "component1$RabbitAndroidOnRoad_release", "component2", "component2$RabbitAndroidOnRoad_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ShowScanEvidenceHardblock extends SelectPackagesCommand {
        private final String scannableId;
        private final String trId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowScanEvidenceHardblock(String scannableId, String trId) {
            super(null);
            Intrinsics.checkNotNullParameter(scannableId, "scannableId");
            Intrinsics.checkNotNullParameter(trId, "trId");
            this.scannableId = scannableId;
            this.trId = trId;
        }

        public static /* synthetic */ ShowScanEvidenceHardblock copy$default(ShowScanEvidenceHardblock showScanEvidenceHardblock, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = showScanEvidenceHardblock.scannableId;
            }
            if ((i2 & 2) != 0) {
                str2 = showScanEvidenceHardblock.trId;
            }
            return showScanEvidenceHardblock.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidOnRoad_release, reason: from getter */
        public final String getScannableId() {
            return this.scannableId;
        }

        /* JADX INFO: renamed from: component2$RabbitAndroidOnRoad_release, reason: from getter */
        public final String getTrId() {
            return this.trId;
        }

        public final ShowScanEvidenceHardblock copy(String scannableId, String trId) {
            Intrinsics.checkNotNullParameter(scannableId, "scannableId");
            Intrinsics.checkNotNullParameter(trId, "trId");
            return new ShowScanEvidenceHardblock(scannableId, trId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowScanEvidenceHardblock)) {
                return false;
            }
            ShowScanEvidenceHardblock showScanEvidenceHardblock = (ShowScanEvidenceHardblock) other;
            return Intrinsics.areEqual(this.scannableId, showScanEvidenceHardblock.scannableId) && Intrinsics.areEqual(this.trId, showScanEvidenceHardblock.trId);
        }

        public final String getScannableId$RabbitAndroidOnRoad_release() {
            return this.scannableId;
        }

        public final String getTrId$RabbitAndroidOnRoad_release() {
            return this.trId;
        }

        public int hashCode() {
            return this.trId.hashCode() + (this.scannableId.hashCode() * 31);
        }

        public String toString() {
            return Q$$ExternalSyntheticOutline0.m("ShowScanEvidenceHardblock(scannableId=", this.scannableId, ", trId=", this.trId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private SelectPackagesCommand() {
    }

    public /* synthetic */ SelectPackagesCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
