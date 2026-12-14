package com.amazon.rabbit.instruction.client.kotlin;

import a.F$$ExternalSyntheticOutline1;
import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DailyRewardsRow.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001*B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010&\u001a\u00020\u001b2\b\u0010'\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010(\u001a\u00020)H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u0011\u0010\u0010\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\tR\u0011\u0010\u0012\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\tR\u0011\u0010\u0014\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\tR\u0011\u0010\u0016\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\tR\u0011\u0010\u0018\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\tR\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\rR\u0013\u0010 \u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\rR\u0015\u0010\"\u001a\u0004\u0018\u00010\u001b¢\u0006\n\n\u0002\u0010%\u001a\u0004\b#\u0010$¨\u0006+"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/DailyRewardsRow;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/DailyRewardsRow$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/DailyRewardsRow$Builder;)V", "rowTimestamp", "", "getRowTimestamp", "()J", "rowTimestampISO", "", "getRowTimestampISO", "()Ljava/lang/String;", "blocksCompleted", "getBlocksCompleted", "totalBlockPointsEarned", "getTotalBlockPointsEarned", "deliveriesCompleted", "getDeliveriesCompleted", "totalDeliveryPointsEarned", "getTotalDeliveryPointsEarned", "basePointsEarned", "getBasePointsEarned", "multiplierPointsEarned", "getMultiplierPointsEarned", "rewardsTierChanged", "", "getRewardsTierChanged", "()Z", "driverStandingForDate", "getDriverStandingForDate", "rewardsTierEarned", "getRewardsTierEarned", "newEarningWindow", "getNewEarningWindow", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "equals", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DailyRewardsRow {
    private final long basePointsEarned;
    private final long blocksCompleted;
    private final long deliveriesCompleted;
    private final String driverStandingForDate;
    private final long multiplierPointsEarned;
    private final Boolean newEarningWindow;
    private final boolean rewardsTierChanged;
    private final String rewardsTierEarned;
    private final long rowTimestamp;
    private final String rowTimestampISO;
    private final long totalBlockPointsEarned;
    private final long totalDeliveryPointsEarned;

    /* JADX INFO: compiled from: DailyRewardsRow.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u00103\u001a\u00020\u00002\b\u00103\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u00104J\u0010\u00105\u001a\u00020\u00002\b\u00105\u001a\u0004\u0018\u00010\fJ\u0015\u00106\u001a\u00020\u00002\b\u00106\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u00104J\u0015\u00107\u001a\u00020\u00002\b\u00107\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u00104J\u0015\u00108\u001a\u00020\u00002\b\u00108\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u00104J\u0015\u00109\u001a\u00020\u00002\b\u00109\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u00104J\u0015\u0010:\u001a\u00020\u00002\b\u0010:\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u00104J\u0015\u0010;\u001a\u00020\u00002\b\u0010;\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u00104J\u0015\u0010<\u001a\u00020\u00002\b\u0010<\u001a\u0004\u0018\u00010$¢\u0006\u0002\u0010=J\u0010\u0010>\u001a\u00020\u00002\b\u0010>\u001a\u0004\u0018\u00010\fJ\u0010\u0010?\u001a\u00020\u00002\b\u0010?\u001a\u0004\u0018\u00010\fJ\u0015\u0010@\u001a\u00020\u00002\b\u0010@\u001a\u0004\u0018\u00010$¢\u0006\u0002\u0010=J\u0006\u0010A\u001a\u00020BR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0012\u0010\u0007\"\u0004\b\u0013\u0010\tR\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0015\u0010\u0007\"\u0004\b\u0016\u0010\tR\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0018\u0010\u0007\"\u0004\b\u0019\u0010\tR\u001e\u0010\u001a\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u001b\u0010\u0007\"\u0004\b\u001c\u0010\tR\u001e\u0010\u001d\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u001e\u0010\u0007\"\u0004\b\u001f\u0010\tR\u001e\u0010 \u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b!\u0010\u0007\"\u0004\b\"\u0010\tR\u001e\u0010#\u001a\u0004\u0018\u00010$X\u0080\u000e¢\u0006\u0010\n\u0002\u0010)\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001c\u0010*\u001a\u0004\u0018\u00010\fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u000e\"\u0004\b,\u0010\u0010R\u001c\u0010-\u001a\u0004\u0018\u00010\fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u000e\"\u0004\b/\u0010\u0010R\u001e\u00100\u001a\u0004\u0018\u00010$X\u0080\u000e¢\u0006\u0010\n\u0002\u0010)\u001a\u0004\b1\u0010&\"\u0004\b2\u0010(¨\u0006C"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/DailyRewardsRow$Builder;", "", "<init>", "()V", "internalrowTimestamp", "", "getInternalrowTimestamp$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Long;", "setInternalrowTimestamp$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "internalrowTimestampISO", "", "getInternalrowTimestampISO$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalrowTimestampISO$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalblocksCompleted", "getInternalblocksCompleted$RabbitInstructionServiceClient_Kotlin_release", "setInternalblocksCompleted$RabbitInstructionServiceClient_Kotlin_release", "internaltotalBlockPointsEarned", "getInternaltotalBlockPointsEarned$RabbitInstructionServiceClient_Kotlin_release", "setInternaltotalBlockPointsEarned$RabbitInstructionServiceClient_Kotlin_release", "internaldeliveriesCompleted", "getInternaldeliveriesCompleted$RabbitInstructionServiceClient_Kotlin_release", "setInternaldeliveriesCompleted$RabbitInstructionServiceClient_Kotlin_release", "internaltotalDeliveryPointsEarned", "getInternaltotalDeliveryPointsEarned$RabbitInstructionServiceClient_Kotlin_release", "setInternaltotalDeliveryPointsEarned$RabbitInstructionServiceClient_Kotlin_release", "internalbasePointsEarned", "getInternalbasePointsEarned$RabbitInstructionServiceClient_Kotlin_release", "setInternalbasePointsEarned$RabbitInstructionServiceClient_Kotlin_release", "internalmultiplierPointsEarned", "getInternalmultiplierPointsEarned$RabbitInstructionServiceClient_Kotlin_release", "setInternalmultiplierPointsEarned$RabbitInstructionServiceClient_Kotlin_release", "internalrewardsTierChanged", "", "getInternalrewardsTierChanged$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Boolean;", "setInternalrewardsTierChanged$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "internalrewardsTierEarned", "getInternalrewardsTierEarned$RabbitInstructionServiceClient_Kotlin_release", "setInternalrewardsTierEarned$RabbitInstructionServiceClient_Kotlin_release", "internaldriverStandingForDate", "getInternaldriverStandingForDate$RabbitInstructionServiceClient_Kotlin_release", "setInternaldriverStandingForDate$RabbitInstructionServiceClient_Kotlin_release", "internalnewEarningWindow", "getInternalnewEarningWindow$RabbitInstructionServiceClient_Kotlin_release", "setInternalnewEarningWindow$RabbitInstructionServiceClient_Kotlin_release", "rowTimestamp", "(Ljava/lang/Long;)Lcom/amazon/rabbit/instruction/client/kotlin/DailyRewardsRow$Builder;", "rowTimestampISO", "blocksCompleted", "totalBlockPointsEarned", "deliveriesCompleted", "totalDeliveryPointsEarned", "basePointsEarned", "multiplierPointsEarned", "rewardsTierChanged", "(Ljava/lang/Boolean;)Lcom/amazon/rabbit/instruction/client/kotlin/DailyRewardsRow$Builder;", "rewardsTierEarned", "driverStandingForDate", "newEarningWindow", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/DailyRewardsRow;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private Long internalbasePointsEarned;
        private Long internalblocksCompleted;
        private Long internaldeliveriesCompleted;
        private String internaldriverStandingForDate;
        private Long internalmultiplierPointsEarned;
        private Boolean internalnewEarningWindow;
        private Boolean internalrewardsTierChanged;
        private String internalrewardsTierEarned;
        private Long internalrowTimestamp;
        private String internalrowTimestampISO;
        private Long internaltotalBlockPointsEarned;
        private Long internaltotalDeliveryPointsEarned;

        public final Builder basePointsEarned(Long basePointsEarned) {
            this.internalbasePointsEarned = basePointsEarned;
            return this;
        }

        public final Builder blocksCompleted(Long blocksCompleted) {
            this.internalblocksCompleted = blocksCompleted;
            return this;
        }

        public final DailyRewardsRow build() {
            return new DailyRewardsRow(this, null);
        }

        public final Builder deliveriesCompleted(Long deliveriesCompleted) {
            this.internaldeliveriesCompleted = deliveriesCompleted;
            return this;
        }

        public final Builder driverStandingForDate(String driverStandingForDate) {
            this.internaldriverStandingForDate = driverStandingForDate;
            return this;
        }

        /* JADX INFO: renamed from: getInternalbasePointsEarned$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Long getInternalbasePointsEarned() {
            return this.internalbasePointsEarned;
        }

        /* JADX INFO: renamed from: getInternalblocksCompleted$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Long getInternalblocksCompleted() {
            return this.internalblocksCompleted;
        }

        /* JADX INFO: renamed from: getInternaldeliveriesCompleted$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Long getInternaldeliveriesCompleted() {
            return this.internaldeliveriesCompleted;
        }

        /* JADX INFO: renamed from: getInternaldriverStandingForDate$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaldriverStandingForDate() {
            return this.internaldriverStandingForDate;
        }

        /* JADX INFO: renamed from: getInternalmultiplierPointsEarned$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Long getInternalmultiplierPointsEarned() {
            return this.internalmultiplierPointsEarned;
        }

        /* JADX INFO: renamed from: getInternalnewEarningWindow$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalnewEarningWindow() {
            return this.internalnewEarningWindow;
        }

        /* JADX INFO: renamed from: getInternalrewardsTierChanged$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalrewardsTierChanged() {
            return this.internalrewardsTierChanged;
        }

        /* JADX INFO: renamed from: getInternalrewardsTierEarned$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalrewardsTierEarned() {
            return this.internalrewardsTierEarned;
        }

        /* JADX INFO: renamed from: getInternalrowTimestamp$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Long getInternalrowTimestamp() {
            return this.internalrowTimestamp;
        }

        /* JADX INFO: renamed from: getInternalrowTimestampISO$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalrowTimestampISO() {
            return this.internalrowTimestampISO;
        }

        /* JADX INFO: renamed from: getInternaltotalBlockPointsEarned$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Long getInternaltotalBlockPointsEarned() {
            return this.internaltotalBlockPointsEarned;
        }

        /* JADX INFO: renamed from: getInternaltotalDeliveryPointsEarned$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Long getInternaltotalDeliveryPointsEarned() {
            return this.internaltotalDeliveryPointsEarned;
        }

        public final Builder multiplierPointsEarned(Long multiplierPointsEarned) {
            this.internalmultiplierPointsEarned = multiplierPointsEarned;
            return this;
        }

        public final Builder newEarningWindow(Boolean newEarningWindow) {
            this.internalnewEarningWindow = newEarningWindow;
            return this;
        }

        public final Builder rewardsTierChanged(Boolean rewardsTierChanged) {
            this.internalrewardsTierChanged = rewardsTierChanged;
            return this;
        }

        public final Builder rewardsTierEarned(String rewardsTierEarned) {
            this.internalrewardsTierEarned = rewardsTierEarned;
            return this;
        }

        public final Builder rowTimestamp(Long rowTimestamp) {
            this.internalrowTimestamp = rowTimestamp;
            return this;
        }

        public final Builder rowTimestampISO(String rowTimestampISO) {
            this.internalrowTimestampISO = rowTimestampISO;
            return this;
        }

        public final void setInternalbasePointsEarned$RabbitInstructionServiceClient_Kotlin_release(Long l2) {
            this.internalbasePointsEarned = l2;
        }

        public final void setInternalblocksCompleted$RabbitInstructionServiceClient_Kotlin_release(Long l2) {
            this.internalblocksCompleted = l2;
        }

        public final void setInternaldeliveriesCompleted$RabbitInstructionServiceClient_Kotlin_release(Long l2) {
            this.internaldeliveriesCompleted = l2;
        }

        public final void setInternaldriverStandingForDate$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaldriverStandingForDate = str;
        }

        public final void setInternalmultiplierPointsEarned$RabbitInstructionServiceClient_Kotlin_release(Long l2) {
            this.internalmultiplierPointsEarned = l2;
        }

        public final void setInternalnewEarningWindow$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalnewEarningWindow = bool;
        }

        public final void setInternalrewardsTierChanged$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalrewardsTierChanged = bool;
        }

        public final void setInternalrewardsTierEarned$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalrewardsTierEarned = str;
        }

        public final void setInternalrowTimestamp$RabbitInstructionServiceClient_Kotlin_release(Long l2) {
            this.internalrowTimestamp = l2;
        }

        public final void setInternalrowTimestampISO$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalrowTimestampISO = str;
        }

        public final void setInternaltotalBlockPointsEarned$RabbitInstructionServiceClient_Kotlin_release(Long l2) {
            this.internaltotalBlockPointsEarned = l2;
        }

        public final void setInternaltotalDeliveryPointsEarned$RabbitInstructionServiceClient_Kotlin_release(Long l2) {
            this.internaltotalDeliveryPointsEarned = l2;
        }

        public final Builder totalBlockPointsEarned(Long totalBlockPointsEarned) {
            this.internaltotalBlockPointsEarned = totalBlockPointsEarned;
            return this;
        }

        public final Builder totalDeliveryPointsEarned(Long totalDeliveryPointsEarned) {
            this.internaltotalDeliveryPointsEarned = totalDeliveryPointsEarned;
            return this;
        }
    }

    private DailyRewardsRow(Builder builder) {
        Long internalrowTimestamp = builder.getInternalrowTimestamp();
        Intrinsics.checkNotNull(internalrowTimestamp);
        this.rowTimestamp = internalrowTimestamp.longValue();
        String internalrowTimestampISO = builder.getInternalrowTimestampISO();
        Intrinsics.checkNotNull(internalrowTimestampISO);
        this.rowTimestampISO = internalrowTimestampISO;
        Long internalblocksCompleted = builder.getInternalblocksCompleted();
        Intrinsics.checkNotNull(internalblocksCompleted);
        this.blocksCompleted = internalblocksCompleted.longValue();
        Long internaltotalBlockPointsEarned = builder.getInternaltotalBlockPointsEarned();
        Intrinsics.checkNotNull(internaltotalBlockPointsEarned);
        this.totalBlockPointsEarned = internaltotalBlockPointsEarned.longValue();
        Long internaldeliveriesCompleted = builder.getInternaldeliveriesCompleted();
        Intrinsics.checkNotNull(internaldeliveriesCompleted);
        this.deliveriesCompleted = internaldeliveriesCompleted.longValue();
        Long internaltotalDeliveryPointsEarned = builder.getInternaltotalDeliveryPointsEarned();
        Intrinsics.checkNotNull(internaltotalDeliveryPointsEarned);
        this.totalDeliveryPointsEarned = internaltotalDeliveryPointsEarned.longValue();
        Long internalbasePointsEarned = builder.getInternalbasePointsEarned();
        Intrinsics.checkNotNull(internalbasePointsEarned);
        this.basePointsEarned = internalbasePointsEarned.longValue();
        Long internalmultiplierPointsEarned = builder.getInternalmultiplierPointsEarned();
        Intrinsics.checkNotNull(internalmultiplierPointsEarned);
        this.multiplierPointsEarned = internalmultiplierPointsEarned.longValue();
        Boolean internalrewardsTierChanged = builder.getInternalrewardsTierChanged();
        Intrinsics.checkNotNull(internalrewardsTierChanged);
        this.rewardsTierChanged = internalrewardsTierChanged.booleanValue();
        String internaldriverStandingForDate = builder.getInternaldriverStandingForDate();
        Intrinsics.checkNotNull(internaldriverStandingForDate);
        this.driverStandingForDate = internaldriverStandingForDate;
        this.rewardsTierEarned = builder.getInternalrewardsTierEarned();
        this.newEarningWindow = builder.getInternalnewEarningWindow();
    }

    public /* synthetic */ DailyRewardsRow(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, DailyRewardsRow.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.DailyRewardsRow");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((DailyRewardsRow) other).hashCode()));
    }

    public final long getBasePointsEarned() {
        return this.basePointsEarned;
    }

    public final long getBlocksCompleted() {
        return this.blocksCompleted;
    }

    public final long getDeliveriesCompleted() {
        return this.deliveriesCompleted;
    }

    public final String getDriverStandingForDate() {
        return this.driverStandingForDate;
    }

    public final long getMultiplierPointsEarned() {
        return this.multiplierPointsEarned;
    }

    public final Boolean getNewEarningWindow() {
        return this.newEarningWindow;
    }

    public final boolean getRewardsTierChanged() {
        return this.rewardsTierChanged;
    }

    public final String getRewardsTierEarned() {
        return this.rewardsTierEarned;
    }

    public final long getRowTimestamp() {
        return this.rowTimestamp;
    }

    public final String getRowTimestampISO() {
        return this.rowTimestampISO;
    }

    public final long getTotalBlockPointsEarned() {
        return this.totalBlockPointsEarned;
    }

    public final long getTotalDeliveryPointsEarned() {
        return this.totalDeliveryPointsEarned;
    }

    public int hashCode() {
        int iM = J$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(c$$ExternalSyntheticOutline0.m(Long.hashCode(this.rowTimestamp) * 31, 31, this.rowTimestampISO), 31, this.blocksCompleted), 31, this.totalBlockPointsEarned), 31, this.deliveriesCompleted), 31, this.totalDeliveryPointsEarned), 31, this.basePointsEarned), 31, this.multiplierPointsEarned), 31, this.rewardsTierChanged);
        String str = this.rewardsTierEarned;
        int iM2 = c$$ExternalSyntheticOutline0.m((iM + (str != null ? str.hashCode() : 0)) * 31, 31, this.driverStandingForDate);
        Boolean bool = this.newEarningWindow;
        return iM2 + (bool != null ? Boolean.hashCode(bool.booleanValue()) : 0);
    }
}
