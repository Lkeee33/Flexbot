package com.amazon.rabbit.instruction.client.kotlin;

import a.F$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline1;
import a.c$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.amazon.rabbit.android.data.safety.telematics.alert.telemetryalertpayload.TelemetryAlertPayloadKey;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Promotion.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u001eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u001d\u001a\u00020\u000fH\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\t¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/Promotion;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/Promotion$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/Promotion$Builder;)V", "promotionId", "", "getPromotionId", "()Ljava/lang/String;", TelemetryAlertPayloadKey.START_TIMESTAMP, "getStartTimestamp", "endTimestamp", "getEndTimestamp", "progress", "", "getProgress", "()I", TypedValues.AttributesType.S_TARGET, "getTarget", "rewardAmount", "", "getRewardAmount", "()J", "lastUpdatedTimestamp", "getLastUpdatedTimestamp", "equals", "", "other", "hashCode", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Promotion {
    private final String endTimestamp;
    private final String lastUpdatedTimestamp;
    private final int progress;
    private final String promotionId;
    private final long rewardAmount;
    private final String startTimestamp;
    private final int target;

    /* JADX INFO: compiled from: Promotion.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010$\u001a\u00020\u00002\b\u0010$\u001a\u0004\u0018\u00010\u0005J\u0010\u0010%\u001a\u00020\u00002\b\u0010%\u001a\u0004\u0018\u00010\u0005J\u0010\u0010&\u001a\u00020\u00002\b\u0010&\u001a\u0004\u0018\u00010\u0005J\u0015\u0010'\u001a\u00020\u00002\b\u0010'\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010(J\u0015\u0010)\u001a\u00020\u00002\b\u0010)\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010(J\u0015\u0010*\u001a\u00020\u00002\b\u0010*\u001a\u0004\u0018\u00010\u001b¢\u0006\u0002\u0010+J\u0010\u0010,\u001a\u00020\u00002\b\u0010,\u001a\u0004\u0018\u00010\u0005J\u0006\u0010-\u001a\u00020.R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u0011X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015R\u001e\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0080\u000e¢\u0006\u0010\n\u0002\u0010 \u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010!\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0007\"\u0004\b#\u0010\t¨\u0006/"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/Promotion$Builder;", "", "<init>", "()V", "internalpromotionId", "", "getInternalpromotionId$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalpromotionId$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalstartTimestamp", "getInternalstartTimestamp$RabbitInstructionServiceClient_Kotlin_release", "setInternalstartTimestamp$RabbitInstructionServiceClient_Kotlin_release", "internalendTimestamp", "getInternalendTimestamp$RabbitInstructionServiceClient_Kotlin_release", "setInternalendTimestamp$RabbitInstructionServiceClient_Kotlin_release", "internalprogress", "", "getInternalprogress$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Integer;", "setInternalprogress$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "internaltarget", "getInternaltarget$RabbitInstructionServiceClient_Kotlin_release", "setInternaltarget$RabbitInstructionServiceClient_Kotlin_release", "internalrewardAmount", "", "getInternalrewardAmount$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Long;", "setInternalrewardAmount$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "internallastUpdatedTimestamp", "getInternallastUpdatedTimestamp$RabbitInstructionServiceClient_Kotlin_release", "setInternallastUpdatedTimestamp$RabbitInstructionServiceClient_Kotlin_release", "promotionId", TelemetryAlertPayloadKey.START_TIMESTAMP, "endTimestamp", "progress", "(Ljava/lang/Integer;)Lcom/amazon/rabbit/instruction/client/kotlin/Promotion$Builder;", TypedValues.AttributesType.S_TARGET, "rewardAmount", "(Ljava/lang/Long;)Lcom/amazon/rabbit/instruction/client/kotlin/Promotion$Builder;", "lastUpdatedTimestamp", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/Promotion;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internalendTimestamp;
        private String internallastUpdatedTimestamp;
        private Integer internalprogress;
        private String internalpromotionId;
        private Long internalrewardAmount;
        private String internalstartTimestamp;
        private Integer internaltarget;

        public final Promotion build() {
            return new Promotion(this, null);
        }

        public final Builder endTimestamp(String endTimestamp) {
            this.internalendTimestamp = endTimestamp;
            return this;
        }

        /* JADX INFO: renamed from: getInternalendTimestamp$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalendTimestamp() {
            return this.internalendTimestamp;
        }

        /* JADX INFO: renamed from: getInternallastUpdatedTimestamp$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternallastUpdatedTimestamp() {
            return this.internallastUpdatedTimestamp;
        }

        /* JADX INFO: renamed from: getInternalprogress$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Integer getInternalprogress() {
            return this.internalprogress;
        }

        /* JADX INFO: renamed from: getInternalpromotionId$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalpromotionId() {
            return this.internalpromotionId;
        }

        /* JADX INFO: renamed from: getInternalrewardAmount$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Long getInternalrewardAmount() {
            return this.internalrewardAmount;
        }

        /* JADX INFO: renamed from: getInternalstartTimestamp$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalstartTimestamp() {
            return this.internalstartTimestamp;
        }

        /* JADX INFO: renamed from: getInternaltarget$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Integer getInternaltarget() {
            return this.internaltarget;
        }

        public final Builder lastUpdatedTimestamp(String lastUpdatedTimestamp) {
            this.internallastUpdatedTimestamp = lastUpdatedTimestamp;
            return this;
        }

        public final Builder progress(Integer progress) {
            this.internalprogress = progress;
            return this;
        }

        public final Builder promotionId(String promotionId) {
            this.internalpromotionId = promotionId;
            return this;
        }

        public final Builder rewardAmount(Long rewardAmount) {
            this.internalrewardAmount = rewardAmount;
            return this;
        }

        public final void setInternalendTimestamp$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalendTimestamp = str;
        }

        public final void setInternallastUpdatedTimestamp$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internallastUpdatedTimestamp = str;
        }

        public final void setInternalprogress$RabbitInstructionServiceClient_Kotlin_release(Integer num) {
            this.internalprogress = num;
        }

        public final void setInternalpromotionId$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalpromotionId = str;
        }

        public final void setInternalrewardAmount$RabbitInstructionServiceClient_Kotlin_release(Long l2) {
            this.internalrewardAmount = l2;
        }

        public final void setInternalstartTimestamp$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalstartTimestamp = str;
        }

        public final void setInternaltarget$RabbitInstructionServiceClient_Kotlin_release(Integer num) {
            this.internaltarget = num;
        }

        public final Builder startTimestamp(String startTimestamp) {
            this.internalstartTimestamp = startTimestamp;
            return this;
        }

        public final Builder target(Integer target) {
            this.internaltarget = target;
            return this;
        }
    }

    private Promotion(Builder builder) {
        String internalpromotionId = builder.getInternalpromotionId();
        Intrinsics.checkNotNull(internalpromotionId);
        this.promotionId = internalpromotionId;
        String internalstartTimestamp = builder.getInternalstartTimestamp();
        Intrinsics.checkNotNull(internalstartTimestamp);
        this.startTimestamp = internalstartTimestamp;
        String internalendTimestamp = builder.getInternalendTimestamp();
        Intrinsics.checkNotNull(internalendTimestamp);
        this.endTimestamp = internalendTimestamp;
        Integer internalprogress = builder.getInternalprogress();
        Intrinsics.checkNotNull(internalprogress);
        this.progress = internalprogress.intValue();
        Integer internaltarget = builder.getInternaltarget();
        Intrinsics.checkNotNull(internaltarget);
        this.target = internaltarget.intValue();
        Long internalrewardAmount = builder.getInternalrewardAmount();
        Intrinsics.checkNotNull(internalrewardAmount);
        this.rewardAmount = internalrewardAmount.longValue();
        String internallastUpdatedTimestamp = builder.getInternallastUpdatedTimestamp();
        Intrinsics.checkNotNull(internallastUpdatedTimestamp);
        this.lastUpdatedTimestamp = internallastUpdatedTimestamp;
    }

    public /* synthetic */ Promotion(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, Promotion.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.Promotion");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((Promotion) other).hashCode()));
    }

    public final String getEndTimestamp() {
        return this.endTimestamp;
    }

    public final String getLastUpdatedTimestamp() {
        return this.lastUpdatedTimestamp;
    }

    public final int getProgress() {
        return this.progress;
    }

    public final String getPromotionId() {
        return this.promotionId;
    }

    public final long getRewardAmount() {
        return this.rewardAmount;
    }

    public final String getStartTimestamp() {
        return this.startTimestamp;
    }

    public final int getTarget() {
        return this.target;
    }

    public int hashCode() {
        return this.lastUpdatedTimestamp.hashCode() + F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline0.m(this.target, F$$ExternalSyntheticOutline0.m(this.progress, c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.promotionId.hashCode() * 31, 31, this.startTimestamp), 31, this.endTimestamp), 31), 31), 31, this.rewardAmount);
    }
}
