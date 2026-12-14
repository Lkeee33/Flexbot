package com.amazon.rabbit.instruction.client.kotlin;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CallAgentInfo.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u000f\u001a\u00020\u0010H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/CallAgentInfo;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/CallAgentInfo$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/CallAgentInfo$Builder;)V", "agentPhoneNumber", "", "getAgentPhoneNumber", "()Ljava/lang/String;", "skillId", "getSkillId", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CallAgentInfo {
    private final String agentPhoneNumber;
    private final String skillId;

    /* JADX INFO: compiled from: CallAgentInfo.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\r\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u000e\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u000f\u001a\u00020\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/CallAgentInfo$Builder;", "", "<init>", "()V", "internalagentPhoneNumber", "", "getInternalagentPhoneNumber$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalagentPhoneNumber$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalskillId", "getInternalskillId$RabbitInstructionServiceClient_Kotlin_release", "setInternalskillId$RabbitInstructionServiceClient_Kotlin_release", "agentPhoneNumber", "skillId", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/CallAgentInfo;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internalagentPhoneNumber;
        private String internalskillId;

        public final Builder agentPhoneNumber(String agentPhoneNumber) {
            this.internalagentPhoneNumber = agentPhoneNumber;
            return this;
        }

        public final CallAgentInfo build() {
            return new CallAgentInfo(this, null);
        }

        /* JADX INFO: renamed from: getInternalagentPhoneNumber$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalagentPhoneNumber() {
            return this.internalagentPhoneNumber;
        }

        /* JADX INFO: renamed from: getInternalskillId$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalskillId() {
            return this.internalskillId;
        }

        public final void setInternalagentPhoneNumber$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalagentPhoneNumber = str;
        }

        public final void setInternalskillId$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalskillId = str;
        }

        public final Builder skillId(String skillId) {
            this.internalskillId = skillId;
            return this;
        }
    }

    private CallAgentInfo(Builder builder) {
        String internalagentPhoneNumber = builder.getInternalagentPhoneNumber();
        Intrinsics.checkNotNull(internalagentPhoneNumber);
        this.agentPhoneNumber = internalagentPhoneNumber;
        String internalskillId = builder.getInternalskillId();
        Intrinsics.checkNotNull(internalskillId);
        this.skillId = internalskillId;
    }

    public /* synthetic */ CallAgentInfo(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, CallAgentInfo.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.CallAgentInfo");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((CallAgentInfo) other).hashCode()));
    }

    public final String getAgentPhoneNumber() {
        return this.agentPhoneNumber;
    }

    public final String getSkillId() {
        return this.skillId;
    }

    public int hashCode() {
        return this.skillId.hashCode() + (this.agentPhoneNumber.hashCode() * 31);
    }
}
