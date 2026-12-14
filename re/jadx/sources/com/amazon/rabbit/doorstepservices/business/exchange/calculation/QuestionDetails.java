package com.amazon.rabbit.doorstepservices.business.exchange.calculation;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.fips.QuestionStatus;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuestionDetails.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/business/exchange/calculation/QuestionDetails;", "", "id", "", "answer", "status", "Lcom/amazon/fips/QuestionStatus;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/fips/QuestionStatus;)V", "getId", "()Ljava/lang/String;", "getAnswer", "getStatus", "()Lcom/amazon/fips/QuestionStatus;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class QuestionDetails {
    private final String answer;
    private final String id;
    private final QuestionStatus status;

    public QuestionDetails(String id, String answer, QuestionStatus status) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(answer, "answer");
        Intrinsics.checkNotNullParameter(status, "status");
        this.id = id;
        this.answer = answer;
        this.status = status;
    }

    public static /* synthetic */ QuestionDetails copy$default(QuestionDetails questionDetails, String str, String str2, QuestionStatus questionStatus, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = questionDetails.id;
        }
        if ((i2 & 2) != 0) {
            str2 = questionDetails.answer;
        }
        if ((i2 & 4) != 0) {
            questionStatus = questionDetails.status;
        }
        return questionDetails.copy(str, str2, questionStatus);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAnswer() {
        return this.answer;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final QuestionStatus getStatus() {
        return this.status;
    }

    public final QuestionDetails copy(String id, String answer, QuestionStatus status) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(answer, "answer");
        Intrinsics.checkNotNullParameter(status, "status");
        return new QuestionDetails(id, answer, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuestionDetails)) {
            return false;
        }
        QuestionDetails questionDetails = (QuestionDetails) other;
        return Intrinsics.areEqual(this.id, questionDetails.id) && Intrinsics.areEqual(this.answer, questionDetails.answer) && this.status == questionDetails.status;
    }

    public final String getAnswer() {
        return this.answer;
    }

    public final String getId() {
        return this.id;
    }

    public final QuestionStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        return this.status.hashCode() + c$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.answer);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.answer;
        QuestionStatus questionStatus = this.status;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("QuestionDetails(id=", str, ", answer=", str2, ", status=");
        sbM.append(questionStatus);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
