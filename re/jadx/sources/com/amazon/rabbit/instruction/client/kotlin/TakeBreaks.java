package com.amazon.rabbit.instruction.client.kotlin;

import a.c$$ExternalSyntheticOutline0;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TakeBreaks.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u001aB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0096\u0082\u0004J\n\u0010\u0018\u001a\u00020\u0019H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\t¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/TakeBreaks;", "Lcom/amazon/rabbit/instruction/client/kotlin/InstructionTypeData;", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/TakeBreaks$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/TakeBreaks$Builder;)V", "informationalMessage", "", "getInformationalMessage", "()Ljava/lang/String;", "onBreakMessage", "getOnBreakMessage", "offBreakMessage", "getOffBreakMessage", "suppressBreakPunching", "", "getSuppressBreakPunching", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "startedBreakTimestamp", "getStartedBreakTimestamp", "equals", "other", "", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TakeBreaks extends InstructionTypeData {
    private final String informationalMessage;
    private final String offBreakMessage;
    private final String onBreakMessage;
    private final String startedBreakTimestamp;
    private final Boolean suppressBreakPunching;

    /* JADX INFO: compiled from: TakeBreaks.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001a\u001a\u00020\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001b\u001a\u00020\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001c\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u0005J\u0015\u0010\u001d\u001a\u00020\u00002\b\u0010\u001d\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010\u0005J\u0006\u0010 \u001a\u00020!R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0007\"\u0004\b\u0019\u0010\t¨\u0006\""}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/TakeBreaks$Builder;", "", "<init>", "()V", "internalinformationalMessage", "", "getInternalinformationalMessage$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalinformationalMessage$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalonBreakMessage", "getInternalonBreakMessage$RabbitInstructionServiceClient_Kotlin_release", "setInternalonBreakMessage$RabbitInstructionServiceClient_Kotlin_release", "internaloffBreakMessage", "getInternaloffBreakMessage$RabbitInstructionServiceClient_Kotlin_release", "setInternaloffBreakMessage$RabbitInstructionServiceClient_Kotlin_release", "internalsuppressBreakPunching", "", "getInternalsuppressBreakPunching$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Boolean;", "setInternalsuppressBreakPunching$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "internalstartedBreakTimestamp", "getInternalstartedBreakTimestamp$RabbitInstructionServiceClient_Kotlin_release", "setInternalstartedBreakTimestamp$RabbitInstructionServiceClient_Kotlin_release", "informationalMessage", "onBreakMessage", "offBreakMessage", "suppressBreakPunching", "(Ljava/lang/Boolean;)Lcom/amazon/rabbit/instruction/client/kotlin/TakeBreaks$Builder;", "startedBreakTimestamp", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/TakeBreaks;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internalinformationalMessage;
        private String internaloffBreakMessage;
        private String internalonBreakMessage;
        private String internalstartedBreakTimestamp;
        private Boolean internalsuppressBreakPunching;

        public final TakeBreaks build() {
            return new TakeBreaks(this, null);
        }

        /* JADX INFO: renamed from: getInternalinformationalMessage$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalinformationalMessage() {
            return this.internalinformationalMessage;
        }

        /* JADX INFO: renamed from: getInternaloffBreakMessage$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaloffBreakMessage() {
            return this.internaloffBreakMessage;
        }

        /* JADX INFO: renamed from: getInternalonBreakMessage$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalonBreakMessage() {
            return this.internalonBreakMessage;
        }

        /* JADX INFO: renamed from: getInternalstartedBreakTimestamp$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalstartedBreakTimestamp() {
            return this.internalstartedBreakTimestamp;
        }

        /* JADX INFO: renamed from: getInternalsuppressBreakPunching$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalsuppressBreakPunching() {
            return this.internalsuppressBreakPunching;
        }

        public final Builder informationalMessage(String informationalMessage) {
            this.internalinformationalMessage = informationalMessage;
            return this;
        }

        public final Builder offBreakMessage(String offBreakMessage) {
            this.internaloffBreakMessage = offBreakMessage;
            return this;
        }

        public final Builder onBreakMessage(String onBreakMessage) {
            this.internalonBreakMessage = onBreakMessage;
            return this;
        }

        public final void setInternalinformationalMessage$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalinformationalMessage = str;
        }

        public final void setInternaloffBreakMessage$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaloffBreakMessage = str;
        }

        public final void setInternalonBreakMessage$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalonBreakMessage = str;
        }

        public final void setInternalstartedBreakTimestamp$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalstartedBreakTimestamp = str;
        }

        public final void setInternalsuppressBreakPunching$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalsuppressBreakPunching = bool;
        }

        public final Builder startedBreakTimestamp(String startedBreakTimestamp) {
            this.internalstartedBreakTimestamp = startedBreakTimestamp;
            return this;
        }

        public final Builder suppressBreakPunching(Boolean suppressBreakPunching) {
            this.internalsuppressBreakPunching = suppressBreakPunching;
            return this;
        }
    }

    private TakeBreaks(Builder builder) {
        String internalinformationalMessage = builder.getInternalinformationalMessage();
        Intrinsics.checkNotNull(internalinformationalMessage);
        this.informationalMessage = internalinformationalMessage;
        String internalonBreakMessage = builder.getInternalonBreakMessage();
        Intrinsics.checkNotNull(internalonBreakMessage);
        this.onBreakMessage = internalonBreakMessage;
        String internaloffBreakMessage = builder.getInternaloffBreakMessage();
        Intrinsics.checkNotNull(internaloffBreakMessage);
        this.offBreakMessage = internaloffBreakMessage;
        this.suppressBreakPunching = builder.getInternalsuppressBreakPunching();
        this.startedBreakTimestamp = builder.getInternalstartedBreakTimestamp();
    }

    public /* synthetic */ TakeBreaks(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, TakeBreaks.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.TakeBreaks");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((TakeBreaks) other).hashCode()));
    }

    public final String getInformationalMessage() {
        return this.informationalMessage;
    }

    public final String getOffBreakMessage() {
        return this.offBreakMessage;
    }

    public final String getOnBreakMessage() {
        return this.onBreakMessage;
    }

    public final String getStartedBreakTimestamp() {
        return this.startedBreakTimestamp;
    }

    public final Boolean getSuppressBreakPunching() {
        return this.suppressBreakPunching;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.informationalMessage.hashCode() * 31, 31, this.onBreakMessage), 31, this.offBreakMessage);
        Boolean bool = this.suppressBreakPunching;
        int iHashCode = (iM + (bool != null ? Boolean.hashCode(bool.booleanValue()) : 0)) * 31;
        String str = this.startedBreakTimestamp;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }
}
