package com.amazon.feedback.models;

import a.B$$ExternalSyntheticOutline0;
import a.G$$ExternalSyntheticOutline0;
import a.V$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeliveryInstructionFeedbackOutput.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/amazon/feedback/models/DeliveryInstructionFeedbackQuestionAndAnswerList;", "", "questionId", "", "answerIdList", "", "metadata", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getQuestionId", "()Ljava/lang/String;", "getAnswerIdList", "()Ljava/util/List;", "getMetadata", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitDeliveryInstructionFeedbackIngress-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DeliveryInstructionFeedbackQuestionAndAnswerList {
    private final List<String> answerIdList;
    private final String metadata;
    private final String questionId;

    public DeliveryInstructionFeedbackQuestionAndAnswerList(String questionId, List<String> answerIdList, String metadata) {
        Intrinsics.checkNotNullParameter(questionId, "questionId");
        Intrinsics.checkNotNullParameter(answerIdList, "answerIdList");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        this.questionId = questionId;
        this.answerIdList = answerIdList;
        this.metadata = metadata;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DeliveryInstructionFeedbackQuestionAndAnswerList copy$default(DeliveryInstructionFeedbackQuestionAndAnswerList deliveryInstructionFeedbackQuestionAndAnswerList, String str, List list, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = deliveryInstructionFeedbackQuestionAndAnswerList.questionId;
        }
        if ((i2 & 2) != 0) {
            list = deliveryInstructionFeedbackQuestionAndAnswerList.answerIdList;
        }
        if ((i2 & 4) != 0) {
            str2 = deliveryInstructionFeedbackQuestionAndAnswerList.metadata;
        }
        return deliveryInstructionFeedbackQuestionAndAnswerList.copy(str, list, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQuestionId() {
        return this.questionId;
    }

    public final List<String> component2() {
        return this.answerIdList;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMetadata() {
        return this.metadata;
    }

    public final DeliveryInstructionFeedbackQuestionAndAnswerList copy(String questionId, List<String> answerIdList, String metadata) {
        Intrinsics.checkNotNullParameter(questionId, "questionId");
        Intrinsics.checkNotNullParameter(answerIdList, "answerIdList");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        return new DeliveryInstructionFeedbackQuestionAndAnswerList(questionId, answerIdList, metadata);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeliveryInstructionFeedbackQuestionAndAnswerList)) {
            return false;
        }
        DeliveryInstructionFeedbackQuestionAndAnswerList deliveryInstructionFeedbackQuestionAndAnswerList = (DeliveryInstructionFeedbackQuestionAndAnswerList) other;
        return Intrinsics.areEqual(this.questionId, deliveryInstructionFeedbackQuestionAndAnswerList.questionId) && Intrinsics.areEqual(this.answerIdList, deliveryInstructionFeedbackQuestionAndAnswerList.answerIdList) && Intrinsics.areEqual(this.metadata, deliveryInstructionFeedbackQuestionAndAnswerList.metadata);
    }

    public final List<String> getAnswerIdList() {
        return this.answerIdList;
    }

    public final String getMetadata() {
        return this.metadata;
    }

    public final String getQuestionId() {
        return this.questionId;
    }

    public int hashCode() {
        return this.metadata.hashCode() + B$$ExternalSyntheticOutline0.m(this.questionId.hashCode() * 31, 31, this.answerIdList);
    }

    public String toString() {
        String str = this.questionId;
        List<String> list = this.answerIdList;
        return G$$ExternalSyntheticOutline0.m(V$$ExternalSyntheticOutline0.m("DeliveryInstructionFeedbackQuestionAndAnswerList(questionId=", str, ", answerIdList=", ", metadata=", list), this.metadata, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
