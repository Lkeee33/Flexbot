package com.amazon.rabbit.instruction.client.kotlin;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JoinTestFlight.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u001aB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0096\u0082\u0004J\n\u0010\u0018\u001a\u00020\u0019H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/JoinTestFlight;", "Lcom/amazon/rabbit/instruction/client/kotlin/InstructionTypeData;", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/JoinTestFlight$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/JoinTestFlight$Builder;)V", "inviteUrl", "", "getInviteUrl", "()Ljava/lang/String;", "displayWaitTimeInSeconds", "", "getDisplayWaitTimeInSeconds", "()Ljava/lang/Double;", "Ljava/lang/Double;", "displayMaximum", "", "getDisplayMaximum", "()Ljava/lang/Long;", "Ljava/lang/Long;", "equals", "", "other", "", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class JoinTestFlight extends InstructionTypeData {
    private final Long displayMaximum;
    private final Double displayWaitTimeInSeconds;
    private final String inviteUrl;

    /* JADX INFO: compiled from: JoinTestFlight.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0018\u001a\u00020\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005J\u0015\u0010\u0019\u001a\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010\u001cJ\u0006\u0010\u001d\u001a\u00020\u001eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/JoinTestFlight$Builder;", "", "<init>", "()V", "internalinviteUrl", "", "getInternalinviteUrl$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalinviteUrl$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internaldisplayWaitTimeInSeconds", "", "getInternaldisplayWaitTimeInSeconds$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Double;", "setInternaldisplayWaitTimeInSeconds$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "internaldisplayMaximum", "", "getInternaldisplayMaximum$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Long;", "setInternaldisplayMaximum$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "inviteUrl", "displayWaitTimeInSeconds", "(Ljava/lang/Double;)Lcom/amazon/rabbit/instruction/client/kotlin/JoinTestFlight$Builder;", "displayMaximum", "(Ljava/lang/Long;)Lcom/amazon/rabbit/instruction/client/kotlin/JoinTestFlight$Builder;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/JoinTestFlight;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private Long internaldisplayMaximum;
        private Double internaldisplayWaitTimeInSeconds;
        private String internalinviteUrl;

        public final JoinTestFlight build() {
            return new JoinTestFlight(this, null);
        }

        public final Builder displayMaximum(Long displayMaximum) {
            this.internaldisplayMaximum = displayMaximum;
            return this;
        }

        public final Builder displayWaitTimeInSeconds(Double displayWaitTimeInSeconds) {
            this.internaldisplayWaitTimeInSeconds = displayWaitTimeInSeconds;
            return this;
        }

        /* JADX INFO: renamed from: getInternaldisplayMaximum$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Long getInternaldisplayMaximum() {
            return this.internaldisplayMaximum;
        }

        /* JADX INFO: renamed from: getInternaldisplayWaitTimeInSeconds$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Double getInternaldisplayWaitTimeInSeconds() {
            return this.internaldisplayWaitTimeInSeconds;
        }

        /* JADX INFO: renamed from: getInternalinviteUrl$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalinviteUrl() {
            return this.internalinviteUrl;
        }

        public final Builder inviteUrl(String inviteUrl) {
            this.internalinviteUrl = inviteUrl;
            return this;
        }

        public final void setInternaldisplayMaximum$RabbitInstructionServiceClient_Kotlin_release(Long l2) {
            this.internaldisplayMaximum = l2;
        }

        public final void setInternaldisplayWaitTimeInSeconds$RabbitInstructionServiceClient_Kotlin_release(Double d2) {
            this.internaldisplayWaitTimeInSeconds = d2;
        }

        public final void setInternalinviteUrl$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalinviteUrl = str;
        }
    }

    private JoinTestFlight(Builder builder) {
        String internalinviteUrl = builder.getInternalinviteUrl();
        Intrinsics.checkNotNull(internalinviteUrl);
        this.inviteUrl = internalinviteUrl;
        this.displayWaitTimeInSeconds = builder.getInternaldisplayWaitTimeInSeconds();
        this.displayMaximum = builder.getInternaldisplayMaximum();
    }

    public /* synthetic */ JoinTestFlight(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, JoinTestFlight.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.JoinTestFlight");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((JoinTestFlight) other).hashCode()));
    }

    public final Long getDisplayMaximum() {
        return this.displayMaximum;
    }

    public final Double getDisplayWaitTimeInSeconds() {
        return this.displayWaitTimeInSeconds;
    }

    public final String getInviteUrl() {
        return this.inviteUrl;
    }

    public int hashCode() {
        int iHashCode = this.inviteUrl.hashCode() * 31;
        Double d2 = this.displayWaitTimeInSeconds;
        int iHashCode2 = (iHashCode + (d2 != null ? Double.hashCode(d2.doubleValue()) : 0)) * 31;
        Long l2 = this.displayMaximum;
        return iHashCode2 + (l2 != null ? Long.hashCode(l2.longValue()) : 0);
    }
}
