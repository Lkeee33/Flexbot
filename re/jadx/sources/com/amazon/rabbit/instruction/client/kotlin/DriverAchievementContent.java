package com.amazon.rabbit.instruction.client.kotlin;

import com.amazon.rabbit.activityhub.network.ImageSections;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DriverAchievementContent.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0016B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0096\u0082\u0004J\n\u0010\u0014\u001a\u00020\u0015H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR%\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/DriverAchievementContent;", "Lcom/amazon/rabbit/instruction/client/kotlin/Content;", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/DriverAchievementContent$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/DriverAchievementContent$Builder;)V", "lastUpdatedTimestamp", "", "getLastUpdatedTimestamp", "()Ljava/lang/String;", ImageSections.ACHIEVEMENTS, "", "", "Lcom/amazon/rabbit/instruction/client/kotlin/Achievement;", "getAchievements", "()Ljava/util/Map;", "equals", "", "other", "", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DriverAchievementContent extends Content {
    private final Map<String, List<Achievement>> achievements;
    private final String lastUpdatedTimestamp;

    /* JADX INFO: compiled from: DriverAchievementContent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0012\u001a\u00020\u00002\u001a\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0018\u00010\u0005J\u0010\u0010\u0013\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006J\u0006\u0010\u0014\u001a\u00020\u0015R.\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/DriverAchievementContent$Builder;", "", "<init>", "()V", "internalachievements", "", "", "", "Lcom/amazon/rabbit/instruction/client/kotlin/Achievement;", "getInternalachievements$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/util/Map;", "setInternalachievements$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/util/Map;)V", "internallastUpdatedTimestamp", "getInternallastUpdatedTimestamp$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternallastUpdatedTimestamp$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", ImageSections.ACHIEVEMENTS, "lastUpdatedTimestamp", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/DriverAchievementContent;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private Map<String, ? extends List<Achievement>> internalachievements;
        private String internallastUpdatedTimestamp;

        public final Builder achievements(Map<String, ? extends List<Achievement>> achievements) {
            this.internalachievements = achievements;
            return this;
        }

        public final DriverAchievementContent build() {
            return new DriverAchievementContent(this, null);
        }

        public final Map<String, List<Achievement>> getInternalachievements$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalachievements;
        }

        /* JADX INFO: renamed from: getInternallastUpdatedTimestamp$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternallastUpdatedTimestamp() {
            return this.internallastUpdatedTimestamp;
        }

        public final Builder lastUpdatedTimestamp(String lastUpdatedTimestamp) {
            this.internallastUpdatedTimestamp = lastUpdatedTimestamp;
            return this;
        }

        public final void setInternalachievements$RabbitInstructionServiceClient_Kotlin_release(Map<String, ? extends List<Achievement>> map) {
            this.internalachievements = map;
        }

        public final void setInternallastUpdatedTimestamp$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internallastUpdatedTimestamp = str;
        }
    }

    private DriverAchievementContent(Builder builder) {
        String internallastUpdatedTimestamp = builder.getInternallastUpdatedTimestamp();
        Intrinsics.checkNotNull(internallastUpdatedTimestamp);
        this.lastUpdatedTimestamp = internallastUpdatedTimestamp;
        this.achievements = builder.getInternalachievements$RabbitInstructionServiceClient_Kotlin_release();
    }

    public /* synthetic */ DriverAchievementContent(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, DriverAchievementContent.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.DriverAchievementContent");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((DriverAchievementContent) other).hashCode()));
    }

    public final Map<String, List<Achievement>> getAchievements() {
        return this.achievements;
    }

    public final String getLastUpdatedTimestamp() {
        return this.lastUpdatedTimestamp;
    }

    public int hashCode() {
        Map<String, List<Achievement>> map = this.achievements;
        return this.lastUpdatedTimestamp.hashCode() + ((map != null ? map.hashCode() : 0) * 31);
    }
}
