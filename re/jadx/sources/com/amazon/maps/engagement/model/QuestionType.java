package com.amazon.maps.engagement.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: FeedbackInput.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/maps/engagement/model/QuestionType;", "", "<init>", "(Ljava/lang/String;I)V", "PARENT_LIST", "RADIO_LIST", "CHECKLIST", "ATTACH_MEDIA", "PREVIEW_MEDIA", "EXPANDABLE_MAP", "DROPDOWN", "HOURS_EDITOR", "RADIO_LIST_WITH_FREE_TEXT", "CHECKBOX_WITH_FREE_TEXT", "MapsEngagementAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum QuestionType {
    PARENT_LIST,
    RADIO_LIST,
    CHECKLIST,
    ATTACH_MEDIA,
    PREVIEW_MEDIA,
    EXPANDABLE_MAP,
    DROPDOWN,
    HOURS_EDITOR,
    RADIO_LIST_WITH_FREE_TEXT,
    CHECKBOX_WITH_FREE_TEXT;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<QuestionType> getEntries() {
        return $ENTRIES;
    }
}
