package com.amazon.rabbit.activityhub.objectives;

import com.amazon.rabbit.activityhub.achievements.model.AchievementStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ObjectiveStatus.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u0004"}, d2 = {"ObjectiveStatus", "Lcom/amazon/rabbit/activityhub/objectives/ObjectiveStatus;", "achievementStatus", "Lcom/amazon/rabbit/activityhub/achievements/model/AchievementStatus;", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ObjectiveStatusKt {

    /* JADX INFO: compiled from: ObjectiveStatus.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AchievementStatus.values().length];
            try {
                iArr[AchievementStatus.COMPLETED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AchievementStatus.IN_PROGRESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AchievementStatus.ENABLED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final ObjectiveStatus ObjectiveStatus(AchievementStatus achievementStatus) {
        Intrinsics.checkNotNullParameter(achievementStatus, "achievementStatus");
        int i2 = WhenMappings.$EnumSwitchMapping$0[achievementStatus.ordinal()];
        if (i2 == 1) {
            return ObjectiveStatus.COMPLETED;
        }
        if (i2 != 2) {
            return i2 != 3 ? ObjectiveStatus.NOT_STARTED : ObjectiveStatus.NOT_STARTED;
        }
        return ObjectiveStatus.IN_PROGRESS;
    }
}
