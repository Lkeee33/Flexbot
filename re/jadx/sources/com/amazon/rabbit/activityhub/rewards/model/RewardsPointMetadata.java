package com.amazon.rabbit.activityhub.rewards.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RewardsPointMetadata.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0010B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/model/RewardsPointMetadata;", "", "builder", "Lcom/amazon/rabbit/activityhub/rewards/model/RewardsPointMetadata$Builder;", "<init>", "(Lcom/amazon/rabbit/activityhub/rewards/model/RewardsPointMetadata$Builder;)V", "basePoints", "", "getBasePoints", "()J", "pointMultiplierInformation", "", "", "", "getPointMultiplierInformation", "()Ljava/util/Map;", "Builder", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RewardsPointMetadata {
    public static final int $stable = 8;
    private final long basePoints;
    private final Map<String, Double> pointMultiplierInformation;

    /* JADX INFO: compiled from: RewardsPointMetadata.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u001a\u0010\n\u001a\u00020\u00002\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bJ\u0006\u0010\u0012\u001a\u00020\u0013R\u001a\u0010\u0004\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR&\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bX\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/model/RewardsPointMetadata$Builder;", "", "<init>", "()V", "basePoints", "", "getBasePoints$FlexDriverPerformanceActivityHub_Kotlin_release", "()J", "setBasePoints$FlexDriverPerformanceActivityHub_Kotlin_release", "(J)V", "pointMultiplierInformation", "", "", "", "getPointMultiplierInformation$FlexDriverPerformanceActivityHub_Kotlin_release", "()Ljava/util/Map;", "setPointMultiplierInformation$FlexDriverPerformanceActivityHub_Kotlin_release", "(Ljava/util/Map;)V", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/activityhub/rewards/model/RewardsPointMetadata;", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        public static final int $stable = 8;
        private long basePoints;
        public Map<String, Double> pointMultiplierInformation;

        public final Builder basePoints(long basePoints) {
            this.basePoints = basePoints;
            return this;
        }

        public final RewardsPointMetadata build() {
            return new RewardsPointMetadata(this, null);
        }

        /* JADX INFO: renamed from: getBasePoints$FlexDriverPerformanceActivityHub_Kotlin_release, reason: from getter */
        public final long getBasePoints() {
            return this.basePoints;
        }

        public final Map<String, Double> getPointMultiplierInformation$FlexDriverPerformanceActivityHub_Kotlin_release() {
            Map<String, Double> map = this.pointMultiplierInformation;
            if (map != null) {
                return map;
            }
            Intrinsics.throwUninitializedPropertyAccessException("pointMultiplierInformation");
            return null;
        }

        public final Builder pointMultiplierInformation(Map<String, Double> pointMultiplierInformation) {
            Intrinsics.checkNotNullParameter(pointMultiplierInformation, "pointMultiplierInformation");
            setPointMultiplierInformation$FlexDriverPerformanceActivityHub_Kotlin_release(pointMultiplierInformation);
            return this;
        }

        public final void setBasePoints$FlexDriverPerformanceActivityHub_Kotlin_release(long j2) {
            this.basePoints = j2;
        }

        public final void setPointMultiplierInformation$FlexDriverPerformanceActivityHub_Kotlin_release(Map<String, Double> map) {
            Intrinsics.checkNotNullParameter(map, "<set-?>");
            this.pointMultiplierInformation = map;
        }
    }

    private RewardsPointMetadata(Builder builder) {
        this.basePoints = builder.getBasePoints();
        this.pointMultiplierInformation = builder.getPointMultiplierInformation$FlexDriverPerformanceActivityHub_Kotlin_release();
    }

    public /* synthetic */ RewardsPointMetadata(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public final long getBasePoints() {
        return this.basePoints;
    }

    public final Map<String, Double> getPointMultiplierInformation() {
        return this.pointMultiplierInformation;
    }
}
