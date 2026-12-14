package com.amazon.rabbit.returns.business.actionablesummary;

import a.B$$ExternalSyntheticOutline0;
import a.V$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.returns.business.returnsprovider.ReturnablesListItem;
import com.amazon.rabbit.returns.business.util.EnteredFromStateSources;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActionableSummaryOutput.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/returns/business/actionablesummary/ActionableSummaryOutput;", "", "nextDestination", "", "returnableItems", "", "Lcom/amazon/rabbit/returns/business/returnsprovider/ReturnablesListItem;", "enteredFromState", "Lcom/amazon/rabbit/returns/business/util/EnteredFromStateSources;", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/amazon/rabbit/returns/business/util/EnteredFromStateSources;)V", "getNextDestination", "()Ljava/lang/String;", "getReturnableItems", "()Ljava/util/List;", "getEnteredFromState", "()Lcom/amazon/rabbit/returns/business/util/EnteredFromStateSources;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ActionableSummaryOutput {
    private final EnteredFromStateSources enteredFromState;
    private final String nextDestination;
    private final List<ReturnablesListItem> returnableItems;

    public ActionableSummaryOutput(String nextDestination, List<ReturnablesListItem> returnableItems, EnteredFromStateSources enteredFromState) {
        Intrinsics.checkNotNullParameter(nextDestination, "nextDestination");
        Intrinsics.checkNotNullParameter(returnableItems, "returnableItems");
        Intrinsics.checkNotNullParameter(enteredFromState, "enteredFromState");
        this.nextDestination = nextDestination;
        this.returnableItems = returnableItems;
        this.enteredFromState = enteredFromState;
    }

    public /* synthetic */ ActionableSummaryOutput(String str, List list, EnteredFromStateSources enteredFromStateSources, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, (i2 & 4) != 0 ? EnteredFromStateSources.ACTIONABLE_SUMMARY : enteredFromStateSources);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ActionableSummaryOutput copy$default(ActionableSummaryOutput actionableSummaryOutput, String str, List list, EnteredFromStateSources enteredFromStateSources, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = actionableSummaryOutput.nextDestination;
        }
        if ((i2 & 2) != 0) {
            list = actionableSummaryOutput.returnableItems;
        }
        if ((i2 & 4) != 0) {
            enteredFromStateSources = actionableSummaryOutput.enteredFromState;
        }
        return actionableSummaryOutput.copy(str, list, enteredFromStateSources);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNextDestination() {
        return this.nextDestination;
    }

    public final List<ReturnablesListItem> component2() {
        return this.returnableItems;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final EnteredFromStateSources getEnteredFromState() {
        return this.enteredFromState;
    }

    public final ActionableSummaryOutput copy(String nextDestination, List<ReturnablesListItem> returnableItems, EnteredFromStateSources enteredFromState) {
        Intrinsics.checkNotNullParameter(nextDestination, "nextDestination");
        Intrinsics.checkNotNullParameter(returnableItems, "returnableItems");
        Intrinsics.checkNotNullParameter(enteredFromState, "enteredFromState");
        return new ActionableSummaryOutput(nextDestination, returnableItems, enteredFromState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActionableSummaryOutput)) {
            return false;
        }
        ActionableSummaryOutput actionableSummaryOutput = (ActionableSummaryOutput) other;
        return Intrinsics.areEqual(this.nextDestination, actionableSummaryOutput.nextDestination) && Intrinsics.areEqual(this.returnableItems, actionableSummaryOutput.returnableItems) && this.enteredFromState == actionableSummaryOutput.enteredFromState;
    }

    public final EnteredFromStateSources getEnteredFromState() {
        return this.enteredFromState;
    }

    public final String getNextDestination() {
        return this.nextDestination;
    }

    public final List<ReturnablesListItem> getReturnableItems() {
        return this.returnableItems;
    }

    public int hashCode() {
        return this.enteredFromState.hashCode() + B$$ExternalSyntheticOutline0.m(this.nextDestination.hashCode() * 31, 31, this.returnableItems);
    }

    public String toString() {
        String str = this.nextDestination;
        List<ReturnablesListItem> list = this.returnableItems;
        EnteredFromStateSources enteredFromStateSources = this.enteredFromState;
        StringBuilder sbM = V$$ExternalSyntheticOutline0.m("ActionableSummaryOutput(nextDestination=", str, ", returnableItems=", ", enteredFromState=", list);
        sbM.append(enteredFromStateSources);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
