package com.amazon.rabbit.issuecenter.metric;

import com.amazon.rabbit.lapin.metric.Page;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: IssueCenterEnums.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/issuecenter/metric/IssueCenterPage;", "Lcom/amazon/rabbit/lapin/metric/Page;", "", "<init>", "(Ljava/lang/String;I)V", "IC_ERROR", "HOME", "LOADING", "BLOCKS_LIST", "APPEALS_LIST", "APPEAL_DETAIL", "QUESTIONNAIRE", "SUMMARY", "IssueCenter-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum IssueCenterPage implements Page {
    IC_ERROR,
    HOME,
    LOADING,
    BLOCKS_LIST,
    APPEALS_LIST,
    APPEAL_DETAIL,
    QUESTIONNAIRE,
    SUMMARY;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<IssueCenterPage> getEntries() {
        return $ENTRIES;
    }

    @Override // com.amazon.rabbit.lapin.metric.Page
    public /* bridge */ /* synthetic */ String getName() {
        return name();
    }
}
