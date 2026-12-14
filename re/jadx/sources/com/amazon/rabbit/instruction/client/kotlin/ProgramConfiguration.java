package com.amazon.rabbit.instruction.client.kotlin;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProgramConfiguration.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\r\u001a\u00020\u000eH\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/ProgramConfiguration;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/ProgramConfiguration$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/ProgramConfiguration$Builder;)V", "callAgentInfo", "Lcom/amazon/rabbit/instruction/client/kotlin/CallAgentInfo;", "getCallAgentInfo", "()Lcom/amazon/rabbit/instruction/client/kotlin/CallAgentInfo;", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ProgramConfiguration {
    private final CallAgentInfo callAgentInfo;

    /* JADX INFO: compiled from: ProgramConfiguration.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u000b\u001a\u00020\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/ProgramConfiguration$Builder;", "", "<init>", "()V", "internalcallAgentInfo", "Lcom/amazon/rabbit/instruction/client/kotlin/CallAgentInfo;", "getInternalcallAgentInfo$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/CallAgentInfo;", "setInternalcallAgentInfo$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/CallAgentInfo;)V", "callAgentInfo", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/ProgramConfiguration;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private CallAgentInfo internalcallAgentInfo;

        public final ProgramConfiguration build() {
            return new ProgramConfiguration(this, null);
        }

        public final Builder callAgentInfo(CallAgentInfo callAgentInfo) {
            this.internalcallAgentInfo = callAgentInfo;
            return this;
        }

        /* JADX INFO: renamed from: getInternalcallAgentInfo$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final CallAgentInfo getInternalcallAgentInfo() {
            return this.internalcallAgentInfo;
        }

        public final void setInternalcallAgentInfo$RabbitInstructionServiceClient_Kotlin_release(CallAgentInfo callAgentInfo) {
            this.internalcallAgentInfo = callAgentInfo;
        }
    }

    private ProgramConfiguration(Builder builder) {
        CallAgentInfo internalcallAgentInfo = builder.getInternalcallAgentInfo();
        Intrinsics.checkNotNull(internalcallAgentInfo);
        this.callAgentInfo = internalcallAgentInfo;
    }

    public /* synthetic */ ProgramConfiguration(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, ProgramConfiguration.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.ProgramConfiguration");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((ProgramConfiguration) other).hashCode()));
    }

    public final CallAgentInfo getCallAgentInfo() {
        return this.callAgentInfo;
    }

    public int hashCode() {
        return this.callAgentInfo.toString().hashCode();
    }
}
