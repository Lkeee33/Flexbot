package com.amazon.rabbit.platform.authentication.ui.brics.securityquestions.models;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SecurityQuestion.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/brics/securityquestions/models/SecurityQuestionAndAnswer;", "", "question", "", "answer", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getQuestion", "()Ljava/lang/String;", "setQuestion", "(Ljava/lang/String;)V", "getAnswer", "setAnswer", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SecurityQuestionAndAnswer {
    private String answer;
    private String question;

    public SecurityQuestionAndAnswer(String str, String str2) {
        this.question = str;
        this.answer = str2;
    }

    public static /* synthetic */ SecurityQuestionAndAnswer copy$default(SecurityQuestionAndAnswer securityQuestionAndAnswer, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = securityQuestionAndAnswer.question;
        }
        if ((i2 & 2) != 0) {
            str2 = securityQuestionAndAnswer.answer;
        }
        return securityQuestionAndAnswer.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQuestion() {
        return this.question;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAnswer() {
        return this.answer;
    }

    public final SecurityQuestionAndAnswer copy(String question, String answer) {
        return new SecurityQuestionAndAnswer(question, answer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SecurityQuestionAndAnswer)) {
            return false;
        }
        SecurityQuestionAndAnswer securityQuestionAndAnswer = (SecurityQuestionAndAnswer) other;
        return Intrinsics.areEqual(this.question, securityQuestionAndAnswer.question) && Intrinsics.areEqual(this.answer, securityQuestionAndAnswer.answer);
    }

    public final String getAnswer() {
        return this.answer;
    }

    public final String getQuestion() {
        return this.question;
    }

    public int hashCode() {
        String str = this.question;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.answer;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setAnswer(String str) {
        this.answer = str;
    }

    public final void setQuestion(String str) {
        this.question = str;
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("SecurityQuestionAndAnswer(question=", this.question, ", answer=", this.answer, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
