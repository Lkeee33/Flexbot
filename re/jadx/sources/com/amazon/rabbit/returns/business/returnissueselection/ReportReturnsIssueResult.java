package com.amazon.rabbit.returns.business.returnissueselection;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ReturnIssueSelectionContract.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0015\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/returns/business/returnissueselection/ReportReturnsIssueResult;", "", EzetapConstants.CODE, "Lcom/amazon/rabbit/returns/business/returnissueselection/ReportReturnsIssue;", "<init>", "(Lcom/amazon/rabbit/returns/business/returnissueselection/ReportReturnsIssue;)V", "getCode$RabbitReturns_Kotlin_release", "()Lcom/amazon/rabbit/returns/business/returnissueselection/ReportReturnsIssue;", "component1", "component1$RabbitReturns_Kotlin_release", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReportReturnsIssueResult {
    private final ReportReturnsIssue code;

    /* JADX WARN: Multi-variable type inference failed */
    public ReportReturnsIssueResult() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public ReportReturnsIssueResult(ReportReturnsIssue reportReturnsIssue) {
        this.code = reportReturnsIssue;
    }

    public /* synthetic */ ReportReturnsIssueResult(ReportReturnsIssue reportReturnsIssue, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : reportReturnsIssue);
    }

    public static /* synthetic */ ReportReturnsIssueResult copy$default(ReportReturnsIssueResult reportReturnsIssueResult, ReportReturnsIssue reportReturnsIssue, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            reportReturnsIssue = reportReturnsIssueResult.code;
        }
        return reportReturnsIssueResult.copy(reportReturnsIssue);
    }

    /* JADX INFO: renamed from: component1$RabbitReturns_Kotlin_release, reason: from getter */
    public final ReportReturnsIssue getCode() {
        return this.code;
    }

    public final ReportReturnsIssueResult copy(ReportReturnsIssue code) {
        return new ReportReturnsIssueResult(code);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ReportReturnsIssueResult) && this.code == ((ReportReturnsIssueResult) other).code;
    }

    public final ReportReturnsIssue getCode$RabbitReturns_Kotlin_release() {
        return this.code;
    }

    public int hashCode() {
        ReportReturnsIssue reportReturnsIssue = this.code;
        if (reportReturnsIssue == null) {
            return 0;
        }
        return reportReturnsIssue.hashCode();
    }

    public String toString() {
        return "ReportReturnsIssueResult(code=" + this.code + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
