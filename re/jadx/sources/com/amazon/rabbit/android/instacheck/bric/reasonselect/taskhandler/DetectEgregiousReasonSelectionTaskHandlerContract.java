package com.amazon.rabbit.android.instacheck.bric.reasonselect.taskhandler;

import a.B$$ExternalSyntheticOutline0;
import a.G$$ExternalSyntheticOutline0;
import a.V$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.instacheck.bric.reasonselect.PhotoFeedbackOverrideOption;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DetectEgregiousReasonSelectionTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/bric/reasonselect/taskhandler/DetectEgregiousReasonSelectionTaskHandlerContract;", "", "questionText", "", "reportIssueOptions", "", "Lcom/amazon/rabbit/android/instacheck/bric/reasonselect/PhotoFeedbackOverrideOption;", "continueButtonText", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getQuestionText", "()Ljava/lang/String;", "getReportIssueOptions", "()Ljava/util/List;", "getContinueButtonText", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DetectEgregiousReasonSelectionTaskHandlerContract {
    private final String continueButtonText;
    private final String questionText;
    private final List<PhotoFeedbackOverrideOption> reportIssueOptions;

    public DetectEgregiousReasonSelectionTaskHandlerContract(String questionText, List<PhotoFeedbackOverrideOption> reportIssueOptions, String continueButtonText) {
        Intrinsics.checkNotNullParameter(questionText, "questionText");
        Intrinsics.checkNotNullParameter(reportIssueOptions, "reportIssueOptions");
        Intrinsics.checkNotNullParameter(continueButtonText, "continueButtonText");
        this.questionText = questionText;
        this.reportIssueOptions = reportIssueOptions;
        this.continueButtonText = continueButtonText;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DetectEgregiousReasonSelectionTaskHandlerContract copy$default(DetectEgregiousReasonSelectionTaskHandlerContract detectEgregiousReasonSelectionTaskHandlerContract, String str, List list, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = detectEgregiousReasonSelectionTaskHandlerContract.questionText;
        }
        if ((i2 & 2) != 0) {
            list = detectEgregiousReasonSelectionTaskHandlerContract.reportIssueOptions;
        }
        if ((i2 & 4) != 0) {
            str2 = detectEgregiousReasonSelectionTaskHandlerContract.continueButtonText;
        }
        return detectEgregiousReasonSelectionTaskHandlerContract.copy(str, list, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQuestionText() {
        return this.questionText;
    }

    public final List<PhotoFeedbackOverrideOption> component2() {
        return this.reportIssueOptions;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContinueButtonText() {
        return this.continueButtonText;
    }

    public final DetectEgregiousReasonSelectionTaskHandlerContract copy(String questionText, List<PhotoFeedbackOverrideOption> reportIssueOptions, String continueButtonText) {
        Intrinsics.checkNotNullParameter(questionText, "questionText");
        Intrinsics.checkNotNullParameter(reportIssueOptions, "reportIssueOptions");
        Intrinsics.checkNotNullParameter(continueButtonText, "continueButtonText");
        return new DetectEgregiousReasonSelectionTaskHandlerContract(questionText, reportIssueOptions, continueButtonText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetectEgregiousReasonSelectionTaskHandlerContract)) {
            return false;
        }
        DetectEgregiousReasonSelectionTaskHandlerContract detectEgregiousReasonSelectionTaskHandlerContract = (DetectEgregiousReasonSelectionTaskHandlerContract) other;
        return Intrinsics.areEqual(this.questionText, detectEgregiousReasonSelectionTaskHandlerContract.questionText) && Intrinsics.areEqual(this.reportIssueOptions, detectEgregiousReasonSelectionTaskHandlerContract.reportIssueOptions) && Intrinsics.areEqual(this.continueButtonText, detectEgregiousReasonSelectionTaskHandlerContract.continueButtonText);
    }

    public final String getContinueButtonText() {
        return this.continueButtonText;
    }

    public final String getQuestionText() {
        return this.questionText;
    }

    public final List<PhotoFeedbackOverrideOption> getReportIssueOptions() {
        return this.reportIssueOptions;
    }

    public int hashCode() {
        return this.continueButtonText.hashCode() + B$$ExternalSyntheticOutline0.m(this.questionText.hashCode() * 31, 31, this.reportIssueOptions);
    }

    public String toString() {
        String str = this.questionText;
        List<PhotoFeedbackOverrideOption> list = this.reportIssueOptions;
        return G$$ExternalSyntheticOutline0.m(V$$ExternalSyntheticOutline0.m("DetectEgregiousReasonSelectionTaskHandlerContract(questionText=", str, ", reportIssueOptions=", ", continueButtonText=", list), this.continueButtonText, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
