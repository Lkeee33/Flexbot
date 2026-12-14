package com.amazon.rabbit.android.questionverification.models;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Question.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0016\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0017J\u000e\u0010\u0018\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u0019J\u000e\u0010\u001a\u001a\u00020\u0007HÀ\u0003¢\u0006\u0002\b\u001bJ\u000e\u0010\u001c\u001a\u00020\tHÀ\u0003¢\u0006\u0002\b\u001dJ1\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\b\u001a\u00020\tX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006%"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/models/Question;", "", "id", "", ExtendedNewsfeedRow.BODY, "Lcom/amazon/rabbit/android/questionverification/models/QuestionBody;", "metaData", "Lcom/amazon/rabbit/android/questionverification/models/QuestionMetaData;", "verificationResult", "Lcom/amazon/rabbit/android/questionverification/models/QuestionVerificationResult;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/questionverification/models/QuestionBody;Lcom/amazon/rabbit/android/questionverification/models/QuestionMetaData;Lcom/amazon/rabbit/android/questionverification/models/QuestionVerificationResult;)V", "getId$RabbitAndroidQuestionVerification_release", "()Ljava/lang/String;", "getBody$RabbitAndroidQuestionVerification_release", "()Lcom/amazon/rabbit/android/questionverification/models/QuestionBody;", "getMetaData$RabbitAndroidQuestionVerification_release", "()Lcom/amazon/rabbit/android/questionverification/models/QuestionMetaData;", "getVerificationResult$RabbitAndroidQuestionVerification_release", "()Lcom/amazon/rabbit/android/questionverification/models/QuestionVerificationResult;", "setVerificationResult$RabbitAndroidQuestionVerification_release", "(Lcom/amazon/rabbit/android/questionverification/models/QuestionVerificationResult;)V", "component1", "component1$RabbitAndroidQuestionVerification_release", "component2", "component2$RabbitAndroidQuestionVerification_release", "component3", "component3$RabbitAndroidQuestionVerification_release", "component4", "component4$RabbitAndroidQuestionVerification_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Question {
    private final QuestionBody body;
    private final String id;
    private final QuestionMetaData metaData;
    private QuestionVerificationResult verificationResult;

    public Question(String id, QuestionBody body, QuestionMetaData metaData, QuestionVerificationResult verificationResult) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(metaData, "metaData");
        Intrinsics.checkNotNullParameter(verificationResult, "verificationResult");
        this.id = id;
        this.body = body;
        this.metaData = metaData;
        this.verificationResult = verificationResult;
    }

    public static /* synthetic */ Question copy$default(Question question, String str, QuestionBody questionBody, QuestionMetaData questionMetaData, QuestionVerificationResult questionVerificationResult, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = question.id;
        }
        if ((i2 & 2) != 0) {
            questionBody = question.body;
        }
        if ((i2 & 4) != 0) {
            questionMetaData = question.metaData;
        }
        if ((i2 & 8) != 0) {
            questionVerificationResult = question.verificationResult;
        }
        return question.copy(str, questionBody, questionMetaData, questionVerificationResult);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidQuestionVerification_release, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidQuestionVerification_release, reason: from getter */
    public final QuestionBody getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidQuestionVerification_release, reason: from getter */
    public final QuestionMetaData getMetaData() {
        return this.metaData;
    }

    /* JADX INFO: renamed from: component4$RabbitAndroidQuestionVerification_release, reason: from getter */
    public final QuestionVerificationResult getVerificationResult() {
        return this.verificationResult;
    }

    public final Question copy(String id, QuestionBody body, QuestionMetaData metaData, QuestionVerificationResult verificationResult) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(metaData, "metaData");
        Intrinsics.checkNotNullParameter(verificationResult, "verificationResult");
        return new Question(id, body, metaData, verificationResult);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Question)) {
            return false;
        }
        Question question = (Question) other;
        return Intrinsics.areEqual(this.id, question.id) && Intrinsics.areEqual(this.body, question.body) && Intrinsics.areEqual(this.metaData, question.metaData) && Intrinsics.areEqual(this.verificationResult, question.verificationResult);
    }

    public final QuestionBody getBody$RabbitAndroidQuestionVerification_release() {
        return this.body;
    }

    public final String getId$RabbitAndroidQuestionVerification_release() {
        return this.id;
    }

    public final QuestionMetaData getMetaData$RabbitAndroidQuestionVerification_release() {
        return this.metaData;
    }

    public final QuestionVerificationResult getVerificationResult$RabbitAndroidQuestionVerification_release() {
        return this.verificationResult;
    }

    public int hashCode() {
        return this.verificationResult.hashCode() + ((this.metaData.hashCode() + ((this.body.hashCode() + (this.id.hashCode() * 31)) * 31)) * 31);
    }

    public final void setVerificationResult$RabbitAndroidQuestionVerification_release(QuestionVerificationResult questionVerificationResult) {
        Intrinsics.checkNotNullParameter(questionVerificationResult, "<set-?>");
        this.verificationResult = questionVerificationResult;
    }

    public String toString() {
        return "Question(id=" + this.id + ", body=" + this.body + ", metaData=" + this.metaData + ", verificationResult=" + this.verificationResult + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
