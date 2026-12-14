package com.amazon.rabbit.android.questionverification.presentation;

import com.amazon.lastmile.itinerary.models.QuestionVerificationResult;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuestionContract.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\u0011\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J!\u0010\u0013\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u001e\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/presentation/QuestionContractOutput;", "", "questionVerificationResult", "Lcom/amazon/lastmile/itinerary/models/QuestionVerificationResult;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/QuestionVerificationResult;", "userAction", "Lcom/amazon/rabbit/android/questionverification/presentation/UserAction;", "<init>", "(Lcom/amazon/lastmile/itinerary/models/QuestionVerificationResult;Lcom/amazon/rabbit/android/questionverification/presentation/UserAction;)V", "getQuestionVerificationResult", "()Lcom/amazon/lastmile/itinerary/models/QuestionVerificationResult;", "setQuestionVerificationResult", "(Lcom/amazon/lastmile/itinerary/models/QuestionVerificationResult;)V", "getUserAction", "()Lcom/amazon/rabbit/android/questionverification/presentation/UserAction;", "setUserAction", "(Lcom/amazon/rabbit/android/questionverification/presentation/UserAction;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class QuestionContractOutput {
    private QuestionVerificationResult questionVerificationResult;
    private UserAction userAction;

    public QuestionContractOutput(QuestionVerificationResult questionVerificationResult, UserAction userAction) {
        Intrinsics.checkNotNullParameter(questionVerificationResult, "questionVerificationResult");
        Intrinsics.checkNotNullParameter(userAction, "userAction");
        this.questionVerificationResult = questionVerificationResult;
        this.userAction = userAction;
    }

    public static /* synthetic */ QuestionContractOutput copy$default(QuestionContractOutput questionContractOutput, QuestionVerificationResult questionVerificationResult, UserAction userAction, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            questionVerificationResult = questionContractOutput.questionVerificationResult;
        }
        if ((i2 & 2) != 0) {
            userAction = questionContractOutput.userAction;
        }
        return questionContractOutput.copy(questionVerificationResult, userAction);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final QuestionVerificationResult getQuestionVerificationResult() {
        return this.questionVerificationResult;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final UserAction getUserAction() {
        return this.userAction;
    }

    public final QuestionContractOutput copy(QuestionVerificationResult questionVerificationResult, UserAction userAction) {
        Intrinsics.checkNotNullParameter(questionVerificationResult, "questionVerificationResult");
        Intrinsics.checkNotNullParameter(userAction, "userAction");
        return new QuestionContractOutput(questionVerificationResult, userAction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuestionContractOutput)) {
            return false;
        }
        QuestionContractOutput questionContractOutput = (QuestionContractOutput) other;
        return Intrinsics.areEqual(this.questionVerificationResult, questionContractOutput.questionVerificationResult) && this.userAction == questionContractOutput.userAction;
    }

    public final QuestionVerificationResult getQuestionVerificationResult() {
        return this.questionVerificationResult;
    }

    public final UserAction getUserAction() {
        return this.userAction;
    }

    public int hashCode() {
        return this.userAction.hashCode() + (this.questionVerificationResult.hashCode() * 31);
    }

    public final void setQuestionVerificationResult(QuestionVerificationResult questionVerificationResult) {
        Intrinsics.checkNotNullParameter(questionVerificationResult, "<set-?>");
        this.questionVerificationResult = questionVerificationResult;
    }

    public final void setUserAction(UserAction userAction) {
        Intrinsics.checkNotNullParameter(userAction, "<set-?>");
        this.userAction = userAction;
    }

    public String toString() {
        return "QuestionContractOutput(questionVerificationResult=" + this.questionVerificationResult + ", userAction=" + this.userAction + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
