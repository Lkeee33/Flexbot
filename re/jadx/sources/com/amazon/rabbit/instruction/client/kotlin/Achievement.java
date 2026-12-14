package com.amazon.rabbit.instruction.client.kotlin;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Achievement.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0019\u001aB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0017\u001a\u00020\u0018H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/Achievement;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/Achievement$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/Achievement$Builder;)V", "badgeId", "", "getBadgeId", "()Ljava/lang/String;", "achievementStatus", "Lcom/amazon/rabbit/instruction/client/kotlin/Achievement$AchievementStatus;", "getAchievementStatus", "()Lcom/amazon/rabbit/instruction/client/kotlin/Achievement$AchievementStatus;", "statusChangeDateTime", "getStatusChangeDateTime", "progress", "Lcom/amazon/rabbit/instruction/client/kotlin/AchievementProgress;", "getProgress", "()Lcom/amazon/rabbit/instruction/client/kotlin/AchievementProgress;", "equals", "", "other", "hashCode", "", "AchievementStatus", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Achievement {
    private final AchievementStatus achievementStatus;
    private final String badgeId;
    private final AchievementProgress progress;
    private final String statusChangeDateTime;

    /* JADX INFO: compiled from: Achievement.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0000\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/Achievement$AchievementStatus;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/Object;)V", "getValue", "()Ljava/lang/Object;", "ENABLED", "IN_PROGRESS", "COMPLETED", "EXPIRED", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum AchievementStatus {
        ENABLED("ENABLED"),
        IN_PROGRESS("IN_PROGRESS"),
        COMPLETED("COMPLETED"),
        EXPIRED("EXPIRED");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final Object value;

        AchievementStatus(Object obj) {
            this.value = obj;
        }

        public static EnumEntries<AchievementStatus> getEntries() {
            return $ENTRIES;
        }

        public final Object getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: Achievement.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0019\u001a\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001a\u001a\u00020\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010\u001b\u001a\u00020\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\u0011J\u0010\u0010\u001c\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u001d\u001a\u00020\u001eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\t¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/Achievement$Builder;", "", "<init>", "()V", "internalbadgeId", "", "getInternalbadgeId$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalbadgeId$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalachievementStatus", "Lcom/amazon/rabbit/instruction/client/kotlin/Achievement$AchievementStatus;", "getInternalachievementStatus$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/Achievement$AchievementStatus;", "setInternalachievementStatus$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/Achievement$AchievementStatus;)V", "internalprogress", "Lcom/amazon/rabbit/instruction/client/kotlin/AchievementProgress;", "getInternalprogress$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/AchievementProgress;", "setInternalprogress$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/AchievementProgress;)V", "internalstatusChangeDateTime", "getInternalstatusChangeDateTime$RabbitInstructionServiceClient_Kotlin_release", "setInternalstatusChangeDateTime$RabbitInstructionServiceClient_Kotlin_release", "badgeId", "achievementStatus", "progress", "statusChangeDateTime", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/Achievement;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private AchievementStatus internalachievementStatus;
        private String internalbadgeId;
        private AchievementProgress internalprogress;
        private String internalstatusChangeDateTime;

        public final Builder achievementStatus(AchievementStatus achievementStatus) {
            this.internalachievementStatus = achievementStatus;
            return this;
        }

        public final Builder badgeId(String badgeId) {
            this.internalbadgeId = badgeId;
            return this;
        }

        public final Achievement build() {
            return new Achievement(this, null);
        }

        /* JADX INFO: renamed from: getInternalachievementStatus$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final AchievementStatus getInternalachievementStatus() {
            return this.internalachievementStatus;
        }

        /* JADX INFO: renamed from: getInternalbadgeId$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalbadgeId() {
            return this.internalbadgeId;
        }

        /* JADX INFO: renamed from: getInternalprogress$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final AchievementProgress getInternalprogress() {
            return this.internalprogress;
        }

        /* JADX INFO: renamed from: getInternalstatusChangeDateTime$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalstatusChangeDateTime() {
            return this.internalstatusChangeDateTime;
        }

        public final Builder progress(AchievementProgress progress) {
            this.internalprogress = progress;
            return this;
        }

        public final void setInternalachievementStatus$RabbitInstructionServiceClient_Kotlin_release(AchievementStatus achievementStatus) {
            this.internalachievementStatus = achievementStatus;
        }

        public final void setInternalbadgeId$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalbadgeId = str;
        }

        public final void setInternalprogress$RabbitInstructionServiceClient_Kotlin_release(AchievementProgress achievementProgress) {
            this.internalprogress = achievementProgress;
        }

        public final void setInternalstatusChangeDateTime$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalstatusChangeDateTime = str;
        }

        public final Builder statusChangeDateTime(String statusChangeDateTime) {
            this.internalstatusChangeDateTime = statusChangeDateTime;
            return this;
        }
    }

    private Achievement(Builder builder) {
        String internalbadgeId = builder.getInternalbadgeId();
        Intrinsics.checkNotNull(internalbadgeId);
        this.badgeId = internalbadgeId;
        AchievementStatus internalachievementStatus = builder.getInternalachievementStatus();
        Intrinsics.checkNotNull(internalachievementStatus);
        this.achievementStatus = internalachievementStatus;
        String internalstatusChangeDateTime = builder.getInternalstatusChangeDateTime();
        Intrinsics.checkNotNull(internalstatusChangeDateTime);
        this.statusChangeDateTime = internalstatusChangeDateTime;
        this.progress = builder.getInternalprogress();
    }

    public /* synthetic */ Achievement(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, Achievement.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.Achievement");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((Achievement) other).hashCode()));
    }

    public final AchievementStatus getAchievementStatus() {
        return this.achievementStatus;
    }

    public final String getBadgeId() {
        return this.badgeId;
    }

    public final AchievementProgress getProgress() {
        return this.progress;
    }

    public final String getStatusChangeDateTime() {
        return this.statusChangeDateTime;
    }

    public int hashCode() {
        int iHashCode = (this.achievementStatus.hashCode() + (this.badgeId.hashCode() * 31)) * 31;
        AchievementProgress achievementProgress = this.progress;
        String string = achievementProgress != null ? achievementProgress.toString() : null;
        return this.statusChangeDateTime.hashCode() + ((iHashCode + (string != null ? string.hashCode() : 0)) * 31);
    }
}
