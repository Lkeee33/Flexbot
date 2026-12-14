package com.amazon.rabbit.instruction.client.kotlin;

import com.amazon.rabbit.data.synchronizers.StateMachineDataSynchronizer;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StateMachineContent.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0010B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0096\u0082\u0004J\n\u0010\u000e\u001a\u00020\u000fH\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/StateMachineContent;", "Lcom/amazon/rabbit/instruction/client/kotlin/Content;", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/StateMachineContent$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/StateMachineContent$Builder;)V", StateMachineDataSynchronizer.RISE_DOCUMENT_STATEMACHINE, "", "getBase64EncodedStateMachine", "()Ljava/lang/String;", "equals", "", "other", "", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StateMachineContent extends Content {
    private final String base64EncodedStateMachine;

    /* JADX INFO: compiled from: StateMachineContent.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u000b\u001a\u00020\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/StateMachineContent$Builder;", "", "<init>", "()V", "internalbase64EncodedStateMachine", "", "getInternalbase64EncodedStateMachine$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalbase64EncodedStateMachine$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", StateMachineDataSynchronizer.RISE_DOCUMENT_STATEMACHINE, JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/StateMachineContent;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internalbase64EncodedStateMachine;

        public final Builder base64EncodedStateMachine(String base64EncodedStateMachine) {
            this.internalbase64EncodedStateMachine = base64EncodedStateMachine;
            return this;
        }

        public final StateMachineContent build() {
            return new StateMachineContent(this, null);
        }

        /* JADX INFO: renamed from: getInternalbase64EncodedStateMachine$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalbase64EncodedStateMachine() {
            return this.internalbase64EncodedStateMachine;
        }

        public final void setInternalbase64EncodedStateMachine$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalbase64EncodedStateMachine = str;
        }
    }

    private StateMachineContent(Builder builder) {
        String internalbase64EncodedStateMachine = builder.getInternalbase64EncodedStateMachine();
        Intrinsics.checkNotNull(internalbase64EncodedStateMachine);
        this.base64EncodedStateMachine = internalbase64EncodedStateMachine;
    }

    public /* synthetic */ StateMachineContent(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, StateMachineContent.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.StateMachineContent");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((StateMachineContent) other).hashCode()));
    }

    public final String getBase64EncodedStateMachine() {
        return this.base64EncodedStateMachine;
    }

    public int hashCode() {
        return this.base64EncodedStateMachine.hashCode();
    }
}
