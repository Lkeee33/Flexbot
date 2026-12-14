package com.amazon.rabbit.instruction.client.kotlin;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RewardsPointMetadata.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0015B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0013\u001a\u00020\u0014H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/RewardsPointMetadata;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/RewardsPointMetadata$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/RewardsPointMetadata$Builder;)V", "basePoints", "", "getBasePoints", "()J", "pointMultiplierInformation", "", "", "", "getPointMultiplierInformation", "()Ljava/util/Map;", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RewardsPointMetadata {
    private final long basePoints;
    private final Map<String, Double> pointMultiplierInformation;

    /* JADX INFO: compiled from: RewardsPointMetadata.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0013\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0014J\u001c\u0010\u0015\u001a\u00020\u00002\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\fJ\u0006\u0010\u0016\u001a\u00020\u0017R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR(\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/RewardsPointMetadata$Builder;", "", "<init>", "()V", "internalbasePoints", "", "getInternalbasePoints$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Long;", "setInternalbasePoints$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "internalpointMultiplierInformation", "", "", "", "getInternalpointMultiplierInformation$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/util/Map;", "setInternalpointMultiplierInformation$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/util/Map;)V", "basePoints", "(Ljava/lang/Long;)Lcom/amazon/rabbit/instruction/client/kotlin/RewardsPointMetadata$Builder;", "pointMultiplierInformation", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/RewardsPointMetadata;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private Long internalbasePoints;
        private Map<String, Double> internalpointMultiplierInformation;

        public final Builder basePoints(Long basePoints) {
            this.internalbasePoints = basePoints;
            return this;
        }

        public final RewardsPointMetadata build() {
            return new RewardsPointMetadata(this, null);
        }

        /* JADX INFO: renamed from: getInternalbasePoints$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Long getInternalbasePoints() {
            return this.internalbasePoints;
        }

        public final Map<String, Double> getInternalpointMultiplierInformation$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalpointMultiplierInformation;
        }

        public final Builder pointMultiplierInformation(Map<String, Double> pointMultiplierInformation) {
            this.internalpointMultiplierInformation = pointMultiplierInformation;
            return this;
        }

        public final void setInternalbasePoints$RabbitInstructionServiceClient_Kotlin_release(Long l2) {
            this.internalbasePoints = l2;
        }

        public final void setInternalpointMultiplierInformation$RabbitInstructionServiceClient_Kotlin_release(Map<String, Double> map) {
            this.internalpointMultiplierInformation = map;
        }
    }

    private RewardsPointMetadata(Builder builder) {
        Long internalbasePoints = builder.getInternalbasePoints();
        Intrinsics.checkNotNull(internalbasePoints);
        this.basePoints = internalbasePoints.longValue();
        Map<String, Double> internalpointMultiplierInformation$RabbitInstructionServiceClient_Kotlin_release = builder.getInternalpointMultiplierInformation$RabbitInstructionServiceClient_Kotlin_release();
        Intrinsics.checkNotNull(internalpointMultiplierInformation$RabbitInstructionServiceClient_Kotlin_release);
        this.pointMultiplierInformation = internalpointMultiplierInformation$RabbitInstructionServiceClient_Kotlin_release;
    }

    public /* synthetic */ RewardsPointMetadata(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, RewardsPointMetadata.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.RewardsPointMetadata");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((RewardsPointMetadata) other).hashCode()));
    }

    public final long getBasePoints() {
        return this.basePoints;
    }

    public final Map<String, Double> getPointMultiplierInformation() {
        return this.pointMultiplierInformation;
    }

    public int hashCode() {
        return this.pointMultiplierInformation.hashCode() + (Long.hashCode(this.basePoints) * 31);
    }
}
