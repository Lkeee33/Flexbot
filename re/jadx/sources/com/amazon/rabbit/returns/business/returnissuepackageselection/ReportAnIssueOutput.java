package com.amazon.rabbit.returns.business.returnissuepackageselection;

import com.amazon.accesscommontypes.DeviceSetting$Builder$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.returns.business.instationscan.ScanNextDestination;
import com.amazon.rabbit.returns.business.returnsprovider.ReturnablesListItem;
import com.amazon.rabbit.returns.business.util.EnteredFromStateSources;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReportAnIssueOutput.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÀ\u0003¢\u0006\u0002\b\u0016J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÀ\u0003¢\u0006\u0002\b\u0018J\u000e\u0010\u0019\u001a\u00020\bHÀ\u0003¢\u0006\u0002\b\u001aJ\t\u0010\u001b\u001a\u00020\nHÆ\u0003J9\u0010\u001c\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0006HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006#"}, d2 = {"Lcom/amazon/rabbit/returns/business/returnissuepackageselection/ReportAnIssueOutput;", "", "returnableItems", "", "Lcom/amazon/rabbit/returns/business/returnsprovider/ReturnablesListItem;", "manuallyEnteredId", "", "enteredFromState", "Lcom/amazon/rabbit/returns/business/util/EnteredFromStateSources;", "nextDestination", "Lcom/amazon/rabbit/returns/business/instationscan/ScanNextDestination;", "<init>", "(Ljava/util/List;Ljava/lang/String;Lcom/amazon/rabbit/returns/business/util/EnteredFromStateSources;Lcom/amazon/rabbit/returns/business/instationscan/ScanNextDestination;)V", "getReturnableItems$RabbitReturns_Kotlin_release", "()Ljava/util/List;", "getManuallyEnteredId$RabbitReturns_Kotlin_release", "()Ljava/lang/String;", "getEnteredFromState$RabbitReturns_Kotlin_release", "()Lcom/amazon/rabbit/returns/business/util/EnteredFromStateSources;", "getNextDestination", "()Lcom/amazon/rabbit/returns/business/instationscan/ScanNextDestination;", "component1", "component1$RabbitReturns_Kotlin_release", "component2", "component2$RabbitReturns_Kotlin_release", "component3", "component3$RabbitReturns_Kotlin_release", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReportAnIssueOutput {
    private final EnteredFromStateSources enteredFromState;
    private final String manuallyEnteredId;
    private final ScanNextDestination nextDestination;
    private final List<ReturnablesListItem> returnableItems;

    public ReportAnIssueOutput(List<ReturnablesListItem> returnableItems, String str, EnteredFromStateSources enteredFromState, ScanNextDestination nextDestination) {
        Intrinsics.checkNotNullParameter(returnableItems, "returnableItems");
        Intrinsics.checkNotNullParameter(enteredFromState, "enteredFromState");
        Intrinsics.checkNotNullParameter(nextDestination, "nextDestination");
        this.returnableItems = returnableItems;
        this.manuallyEnteredId = str;
        this.enteredFromState = enteredFromState;
        this.nextDestination = nextDestination;
    }

    public /* synthetic */ ReportAnIssueOutput(List list, String str, EnteredFromStateSources enteredFromStateSources, ScanNextDestination scanNextDestination, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i2 & 2) != 0 ? null : str, enteredFromStateSources, (i2 & 8) != 0 ? ScanNextDestination.IN_STATION_SCAN : scanNextDestination);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReportAnIssueOutput copy$default(ReportAnIssueOutput reportAnIssueOutput, List list, String str, EnteredFromStateSources enteredFromStateSources, ScanNextDestination scanNextDestination, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = reportAnIssueOutput.returnableItems;
        }
        if ((i2 & 2) != 0) {
            str = reportAnIssueOutput.manuallyEnteredId;
        }
        if ((i2 & 4) != 0) {
            enteredFromStateSources = reportAnIssueOutput.enteredFromState;
        }
        if ((i2 & 8) != 0) {
            scanNextDestination = reportAnIssueOutput.nextDestination;
        }
        return reportAnIssueOutput.copy(list, str, enteredFromStateSources, scanNextDestination);
    }

    public final List<ReturnablesListItem> component1$RabbitReturns_Kotlin_release() {
        return this.returnableItems;
    }

    /* JADX INFO: renamed from: component2$RabbitReturns_Kotlin_release, reason: from getter */
    public final String getManuallyEnteredId() {
        return this.manuallyEnteredId;
    }

    /* JADX INFO: renamed from: component3$RabbitReturns_Kotlin_release, reason: from getter */
    public final EnteredFromStateSources getEnteredFromState() {
        return this.enteredFromState;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ScanNextDestination getNextDestination() {
        return this.nextDestination;
    }

    public final ReportAnIssueOutput copy(List<ReturnablesListItem> returnableItems, String manuallyEnteredId, EnteredFromStateSources enteredFromState, ScanNextDestination nextDestination) {
        Intrinsics.checkNotNullParameter(returnableItems, "returnableItems");
        Intrinsics.checkNotNullParameter(enteredFromState, "enteredFromState");
        Intrinsics.checkNotNullParameter(nextDestination, "nextDestination");
        return new ReportAnIssueOutput(returnableItems, manuallyEnteredId, enteredFromState, nextDestination);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReportAnIssueOutput)) {
            return false;
        }
        ReportAnIssueOutput reportAnIssueOutput = (ReportAnIssueOutput) other;
        return Intrinsics.areEqual(this.returnableItems, reportAnIssueOutput.returnableItems) && Intrinsics.areEqual(this.manuallyEnteredId, reportAnIssueOutput.manuallyEnteredId) && this.enteredFromState == reportAnIssueOutput.enteredFromState && this.nextDestination == reportAnIssueOutput.nextDestination;
    }

    public final EnteredFromStateSources getEnteredFromState$RabbitReturns_Kotlin_release() {
        return this.enteredFromState;
    }

    public final String getManuallyEnteredId$RabbitReturns_Kotlin_release() {
        return this.manuallyEnteredId;
    }

    public final ScanNextDestination getNextDestination() {
        return this.nextDestination;
    }

    public final List<ReturnablesListItem> getReturnableItems$RabbitReturns_Kotlin_release() {
        return this.returnableItems;
    }

    public int hashCode() {
        int iHashCode = this.returnableItems.hashCode() * 31;
        String str = this.manuallyEnteredId;
        return this.nextDestination.hashCode() + ((this.enteredFromState.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31);
    }

    public String toString() {
        List<ReturnablesListItem> list = this.returnableItems;
        String str = this.manuallyEnteredId;
        EnteredFromStateSources enteredFromStateSources = this.enteredFromState;
        ScanNextDestination scanNextDestination = this.nextDestination;
        StringBuilder sbM = DeviceSetting$Builder$$ExternalSyntheticOutline0.m("ReportAnIssueOutput(returnableItems=", ", manuallyEnteredId=", str, ", enteredFromState=", list);
        sbM.append(enteredFromStateSources);
        sbM.append(", nextDestination=");
        sbM.append(scanNextDestination);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
