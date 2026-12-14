package com.amazon.rabbit.android.routingFeedback.brics.feedbackIngress;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.guidance.DriverGuidanceExecutorFragmentKt;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.routingFeedback.models.QuestionStateMachineInput;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeedbackIngressCardContract.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/android/routingFeedback/brics/feedbackIngress/Question;", "", "questionId", "", "questionName", "topic", "category", DriverGuidanceExecutorFragmentKt.STATE_MACHINE_INPUT, "Lcom/amazon/rabbit/android/routingFeedback/models/QuestionStateMachineInput;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/routingFeedback/models/QuestionStateMachineInput;)V", "getQuestionId", "()Ljava/lang/String;", "getQuestionName", "getTopic", "getCategory", "getStateMachineInput", "()Lcom/amazon/rabbit/android/routingFeedback/models/QuestionStateMachineInput;", "setStateMachineInput", "(Lcom/amazon/rabbit/android/routingFeedback/models/QuestionStateMachineInput;)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitRoutingFeedbackIngress-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Question {
    private final String category;
    private final String questionId;
    private final String questionName;
    private QuestionStateMachineInput stateMachineInput;
    private final String topic;

    public Question(String questionId, String questionName, String topic, String category, QuestionStateMachineInput stateMachineInput) {
        Intrinsics.checkNotNullParameter(questionId, "questionId");
        Intrinsics.checkNotNullParameter(questionName, "questionName");
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(stateMachineInput, "stateMachineInput");
        this.questionId = questionId;
        this.questionName = questionName;
        this.topic = topic;
        this.category = category;
        this.stateMachineInput = stateMachineInput;
    }

    public static /* synthetic */ Question copy$default(Question question, String str, String str2, String str3, String str4, QuestionStateMachineInput questionStateMachineInput, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = question.questionId;
        }
        if ((i2 & 2) != 0) {
            str2 = question.questionName;
        }
        if ((i2 & 4) != 0) {
            str3 = question.topic;
        }
        if ((i2 & 8) != 0) {
            str4 = question.category;
        }
        if ((i2 & 16) != 0) {
            questionStateMachineInput = question.stateMachineInput;
        }
        QuestionStateMachineInput questionStateMachineInput2 = questionStateMachineInput;
        String str5 = str3;
        return question.copy(str, str2, str5, str4, questionStateMachineInput2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQuestionId() {
        return this.questionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getQuestionName() {
        return this.questionName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTopic() {
        return this.topic;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final QuestionStateMachineInput getStateMachineInput() {
        return this.stateMachineInput;
    }

    public final Question copy(String questionId, String questionName, String topic, String category, QuestionStateMachineInput stateMachineInput) {
        Intrinsics.checkNotNullParameter(questionId, "questionId");
        Intrinsics.checkNotNullParameter(questionName, "questionName");
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(stateMachineInput, "stateMachineInput");
        return new Question(questionId, questionName, topic, category, stateMachineInput);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Question)) {
            return false;
        }
        Question question = (Question) other;
        return Intrinsics.areEqual(this.questionId, question.questionId) && Intrinsics.areEqual(this.questionName, question.questionName) && Intrinsics.areEqual(this.topic, question.topic) && Intrinsics.areEqual(this.category, question.category) && Intrinsics.areEqual(this.stateMachineInput, question.stateMachineInput);
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getQuestionId() {
        return this.questionId;
    }

    public final String getQuestionName() {
        return this.questionName;
    }

    public final QuestionStateMachineInput getStateMachineInput() {
        return this.stateMachineInput;
    }

    public final String getTopic() {
        return this.topic;
    }

    public int hashCode() {
        return this.stateMachineInput.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.questionId.hashCode() * 31, 31, this.questionName), 31, this.topic), 31, this.category);
    }

    public final void setStateMachineInput(QuestionStateMachineInput questionStateMachineInput) {
        Intrinsics.checkNotNullParameter(questionStateMachineInput, "<set-?>");
        this.stateMachineInput = questionStateMachineInput;
    }

    public String toString() {
        String str = this.questionId;
        String str2 = this.questionName;
        String str3 = this.topic;
        String str4 = this.category;
        QuestionStateMachineInput questionStateMachineInput = this.stateMachineInput;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("Question(questionId=", str, ", questionName=", str2, ", topic=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", category=", str4, ", stateMachineInput=");
        sbM.append(questionStateMachineInput);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
