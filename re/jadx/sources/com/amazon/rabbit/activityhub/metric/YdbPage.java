package com.amazon.rabbit.activityhub.metric;

import com.amazon.rabbit.lapin.metric.Page;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: YdbMetricEnums.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0016\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/activityhub/metric/YdbPage;", "Lcom/amazon/rabbit/lapin/metric/Page;", "", "<init>", "(Ljava/lang/String;I)V", "YDB_ERROR", "LANDING_PAGE", "STANDINGS_DETAILS", "STANDINGS_DETAILS_V3", "LEARNING_RECOMMENDATION", "KEY_FACTOR_DETAILS", "CATEGORY_DETAILS", "CHALLENGES_LANDING", "CHALLENGES_V2_LANDING", "ACHIEVEMENT_DETAILS", "PROMOTION_DETAILS", "PROMOTION_V3_DETAILS", "REWARDS_DETAILS", "REWARDS_LEVEL_DETAILS", "COMPLIMENT_DETAILS", "FAQ", "COMPLIMENTS_LIST", "ACHIEVEMENTS_LIST", "STATE_MACHINE_LAUNCH", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum YdbPage implements Page {
    YDB_ERROR,
    LANDING_PAGE,
    STANDINGS_DETAILS,
    STANDINGS_DETAILS_V3,
    LEARNING_RECOMMENDATION,
    KEY_FACTOR_DETAILS,
    CATEGORY_DETAILS,
    CHALLENGES_LANDING,
    CHALLENGES_V2_LANDING,
    ACHIEVEMENT_DETAILS,
    PROMOTION_DETAILS,
    PROMOTION_V3_DETAILS,
    REWARDS_DETAILS,
    REWARDS_LEVEL_DETAILS,
    COMPLIMENT_DETAILS,
    FAQ,
    COMPLIMENTS_LIST,
    ACHIEVEMENTS_LIST,
    STATE_MACHINE_LAUNCH;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<YdbPage> getEntries() {
        return $ENTRIES;
    }

    @Override // com.amazon.rabbit.lapin.metric.Page
    public /* bridge */ /* synthetic */ String getName() {
        return name();
    }
}
