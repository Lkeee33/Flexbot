package com.amazon.flex.scheduling.options.preferredscheduling.data.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: OfferPreferencesUXEventMetric.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/scheduling/options/preferredscheduling/data/model/OfferPreferencesUXEventMetric;", "", "attribute", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getAttribute", "()Ljava/lang/String;", "SAVE_PREFERENCES", "CREATE_PREFERRED_BLOCK", "STATION_ATTRIBUTE", "DAY_AND_TIME_ATTRIBUTE", "STATION_TAB", "DAY_AND_TIME_TAB", "NAVIGATE_TO_OFFERS", "NAVIGATE_TO_ACTIVITY_HUB", "Companion", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum OfferPreferencesUXEventMetric {
    SAVE_PREFERENCES("save_preferences"),
    CREATE_PREFERRED_BLOCK("create_preferred_block"),
    STATION_ATTRIBUTE("station_attribute"),
    DAY_AND_TIME_ATTRIBUTE("day_and_time_attribute"),
    STATION_TAB("station_tab"),
    DAY_AND_TIME_TAB("day_and_time_tab"),
    NAVIGATE_TO_OFFERS("SchedulingOfferScreenFlow"),
    NAVIGATE_TO_ACTIVITY_HUB("GamificationStandingScreenFlow");

    public static final String FEATURE_ATTRIBUTE = "OfferPreferences";
    private final String attribute;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    OfferPreferencesUXEventMetric(String str) {
        this.attribute = str;
    }

    public static EnumEntries<OfferPreferencesUXEventMetric> getEntries() {
        return $ENTRIES;
    }

    public final String getAttribute() {
        return this.attribute;
    }
}
