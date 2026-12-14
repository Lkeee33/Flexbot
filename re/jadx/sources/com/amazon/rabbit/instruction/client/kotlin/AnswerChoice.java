package com.amazon.rabbit.instruction.client.kotlin;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnswerChoice.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u000f\u001a\u00020\u0010H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/AnswerChoice;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/AnswerChoice$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/AnswerChoice$Builder;)V", "answerId", "", "getAnswerId", "()Ljava/lang/String;", "answer", "getAnswer", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AnswerChoice {
    private final String answer;
    private final String answerId;

    /* JADX INFO: compiled from: AnswerChoice.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\r\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u000e\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u000f\u001a\u00020\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/AnswerChoice$Builder;", "", "<init>", "()V", "internalanswerId", "", "getInternalanswerId$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalanswerId$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalanswer", "getInternalanswer$RabbitInstructionServiceClient_Kotlin_release", "setInternalanswer$RabbitInstructionServiceClient_Kotlin_release", "answerId", "answer", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/AnswerChoice;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internalanswer;
        private String internalanswerId;

        public final Builder answer(String answer) {
            this.internalanswer = answer;
            return this;
        }

        public final Builder answerId(String answerId) {
            this.internalanswerId = answerId;
            return this;
        }

        public final AnswerChoice build() {
            return new AnswerChoice(this, null);
        }

        /* JADX INFO: renamed from: getInternalanswer$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalanswer() {
            return this.internalanswer;
        }

        /* JADX INFO: renamed from: getInternalanswerId$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalanswerId() {
            return this.internalanswerId;
        }

        public final void setInternalanswer$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalanswer = str;
        }

        public final void setInternalanswerId$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalanswerId = str;
        }
    }

    private AnswerChoice(Builder builder) {
        String internalanswerId = builder.getInternalanswerId();
        Intrinsics.checkNotNull(internalanswerId);
        this.answerId = internalanswerId;
        String internalanswer = builder.getInternalanswer();
        Intrinsics.checkNotNull(internalanswer);
        this.answer = internalanswer;
    }

    public /* synthetic */ AnswerChoice(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, AnswerChoice.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.AnswerChoice");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((AnswerChoice) other).hashCode()));
    }

    public final String getAnswer() {
        return this.answer;
    }

    public final String getAnswerId() {
        return this.answerId;
    }

    public int hashCode() {
        return this.answer.hashCode() + (this.answerId.hashCode() * 31);
    }
}
