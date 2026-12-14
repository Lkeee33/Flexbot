package com.amazon.maps.visualnav.util;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: NavigationFooterUtil.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/maps/visualnav/util/NavFooterButtonStatus;", "", "visibility", "", "state", "clicked", "<init>", "(Ljava/lang/String;IZZZ)V", "SHOW_ACTIVE_UNCLICKED", "SHOW_ACTIVE_CLICKED", "SHOW_INACTIVE", "HIDE_NO_STATE", "VisualNavigationAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum NavFooterButtonStatus {
    SHOW_ACTIVE_UNCLICKED(true, true, false),
    SHOW_ACTIVE_CLICKED(true, true, true),
    SHOW_INACTIVE(true, false, false),
    HIDE_NO_STATE(false, false, false);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    NavFooterButtonStatus(boolean z2, boolean z3, boolean z4) {
    }

    public static EnumEntries<NavFooterButtonStatus> getEntries() {
        return $ENTRIES;
    }
}
