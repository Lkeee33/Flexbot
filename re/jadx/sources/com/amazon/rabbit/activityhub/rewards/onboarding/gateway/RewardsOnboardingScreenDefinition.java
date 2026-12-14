package com.amazon.rabbit.activityhub.rewards.onboarding.gateway;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.activityhub.resources.StringKey;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RewardsOnboardingGateway.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/onboarding/gateway/RewardsOnboardingScreenDefinition;", "", "titleTextId", "Lcom/amazon/rabbit/activityhub/resources/StringKey;", "bodyTextId", "imageDrawableId", "", "<init>", "(Lcom/amazon/rabbit/activityhub/resources/StringKey;Lcom/amazon/rabbit/activityhub/resources/StringKey;I)V", "getTitleTextId", "()Lcom/amazon/rabbit/activityhub/resources/StringKey;", "getBodyTextId", "getImageDrawableId", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RewardsOnboardingScreenDefinition {
    public static final int $stable = 0;
    private final StringKey bodyTextId;
    private final int imageDrawableId;
    private final StringKey titleTextId;

    public RewardsOnboardingScreenDefinition(StringKey titleTextId, StringKey bodyTextId, int i2) {
        Intrinsics.checkNotNullParameter(titleTextId, "titleTextId");
        Intrinsics.checkNotNullParameter(bodyTextId, "bodyTextId");
        this.titleTextId = titleTextId;
        this.bodyTextId = bodyTextId;
        this.imageDrawableId = i2;
    }

    public static /* synthetic */ RewardsOnboardingScreenDefinition copy$default(RewardsOnboardingScreenDefinition rewardsOnboardingScreenDefinition, StringKey stringKey, StringKey stringKey2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            stringKey = rewardsOnboardingScreenDefinition.titleTextId;
        }
        if ((i3 & 2) != 0) {
            stringKey2 = rewardsOnboardingScreenDefinition.bodyTextId;
        }
        if ((i3 & 4) != 0) {
            i2 = rewardsOnboardingScreenDefinition.imageDrawableId;
        }
        return rewardsOnboardingScreenDefinition.copy(stringKey, stringKey2, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final StringKey getTitleTextId() {
        return this.titleTextId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final StringKey getBodyTextId() {
        return this.bodyTextId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getImageDrawableId() {
        return this.imageDrawableId;
    }

    public final RewardsOnboardingScreenDefinition copy(StringKey titleTextId, StringKey bodyTextId, int imageDrawableId) {
        Intrinsics.checkNotNullParameter(titleTextId, "titleTextId");
        Intrinsics.checkNotNullParameter(bodyTextId, "bodyTextId");
        return new RewardsOnboardingScreenDefinition(titleTextId, bodyTextId, imageDrawableId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RewardsOnboardingScreenDefinition)) {
            return false;
        }
        RewardsOnboardingScreenDefinition rewardsOnboardingScreenDefinition = (RewardsOnboardingScreenDefinition) other;
        return this.titleTextId == rewardsOnboardingScreenDefinition.titleTextId && this.bodyTextId == rewardsOnboardingScreenDefinition.bodyTextId && this.imageDrawableId == rewardsOnboardingScreenDefinition.imageDrawableId;
    }

    public final StringKey getBodyTextId() {
        return this.bodyTextId;
    }

    public final int getImageDrawableId() {
        return this.imageDrawableId;
    }

    public final StringKey getTitleTextId() {
        return this.titleTextId;
    }

    public int hashCode() {
        return Integer.hashCode(this.imageDrawableId) + ((this.bodyTextId.hashCode() + (this.titleTextId.hashCode() * 31)) * 31);
    }

    public String toString() {
        StringKey stringKey = this.titleTextId;
        StringKey stringKey2 = this.bodyTextId;
        int i2 = this.imageDrawableId;
        StringBuilder sb = new StringBuilder("RewardsOnboardingScreenDefinition(titleTextId=");
        sb.append(stringKey);
        sb.append(", bodyTextId=");
        sb.append(stringKey2);
        sb.append(", imageDrawableId=");
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, i2, sb);
    }
}
