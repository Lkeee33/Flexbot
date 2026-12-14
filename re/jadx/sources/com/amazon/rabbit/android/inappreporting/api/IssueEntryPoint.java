package com.amazon.rabbit.android.inappreporting.api;

import com.amazon.rabbit.android.inappreporting.data.ReportBuilder;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: InAppReportingLauncher.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/inappreporting/api/IssueEntryPoint;", "", "<init>", "(Ljava/lang/String;I)V", "SCAN_FAILURE_FIRST", "SCAN_FAILURE_SECOND", "SCAN_SUCCESS_AFTER_FAILURE", ReportBuilder.INITIATED_FROM_HELP_MENU, "RabbitAndroidInAppReporting-Public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum IssueEntryPoint {
    SCAN_FAILURE_FIRST,
    SCAN_FAILURE_SECOND,
    SCAN_SUCCESS_AFTER_FAILURE,
    HELP_MENU;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<IssueEntryPoint> getEntries() {
        return $ENTRIES;
    }
}
