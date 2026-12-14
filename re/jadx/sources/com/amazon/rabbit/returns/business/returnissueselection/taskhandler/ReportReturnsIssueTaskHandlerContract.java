package com.amazon.rabbit.returns.business.returnissueselection.taskhandler;

import a.D$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.returns.business.returnissueselection.ReportReturnsIssue;
import com.amazon.rabbit.returns.business.statemachine.ReturnsStateMachineInputProviderImpl;
import com.amazon.rabbit.returns.business.util.EnteredFromStateSources;
import com.amazon.rabbit.returns.framework.gating.ReturnsVersion;
import com.amazon.rabbit.returns.framework.util.ExecutionTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReturnIssueSelectionTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000e\u0010\u001d\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u001eJ\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÀ\u0003¢\u0006\u0002\b J\u0010\u0010!\u001a\u0004\u0018\u00010\u0005HÀ\u0003¢\u0006\u0002\b\"J\u000e\u0010#\u001a\u00020\bHÀ\u0003¢\u0006\u0002\b$J\u0010\u0010%\u001a\u0004\u0018\u00010\u0005HÀ\u0003¢\u0006\u0002\b&J\u0016\u0010'\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÀ\u0003¢\u0006\u0002\b(J\u000e\u0010)\u001a\u00020\u000eHÀ\u0003¢\u0006\u0002\b*J]\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0014\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010/\u001a\u000200HÖ\u0081\u0004J\n\u00101\u001a\u00020\u0005HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u001c\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\r\u001a\u00020\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u00062"}, d2 = {"Lcom/amazon/rabbit/returns/business/returnissueselection/taskhandler/ReportReturnsIssueTaskHandlerContract;", "", "executionTime", "Lcom/amazon/rabbit/returns/framework/util/ExecutionTime;", "title", "", "message", "enteredFromState", "Lcom/amazon/rabbit/returns/business/util/EnteredFromStateSources;", "primaryButtonTitle", "reasons", "", "Lcom/amazon/rabbit/returns/business/returnissueselection/ReportReturnsIssue;", ReturnsStateMachineInputProviderImpl.KEY_RETURNS_VERSION, "Lcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;", "<init>", "(Lcom/amazon/rabbit/returns/framework/util/ExecutionTime;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/returns/business/util/EnteredFromStateSources;Ljava/lang/String;Ljava/util/List;Lcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;)V", "getExecutionTime$RabbitReturns_Kotlin_release", "()Lcom/amazon/rabbit/returns/framework/util/ExecutionTime;", "getTitle$RabbitReturns_Kotlin_release", "()Ljava/lang/String;", "getMessage$RabbitReturns_Kotlin_release", "getEnteredFromState$RabbitReturns_Kotlin_release", "()Lcom/amazon/rabbit/returns/business/util/EnteredFromStateSources;", "getPrimaryButtonTitle$RabbitReturns_Kotlin_release", "getReasons$RabbitReturns_Kotlin_release", "()Ljava/util/List;", "getReturnsVersion$RabbitReturns_Kotlin_release", "()Lcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;", "component1", "component1$RabbitReturns_Kotlin_release", "component2", "component2$RabbitReturns_Kotlin_release", "component3", "component3$RabbitReturns_Kotlin_release", "component4", "component4$RabbitReturns_Kotlin_release", "component5", "component5$RabbitReturns_Kotlin_release", "component6", "component6$RabbitReturns_Kotlin_release", "component7", "component7$RabbitReturns_Kotlin_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReportReturnsIssueTaskHandlerContract {
    private final EnteredFromStateSources enteredFromState;
    private final ExecutionTime executionTime;
    private final String message;
    private final String primaryButtonTitle;
    private final List<ReportReturnsIssue> reasons;
    private final ReturnsVersion returnsVersion;
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    public ReportReturnsIssueTaskHandlerContract(ExecutionTime executionTime, String str, String str2, EnteredFromStateSources enteredFromState, String str3, List<? extends ReportReturnsIssue> list, ReturnsVersion returnsVersion) {
        Intrinsics.checkNotNullParameter(executionTime, "executionTime");
        Intrinsics.checkNotNullParameter(enteredFromState, "enteredFromState");
        Intrinsics.checkNotNullParameter(returnsVersion, "returnsVersion");
        this.executionTime = executionTime;
        this.title = str;
        this.message = str2;
        this.enteredFromState = enteredFromState;
        this.primaryButtonTitle = str3;
        this.reasons = list;
        this.returnsVersion = returnsVersion;
    }

    public /* synthetic */ ReportReturnsIssueTaskHandlerContract(ExecutionTime executionTime, String str, String str2, EnteredFromStateSources enteredFromStateSources, String str3, List list, ReturnsVersion returnsVersion, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? ExecutionTime.END_OF_WORK : executionTime, str, str2, enteredFromStateSources, str3, list, returnsVersion);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReportReturnsIssueTaskHandlerContract copy$default(ReportReturnsIssueTaskHandlerContract reportReturnsIssueTaskHandlerContract, ExecutionTime executionTime, String str, String str2, EnteredFromStateSources enteredFromStateSources, String str3, List list, ReturnsVersion returnsVersion, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            executionTime = reportReturnsIssueTaskHandlerContract.executionTime;
        }
        if ((i2 & 2) != 0) {
            str = reportReturnsIssueTaskHandlerContract.title;
        }
        if ((i2 & 4) != 0) {
            str2 = reportReturnsIssueTaskHandlerContract.message;
        }
        if ((i2 & 8) != 0) {
            enteredFromStateSources = reportReturnsIssueTaskHandlerContract.enteredFromState;
        }
        if ((i2 & 16) != 0) {
            str3 = reportReturnsIssueTaskHandlerContract.primaryButtonTitle;
        }
        if ((i2 & 32) != 0) {
            list = reportReturnsIssueTaskHandlerContract.reasons;
        }
        if ((i2 & 64) != 0) {
            returnsVersion = reportReturnsIssueTaskHandlerContract.returnsVersion;
        }
        List list2 = list;
        ReturnsVersion returnsVersion2 = returnsVersion;
        String str4 = str3;
        String str5 = str2;
        return reportReturnsIssueTaskHandlerContract.copy(executionTime, str, str5, enteredFromStateSources, str4, list2, returnsVersion2);
    }

    /* JADX INFO: renamed from: component1$RabbitReturns_Kotlin_release, reason: from getter */
    public final ExecutionTime getExecutionTime() {
        return this.executionTime;
    }

    /* JADX INFO: renamed from: component2$RabbitReturns_Kotlin_release, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3$RabbitReturns_Kotlin_release, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component4$RabbitReturns_Kotlin_release, reason: from getter */
    public final EnteredFromStateSources getEnteredFromState() {
        return this.enteredFromState;
    }

    /* JADX INFO: renamed from: component5$RabbitReturns_Kotlin_release, reason: from getter */
    public final String getPrimaryButtonTitle() {
        return this.primaryButtonTitle;
    }

    public final List<ReportReturnsIssue> component6$RabbitReturns_Kotlin_release() {
        return this.reasons;
    }

    /* JADX INFO: renamed from: component7$RabbitReturns_Kotlin_release, reason: from getter */
    public final ReturnsVersion getReturnsVersion() {
        return this.returnsVersion;
    }

    public final ReportReturnsIssueTaskHandlerContract copy(ExecutionTime executionTime, String title, String message, EnteredFromStateSources enteredFromState, String primaryButtonTitle, List<? extends ReportReturnsIssue> reasons, ReturnsVersion returnsVersion) {
        Intrinsics.checkNotNullParameter(executionTime, "executionTime");
        Intrinsics.checkNotNullParameter(enteredFromState, "enteredFromState");
        Intrinsics.checkNotNullParameter(returnsVersion, "returnsVersion");
        return new ReportReturnsIssueTaskHandlerContract(executionTime, title, message, enteredFromState, primaryButtonTitle, reasons, returnsVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReportReturnsIssueTaskHandlerContract)) {
            return false;
        }
        ReportReturnsIssueTaskHandlerContract reportReturnsIssueTaskHandlerContract = (ReportReturnsIssueTaskHandlerContract) other;
        return this.executionTime == reportReturnsIssueTaskHandlerContract.executionTime && Intrinsics.areEqual(this.title, reportReturnsIssueTaskHandlerContract.title) && Intrinsics.areEqual(this.message, reportReturnsIssueTaskHandlerContract.message) && this.enteredFromState == reportReturnsIssueTaskHandlerContract.enteredFromState && Intrinsics.areEqual(this.primaryButtonTitle, reportReturnsIssueTaskHandlerContract.primaryButtonTitle) && Intrinsics.areEqual(this.reasons, reportReturnsIssueTaskHandlerContract.reasons) && this.returnsVersion == reportReturnsIssueTaskHandlerContract.returnsVersion;
    }

    public final EnteredFromStateSources getEnteredFromState$RabbitReturns_Kotlin_release() {
        return this.enteredFromState;
    }

    public final ExecutionTime getExecutionTime$RabbitReturns_Kotlin_release() {
        return this.executionTime;
    }

    public final String getMessage$RabbitReturns_Kotlin_release() {
        return this.message;
    }

    public final String getPrimaryButtonTitle$RabbitReturns_Kotlin_release() {
        return this.primaryButtonTitle;
    }

    public final List<ReportReturnsIssue> getReasons$RabbitReturns_Kotlin_release() {
        return this.reasons;
    }

    public final ReturnsVersion getReturnsVersion$RabbitReturns_Kotlin_release() {
        return this.returnsVersion;
    }

    public final String getTitle$RabbitReturns_Kotlin_release() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.executionTime.hashCode() * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.message;
        int iHashCode3 = (this.enteredFromState.hashCode() + ((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        String str3 = this.primaryButtonTitle;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<ReportReturnsIssue> list = this.reasons;
        return this.returnsVersion.hashCode() + ((iHashCode4 + (list != null ? list.hashCode() : 0)) * 31);
    }

    public String toString() {
        ExecutionTime executionTime = this.executionTime;
        String str = this.title;
        String str2 = this.message;
        EnteredFromStateSources enteredFromStateSources = this.enteredFromState;
        String str3 = this.primaryButtonTitle;
        List<ReportReturnsIssue> list = this.reasons;
        ReturnsVersion returnsVersion = this.returnsVersion;
        StringBuilder sb = new StringBuilder("ReportReturnsIssueTaskHandlerContract(executionTime=");
        sb.append(executionTime);
        sb.append(", title=");
        sb.append(str);
        sb.append(", message=");
        sb.append(str2);
        sb.append(", enteredFromState=");
        sb.append(enteredFromStateSources);
        sb.append(", primaryButtonTitle=");
        D$$ExternalSyntheticOutline1.m(str3, ", reasons=", ", returnsVersion=", sb, list);
        sb.append(returnsVersion);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
