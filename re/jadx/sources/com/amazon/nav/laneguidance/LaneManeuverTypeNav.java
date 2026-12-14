package com.amazon.nav.laneguidance;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: LaneDetailsNav.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/nav/laneguidance/LaneManeuverTypeNav;", "", "<init>", "(Ljava/lang/String;I)V", "STRAIGHT", "LEFT", "HARD_LEFT", "SLIGHT_LEFT", "RIGHT", "HARD_RIGHT", "SLIGHT_RIGHT", "UTURN", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum LaneManeuverTypeNav {
    STRAIGHT,
    LEFT,
    HARD_LEFT,
    SLIGHT_LEFT,
    RIGHT,
    HARD_RIGHT,
    SLIGHT_RIGHT,
    UTURN;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<LaneManeuverTypeNav> getEntries() {
        return $ENTRIES;
    }
}
