package com.amazon.rabbit.returns.business.actionablesummary;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActionableSummaryInteractor.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/returns/business/actionablesummary/ActionableSummaryCommand;", "", "<init>", "()V", "CompleteSummaryWorkflow", "DisplayNetworkConnectivityError", "Lcom/amazon/rabbit/returns/business/actionablesummary/ActionableSummaryCommand$CompleteSummaryWorkflow;", "Lcom/amazon/rabbit/returns/business/actionablesummary/ActionableSummaryCommand$DisplayNetworkConnectivityError;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ActionableSummaryCommand {

    /* JADX INFO: compiled from: ActionableSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/returns/business/actionablesummary/ActionableSummaryCommand$CompleteSummaryWorkflow;", "Lcom/amazon/rabbit/returns/business/actionablesummary/ActionableSummaryCommand;", "output", "Lcom/amazon/rabbit/returns/business/actionablesummary/ActionableSummaryOutput;", "<init>", "(Lcom/amazon/rabbit/returns/business/actionablesummary/ActionableSummaryOutput;)V", "getOutput", "()Lcom/amazon/rabbit/returns/business/actionablesummary/ActionableSummaryOutput;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CompleteSummaryWorkflow extends ActionableSummaryCommand {
        private final ActionableSummaryOutput output;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CompleteSummaryWorkflow(ActionableSummaryOutput output) {
            super(null);
            Intrinsics.checkNotNullParameter(output, "output");
            this.output = output;
        }

        public static /* synthetic */ CompleteSummaryWorkflow copy$default(CompleteSummaryWorkflow completeSummaryWorkflow, ActionableSummaryOutput actionableSummaryOutput, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                actionableSummaryOutput = completeSummaryWorkflow.output;
            }
            return completeSummaryWorkflow.copy(actionableSummaryOutput);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ActionableSummaryOutput getOutput() {
            return this.output;
        }

        public final CompleteSummaryWorkflow copy(ActionableSummaryOutput output) {
            Intrinsics.checkNotNullParameter(output, "output");
            return new CompleteSummaryWorkflow(output);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CompleteSummaryWorkflow) && Intrinsics.areEqual(this.output, ((CompleteSummaryWorkflow) other).output);
        }

        public final ActionableSummaryOutput getOutput() {
            return this.output;
        }

        public int hashCode() {
            return this.output.hashCode();
        }

        public String toString() {
            return "CompleteSummaryWorkflow(output=" + this.output + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ActionableSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/returns/business/actionablesummary/ActionableSummaryCommand$DisplayNetworkConnectivityError;", "Lcom/amazon/rabbit/returns/business/actionablesummary/ActionableSummaryCommand;", "<init>", "()V", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DisplayNetworkConnectivityError extends ActionableSummaryCommand {
        public static final DisplayNetworkConnectivityError INSTANCE = new DisplayNetworkConnectivityError();

        private DisplayNetworkConnectivityError() {
            super(null);
        }
    }

    private ActionableSummaryCommand() {
    }

    public /* synthetic */ ActionableSummaryCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
