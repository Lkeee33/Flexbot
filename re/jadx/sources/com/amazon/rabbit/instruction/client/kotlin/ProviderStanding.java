package com.amazon.rabbit.instruction.client.kotlin;

import a.F$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.transportstops.model.StopRiskStatus;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProviderStanding.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0003\u001c\u001d\u001eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u001b\u001a\u00020\u0011H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/ProviderStanding;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/ProviderStanding$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/ProviderStanding$Builder;)V", "lastUpdatedTimestamp", "", "getLastUpdatedTimestamp", "()Ljava/lang/String;", "standingName", "getStandingName", "standingBucket", "Lcom/amazon/rabbit/instruction/client/kotlin/ProviderStanding$StandingBucket;", "getStandingBucket", "()Lcom/amazon/rabbit/instruction/client/kotlin/ProviderStanding$StandingBucket;", "standingPosition", "", "getStandingPosition", "()I", "nextStandingBucket", "Lcom/amazon/rabbit/instruction/client/kotlin/ProviderStanding$NextStandingBucket;", "getNextStandingBucket", "()Lcom/amazon/rabbit/instruction/client/kotlin/ProviderStanding$NextStandingBucket;", "equals", "", "other", "hashCode", "StandingBucket", "NextStandingBucket", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ProviderStanding {
    private final String lastUpdatedTimestamp;
    private final NextStandingBucket nextStandingBucket;
    private final StandingBucket standingBucket;
    private final String standingName;
    private final int standingPosition;

    /* JADX INFO: compiled from: ProviderStanding.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010 \u001a\u00020\u00002\b\u0010 \u001a\u0004\u0018\u00010\u0005J\u0010\u0010!\u001a\u00020\u00002\b\u0010!\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\"\u001a\u00020\u00002\b\u0010\"\u001a\u0004\u0018\u00010\u000eJ\u0015\u0010#\u001a\u00020\u00002\b\u0010#\u001a\u0004\u0018\u00010\u0014¢\u0006\u0002\u0010$J\u0010\u0010%\u001a\u00020\u00002\b\u0010%\u001a\u0004\u0018\u00010\u001bJ\u0006\u0010&\u001a\u00020'R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006("}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/ProviderStanding$Builder;", "", "<init>", "()V", "internallastUpdatedTimestamp", "", "getInternallastUpdatedTimestamp$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternallastUpdatedTimestamp$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalstandingName", "getInternalstandingName$RabbitInstructionServiceClient_Kotlin_release", "setInternalstandingName$RabbitInstructionServiceClient_Kotlin_release", "internalstandingBucket", "Lcom/amazon/rabbit/instruction/client/kotlin/ProviderStanding$StandingBucket;", "getInternalstandingBucket$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/ProviderStanding$StandingBucket;", "setInternalstandingBucket$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/ProviderStanding$StandingBucket;)V", "internalstandingPosition", "", "getInternalstandingPosition$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Integer;", "setInternalstandingPosition$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "internalnextStandingBucket", "Lcom/amazon/rabbit/instruction/client/kotlin/ProviderStanding$NextStandingBucket;", "getInternalnextStandingBucket$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/ProviderStanding$NextStandingBucket;", "setInternalnextStandingBucket$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/ProviderStanding$NextStandingBucket;)V", "lastUpdatedTimestamp", "standingName", "standingBucket", "standingPosition", "(Ljava/lang/Integer;)Lcom/amazon/rabbit/instruction/client/kotlin/ProviderStanding$Builder;", "nextStandingBucket", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/ProviderStanding;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internallastUpdatedTimestamp;
        private NextStandingBucket internalnextStandingBucket;
        private StandingBucket internalstandingBucket;
        private String internalstandingName;
        private Integer internalstandingPosition;

        public final ProviderStanding build() {
            return new ProviderStanding(this, null);
        }

        /* JADX INFO: renamed from: getInternallastUpdatedTimestamp$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternallastUpdatedTimestamp() {
            return this.internallastUpdatedTimestamp;
        }

        /* JADX INFO: renamed from: getInternalnextStandingBucket$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final NextStandingBucket getInternalnextStandingBucket() {
            return this.internalnextStandingBucket;
        }

        /* JADX INFO: renamed from: getInternalstandingBucket$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final StandingBucket getInternalstandingBucket() {
            return this.internalstandingBucket;
        }

        /* JADX INFO: renamed from: getInternalstandingName$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalstandingName() {
            return this.internalstandingName;
        }

        /* JADX INFO: renamed from: getInternalstandingPosition$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Integer getInternalstandingPosition() {
            return this.internalstandingPosition;
        }

        public final Builder lastUpdatedTimestamp(String lastUpdatedTimestamp) {
            this.internallastUpdatedTimestamp = lastUpdatedTimestamp;
            return this;
        }

        public final Builder nextStandingBucket(NextStandingBucket nextStandingBucket) {
            this.internalnextStandingBucket = nextStandingBucket;
            return this;
        }

        public final void setInternallastUpdatedTimestamp$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internallastUpdatedTimestamp = str;
        }

        public final void setInternalnextStandingBucket$RabbitInstructionServiceClient_Kotlin_release(NextStandingBucket nextStandingBucket) {
            this.internalnextStandingBucket = nextStandingBucket;
        }

        public final void setInternalstandingBucket$RabbitInstructionServiceClient_Kotlin_release(StandingBucket standingBucket) {
            this.internalstandingBucket = standingBucket;
        }

        public final void setInternalstandingName$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalstandingName = str;
        }

        public final void setInternalstandingPosition$RabbitInstructionServiceClient_Kotlin_release(Integer num) {
            this.internalstandingPosition = num;
        }

        public final Builder standingBucket(StandingBucket standingBucket) {
            this.internalstandingBucket = standingBucket;
            return this;
        }

        public final Builder standingName(String standingName) {
            this.internalstandingName = standingName;
            return this;
        }

        public final Builder standingPosition(Integer standingPosition) {
            this.internalstandingPosition = standingPosition;
            return this;
        }
    }

    /* JADX INFO: compiled from: ProviderStanding.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0000\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/ProviderStanding$NextStandingBucket;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/Object;)V", "getValue", "()Ljava/lang/Object;", "NOT_AVAILABLE", StopRiskStatus.AT_RISK, "GOOD", "GREAT", "FANTASTIC", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum NextStandingBucket {
        NOT_AVAILABLE("NOT_AVAILABLE"),
        AT_RISK(StopRiskStatus.AT_RISK),
        GOOD("GOOD"),
        GREAT("GREAT"),
        FANTASTIC("FANTASTIC");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final Object value;

        NextStandingBucket(Object obj) {
            this.value = obj;
        }

        public static EnumEntries<NextStandingBucket> getEntries() {
            return $ENTRIES;
        }

        public final Object getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: ProviderStanding.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0000\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/ProviderStanding$StandingBucket;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/Object;)V", "getValue", "()Ljava/lang/Object;", "NOT_AVAILABLE", StopRiskStatus.AT_RISK, "GOOD", "GREAT", "FANTASTIC", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum StandingBucket {
        NOT_AVAILABLE("NOT_AVAILABLE"),
        AT_RISK(StopRiskStatus.AT_RISK),
        GOOD("GOOD"),
        GREAT("GREAT"),
        FANTASTIC("FANTASTIC");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final Object value;

        StandingBucket(Object obj) {
            this.value = obj;
        }

        public static EnumEntries<StandingBucket> getEntries() {
            return $ENTRIES;
        }

        public final Object getValue() {
            return this.value;
        }
    }

    private ProviderStanding(Builder builder) {
        String internallastUpdatedTimestamp = builder.getInternallastUpdatedTimestamp();
        Intrinsics.checkNotNull(internallastUpdatedTimestamp);
        this.lastUpdatedTimestamp = internallastUpdatedTimestamp;
        String internalstandingName = builder.getInternalstandingName();
        Intrinsics.checkNotNull(internalstandingName);
        this.standingName = internalstandingName;
        StandingBucket internalstandingBucket = builder.getInternalstandingBucket();
        Intrinsics.checkNotNull(internalstandingBucket);
        this.standingBucket = internalstandingBucket;
        Integer internalstandingPosition = builder.getInternalstandingPosition();
        Intrinsics.checkNotNull(internalstandingPosition);
        this.standingPosition = internalstandingPosition.intValue();
        this.nextStandingBucket = builder.getInternalnextStandingBucket();
    }

    public /* synthetic */ ProviderStanding(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, ProviderStanding.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.ProviderStanding");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((ProviderStanding) other).hashCode()));
    }

    public final String getLastUpdatedTimestamp() {
        return this.lastUpdatedTimestamp;
    }

    public final NextStandingBucket getNextStandingBucket() {
        return this.nextStandingBucket;
    }

    public final StandingBucket getStandingBucket() {
        return this.standingBucket;
    }

    public final String getStandingName() {
        return this.standingName;
    }

    public final int getStandingPosition() {
        return this.standingPosition;
    }

    public int hashCode() {
        int iM = F$$ExternalSyntheticOutline0.m(this.standingPosition, (this.standingBucket.hashCode() + c$$ExternalSyntheticOutline0.m(this.lastUpdatedTimestamp.hashCode() * 31, 31, this.standingName)) * 31, 31);
        NextStandingBucket nextStandingBucket = this.nextStandingBucket;
        return iM + (nextStandingBucket != null ? nextStandingBucket.hashCode() : 0);
    }
}
