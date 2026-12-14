package com.amazon.rabbit.android.questionverification.presentation;

import com.amazon.lastmile.itinerary.models.Question;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuestionContract.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\r\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0006HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/presentation/QuestionContract;", "", "question", "Lcom/amazon/lastmile/itinerary/models/Question;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/Question;", "workflowType", "", "<init>", "(Lcom/amazon/lastmile/itinerary/models/Question;Ljava/lang/String;)V", "getQuestion", "()Lcom/amazon/lastmile/itinerary/models/Question;", "getWorkflowType", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class QuestionContract {
    private final Question question;
    private final String workflowType;

    public QuestionContract(Question question, String str) {
        Intrinsics.checkNotNullParameter(question, "question");
        this.question = question;
        this.workflowType = str;
    }

    public /* synthetic */ QuestionContract(Question question, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(question, (i2 & 2) != 0 ? null : str);
    }

    public static /* synthetic */ QuestionContract copy$default(QuestionContract questionContract, Question question, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            question = questionContract.question;
        }
        if ((i2 & 2) != 0) {
            str = questionContract.workflowType;
        }
        return questionContract.copy(question, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Question getQuestion() {
        return this.question;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getWorkflowType() {
        return this.workflowType;
    }

    public final QuestionContract copy(Question question, String workflowType) {
        Intrinsics.checkNotNullParameter(question, "question");
        return new QuestionContract(question, workflowType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuestionContract)) {
            return false;
        }
        QuestionContract questionContract = (QuestionContract) other;
        return Intrinsics.areEqual(this.question, questionContract.question) && Intrinsics.areEqual(this.workflowType, questionContract.workflowType);
    }

    public final Question getQuestion() {
        return this.question;
    }

    public final String getWorkflowType() {
        return this.workflowType;
    }

    public int hashCode() {
        int iHashCode = this.question.hashCode() * 31;
        String str = this.workflowType;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "QuestionContract(question=" + this.question + ", workflowType=" + this.workflowType + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
