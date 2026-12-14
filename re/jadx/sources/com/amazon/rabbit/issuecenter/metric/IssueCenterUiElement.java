package com.amazon.rabbit.issuecenter.metric;

import com.amazon.rabbit.lapin.metric.UiElement;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: IssueCenterEnums.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0014\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/issuecenter/metric/IssueCenterUiElement;", "Lcom/amazon/rabbit/lapin/metric/UiElement;", "", "<init>", "(Ljava/lang/String;I)V", "SEE_ALL_BLOCKS", "SEE_ALL_APPEALS", "BLOCK_CARD", "APPEAL_CARD", "BLOCKS_SORT_BUTTON", "BLOCKS_DROP_DOWN", "CALENDAR_LINK", "APPEALS_FILTER", "CONTACT_SUPPORT_BUTTON", "SELECT_CATEGORY", "REASON_RADIO_BUTTON", "NEXT_BUTTON", "GO_BACK_BUTTON", "CONFIRM_CHECKBOX", "SUBMIT_BUTTON", "RETRY_BUTTON", "GO_BACK_HOME_BUTTON", "IssueCenter-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum IssueCenterUiElement implements UiElement {
    SEE_ALL_BLOCKS,
    SEE_ALL_APPEALS,
    BLOCK_CARD,
    APPEAL_CARD,
    BLOCKS_SORT_BUTTON,
    BLOCKS_DROP_DOWN,
    CALENDAR_LINK,
    APPEALS_FILTER,
    CONTACT_SUPPORT_BUTTON,
    SELECT_CATEGORY,
    REASON_RADIO_BUTTON,
    NEXT_BUTTON,
    GO_BACK_BUTTON,
    CONFIRM_CHECKBOX,
    SUBMIT_BUTTON,
    RETRY_BUTTON,
    GO_BACK_HOME_BUTTON;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<IssueCenterUiElement> getEntries() {
        return $ENTRIES;
    }

    @Override // com.amazon.rabbit.lapin.metric.UiElement
    public /* bridge */ /* synthetic */ String getName() {
        return name();
    }
}
