package com.amazon.rabbit.instruction.client.kotlin;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnswerQuestionEventData.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0014B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096\u0082\u0004J\n\u0010\u0012\u001a\u00020\u0013H\u0096\u0080\u0004R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/AnswerQuestionEventData;", "Lcom/amazon/rabbit/instruction/client/kotlin/TypeSpecificEventData;", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/AnswerQuestionEventData$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/AnswerQuestionEventData$Builder;)V", "selectedAnswerChoiceIds", "", "", "getSelectedAnswerChoiceIds", "()Ljava/util/List;", "freeFormAnswer", "getFreeFormAnswer", "()Ljava/lang/String;", "equals", "", "other", "", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AnswerQuestionEventData extends TypeSpecificEventData {
    private final String freeFormAnswer;
    private final List<String> selectedAnswerChoiceIds;

    /* JADX INFO: compiled from: AnswerQuestionEventData.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0010\u001a\u00020\u00002\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005J\u0010\u0010\u0011\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006J\u0006\u0010\u0012\u001a\u00020\u0013R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/AnswerQuestionEventData$Builder;", "", "<init>", "()V", "internalselectedAnswerChoiceIds", "", "", "getInternalselectedAnswerChoiceIds$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/util/List;", "setInternalselectedAnswerChoiceIds$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/util/List;)V", "internalfreeFormAnswer", "getInternalfreeFormAnswer$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalfreeFormAnswer$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "selectedAnswerChoiceIds", "freeFormAnswer", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/AnswerQuestionEventData;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internalfreeFormAnswer;
        private List<String> internalselectedAnswerChoiceIds;

        public final AnswerQuestionEventData build() {
            return new AnswerQuestionEventData(this, null);
        }

        public final Builder freeFormAnswer(String freeFormAnswer) {
            this.internalfreeFormAnswer = freeFormAnswer;
            return this;
        }

        /* JADX INFO: renamed from: getInternalfreeFormAnswer$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalfreeFormAnswer() {
            return this.internalfreeFormAnswer;
        }

        public final List<String> getInternalselectedAnswerChoiceIds$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalselectedAnswerChoiceIds;
        }

        public final Builder selectedAnswerChoiceIds(List<String> selectedAnswerChoiceIds) {
            this.internalselectedAnswerChoiceIds = selectedAnswerChoiceIds;
            return this;
        }

        public final void setInternalfreeFormAnswer$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalfreeFormAnswer = str;
        }

        public final void setInternalselectedAnswerChoiceIds$RabbitInstructionServiceClient_Kotlin_release(List<String> list) {
            this.internalselectedAnswerChoiceIds = list;
        }
    }

    private AnswerQuestionEventData(Builder builder) {
        this.selectedAnswerChoiceIds = builder.getInternalselectedAnswerChoiceIds$RabbitInstructionServiceClient_Kotlin_release();
        this.freeFormAnswer = builder.getInternalfreeFormAnswer();
    }

    public /* synthetic */ AnswerQuestionEventData(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, AnswerQuestionEventData.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.AnswerQuestionEventData");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((AnswerQuestionEventData) other).hashCode()));
    }

    public final String getFreeFormAnswer() {
        return this.freeFormAnswer;
    }

    public final List<String> getSelectedAnswerChoiceIds() {
        return this.selectedAnswerChoiceIds;
    }

    public int hashCode() {
        List<String> list = this.selectedAnswerChoiceIds;
        int iHashCode = (list != null ? list.hashCode() : 0) * 31;
        String str = this.freeFormAnswer;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }
}
