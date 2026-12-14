package com.amazon.rabbit.instruction.client.kotlin;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AchievementProgress.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u000f\u001a\u00020\u0010H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/AchievementProgress;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/AchievementProgress$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/AchievementProgress$Builder;)V", "progress", "", "getProgress", "()J", TypedValues.AttributesType.S_TARGET, "getTarget", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AchievementProgress {
    private final long progress;
    private final long target;

    /* JADX INFO: compiled from: AchievementProgress.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u000e\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000fJ\u0006\u0010\u0011\u001a\u00020\u0012R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/AchievementProgress$Builder;", "", "<init>", "()V", "internalprogress", "", "getInternalprogress$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Long;", "setInternalprogress$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "internaltarget", "getInternaltarget$RabbitInstructionServiceClient_Kotlin_release", "setInternaltarget$RabbitInstructionServiceClient_Kotlin_release", "progress", "(Ljava/lang/Long;)Lcom/amazon/rabbit/instruction/client/kotlin/AchievementProgress$Builder;", TypedValues.AttributesType.S_TARGET, JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/AchievementProgress;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private Long internalprogress;
        private Long internaltarget;

        public final AchievementProgress build() {
            return new AchievementProgress(this, null);
        }

        /* JADX INFO: renamed from: getInternalprogress$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Long getInternalprogress() {
            return this.internalprogress;
        }

        /* JADX INFO: renamed from: getInternaltarget$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Long getInternaltarget() {
            return this.internaltarget;
        }

        public final Builder progress(Long progress) {
            this.internalprogress = progress;
            return this;
        }

        public final void setInternalprogress$RabbitInstructionServiceClient_Kotlin_release(Long l2) {
            this.internalprogress = l2;
        }

        public final void setInternaltarget$RabbitInstructionServiceClient_Kotlin_release(Long l2) {
            this.internaltarget = l2;
        }

        public final Builder target(Long target) {
            this.internaltarget = target;
            return this;
        }
    }

    private AchievementProgress(Builder builder) {
        Long internalprogress = builder.getInternalprogress();
        Intrinsics.checkNotNull(internalprogress);
        this.progress = internalprogress.longValue();
        Long internaltarget = builder.getInternaltarget();
        Intrinsics.checkNotNull(internaltarget);
        this.target = internaltarget.longValue();
    }

    public /* synthetic */ AchievementProgress(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, AchievementProgress.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.AchievementProgress");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((AchievementProgress) other).hashCode()));
    }

    public final long getProgress() {
        return this.progress;
    }

    public final long getTarget() {
        return this.target;
    }

    public int hashCode() {
        return Long.hashCode(this.target) + (Long.hashCode(this.progress) * 31);
    }
}
