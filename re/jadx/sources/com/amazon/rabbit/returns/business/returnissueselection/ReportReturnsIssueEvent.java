package com.amazon.rabbit.returns.business.returnissueselection;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReturnIssueSelectionInteractor.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/returns/business/returnissueselection/ReportReturnsIssueEvent;", "", "<init>", "()V", "ReasonSelected", "PrimaryButtonClicked", "Lcom/amazon/rabbit/returns/business/returnissueselection/ReportReturnsIssueEvent$PrimaryButtonClicked;", "Lcom/amazon/rabbit/returns/business/returnissueselection/ReportReturnsIssueEvent$ReasonSelected;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ReportReturnsIssueEvent {

    /* JADX INFO: compiled from: ReturnIssueSelectionInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/returns/business/returnissueselection/ReportReturnsIssueEvent$PrimaryButtonClicked;", "Lcom/amazon/rabbit/returns/business/returnissueselection/ReportReturnsIssueEvent;", "<init>", "()V", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PrimaryButtonClicked extends ReportReturnsIssueEvent {
        public static final PrimaryButtonClicked INSTANCE = new PrimaryButtonClicked();

        private PrimaryButtonClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ReturnIssueSelectionInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/returns/business/returnissueselection/ReportReturnsIssueEvent$ReasonSelected;", "Lcom/amazon/rabbit/returns/business/returnissueselection/ReportReturnsIssueEvent;", EzetapConstants.CODE, "Lcom/amazon/rabbit/returns/business/returnissueselection/ReportReturnsIssue;", "<init>", "(Lcom/amazon/rabbit/returns/business/returnissueselection/ReportReturnsIssue;)V", "getCode$RabbitReturns_Kotlin_release", "()Lcom/amazon/rabbit/returns/business/returnissueselection/ReportReturnsIssue;", "component1", "component1$RabbitReturns_Kotlin_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ReasonSelected extends ReportReturnsIssueEvent {
        private final ReportReturnsIssue code;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReasonSelected(ReportReturnsIssue code) {
            super(null);
            Intrinsics.checkNotNullParameter(code, "code");
            this.code = code;
        }

        public static /* synthetic */ ReasonSelected copy$default(ReasonSelected reasonSelected, ReportReturnsIssue reportReturnsIssue, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                reportReturnsIssue = reasonSelected.code;
            }
            return reasonSelected.copy(reportReturnsIssue);
        }

        /* JADX INFO: renamed from: component1$RabbitReturns_Kotlin_release, reason: from getter */
        public final ReportReturnsIssue getCode() {
            return this.code;
        }

        public final ReasonSelected copy(ReportReturnsIssue code) {
            Intrinsics.checkNotNullParameter(code, "code");
            return new ReasonSelected(code);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ReasonSelected) && this.code == ((ReasonSelected) other).code;
        }

        public final ReportReturnsIssue getCode$RabbitReturns_Kotlin_release() {
            return this.code;
        }

        public int hashCode() {
            return this.code.hashCode();
        }

        public String toString() {
            return "ReasonSelected(code=" + this.code + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private ReportReturnsIssueEvent() {
    }

    public /* synthetic */ ReportReturnsIssueEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
