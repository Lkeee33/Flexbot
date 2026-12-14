package com.amazon.rabbit.androidPokedexLibrary.metric;

import com.amazon.rabbit.lapin.metric.Page;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: LearningPortalMetricEnums.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/metric/LpPage;", "Lcom/amazon/rabbit/lapin/metric/Page;", "", "<init>", "(Ljava/lang/String;I)V", "LP_ERROR", "HOME", "CATEGORY", "ARTICLE", "LEARNING_DETAILS", "STATE_MACHINE_LAUNCH", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum LpPage implements Page {
    LP_ERROR,
    HOME,
    CATEGORY,
    ARTICLE,
    LEARNING_DETAILS,
    STATE_MACHINE_LAUNCH;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<LpPage> getEntries() {
        return $ENTRIES;
    }

    @Override // com.amazon.rabbit.lapin.metric.Page
    public /* bridge */ /* synthetic */ String getName() {
        return name();
    }
}
