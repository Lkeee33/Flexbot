package com.amazon.visualnav.internal.ui.util;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: NavigationFooterUtil.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/visualnav/internal/ui/util/NavFooterButtonStatus;", "", "visibility", "", "state", "<init>", "(Ljava/lang/String;IZZ)V", "SHOW_ACTIVE", "SHOW_INACTIVE", "HIDE_NO_STATE", "GranTorino_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum NavFooterButtonStatus {
    SHOW_ACTIVE(true, true),
    SHOW_INACTIVE(true, false),
    HIDE_NO_STATE(false, false);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    NavFooterButtonStatus(boolean z2, boolean z3) {
    }

    public static EnumEntries<NavFooterButtonStatus> getEntries() {
        return $ENTRIES;
    }
}
