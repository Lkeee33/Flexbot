package com.amazon.rabbit.unifiedpickups.presentation.customerreturn.singlepackagescan.row;

import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNodeValue;
import com.facebook.react.runtime.ReactInstance$$ExternalSyntheticLambda1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanStepRow.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J;\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0014\u0010\u001f\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006\""}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/singlepackagescan/row/ScanStepRow;", "Lcom/amazon/treeadapter/TreeNodeValue;", "stepNumber", "", "label", "", "status", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/singlepackagescan/row/ScanStepStatus;", "showDivider", "", "showNoBarcodeAction", "<init>", "(ILjava/lang/String;Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/singlepackagescan/row/ScanStepStatus;ZZ)V", "getStepNumber", "()I", "getLabel", "()Ljava/lang/String;", "getStatus", "()Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/singlepackagescan/row/ScanStepStatus;", "getShowDivider", "()Z", "getShowNoBarcodeAction", "isSameItemAs", "other", "", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "hashCode", "toString", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ScanStepRow implements TreeNodeValue {
    private final String label;
    private final boolean showDivider;
    private final boolean showNoBarcodeAction;
    private final ScanStepStatus status;
    private final int stepNumber;

    public ScanStepRow(int i2, String label, ScanStepStatus status, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(status, "status");
        this.stepNumber = i2;
        this.label = label;
        this.status = status;
        this.showDivider = z2;
        this.showNoBarcodeAction = z3;
    }

    public /* synthetic */ ScanStepRow(int i2, String str, ScanStepStatus scanStepStatus, boolean z2, boolean z3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, str, scanStepStatus, (i3 & 8) != 0 ? false : z2, (i3 & 16) != 0 ? false : z3);
    }

    public static /* synthetic */ ScanStepRow copy$default(ScanStepRow scanStepRow, int i2, String str, ScanStepStatus scanStepStatus, boolean z2, boolean z3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = scanStepRow.stepNumber;
        }
        if ((i3 & 2) != 0) {
            str = scanStepRow.label;
        }
        if ((i3 & 4) != 0) {
            scanStepStatus = scanStepRow.status;
        }
        if ((i3 & 8) != 0) {
            z2 = scanStepRow.showDivider;
        }
        if ((i3 & 16) != 0) {
            z3 = scanStepRow.showNoBarcodeAction;
        }
        boolean z4 = z3;
        ScanStepStatus scanStepStatus2 = scanStepStatus;
        return scanStepRow.copy(i2, str, scanStepStatus2, z2, z4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStepNumber() {
        return this.stepNumber;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ScanStepStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getShowDivider() {
        return this.showDivider;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getShowNoBarcodeAction() {
        return this.showNoBarcodeAction;
    }

    public final ScanStepRow copy(int stepNumber, String label, ScanStepStatus status, boolean showDivider, boolean showNoBarcodeAction) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(status, "status");
        return new ScanStepRow(stepNumber, label, status, showDivider, showNoBarcodeAction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScanStepRow)) {
            return false;
        }
        ScanStepRow scanStepRow = (ScanStepRow) other;
        return this.stepNumber == scanStepRow.stepNumber && Intrinsics.areEqual(this.label, scanStepRow.label) && this.status == scanStepRow.status && this.showDivider == scanStepRow.showDivider && this.showNoBarcodeAction == scanStepRow.showNoBarcodeAction;
    }

    public final String getLabel() {
        return this.label;
    }

    public final boolean getShowDivider() {
        return this.showDivider;
    }

    public final boolean getShowNoBarcodeAction() {
        return this.showNoBarcodeAction;
    }

    public final ScanStepStatus getStatus() {
        return this.status;
    }

    public final int getStepNumber() {
        return this.stepNumber;
    }

    public int hashCode() {
        return Boolean.hashCode(this.showNoBarcodeAction) + J$$ExternalSyntheticOutline0.m((this.status.hashCode() + c$$ExternalSyntheticOutline0.m(Integer.hashCode(this.stepNumber) * 31, 31, this.label)) * 31, 31, this.showDivider);
    }

    @Override // com.amazon.treeadapter.TreeNodeValue
    public boolean isSameItemAs(Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return (other instanceof ScanStepRow) && this.stepNumber == ((ScanStepRow) other).stepNumber;
    }

    public String toString() {
        int i2 = this.stepNumber;
        String str = this.label;
        ScanStepStatus scanStepStatus = this.status;
        boolean z2 = this.showDivider;
        boolean z3 = this.showNoBarcodeAction;
        StringBuilder sbM = ReactInstance$$ExternalSyntheticLambda1.m(i2, "ScanStepRow(stepNumber=", ", label=", str, ", status=");
        sbM.append(scanStepStatus);
        sbM.append(", showDivider=");
        sbM.append(z2);
        sbM.append(", showNoBarcodeAction=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sbM, z3, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
