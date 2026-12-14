package com.amazon.rabbit.activityhub.extensions;

import com.amazon.rabbit.lapin.stringservice.ParameterizedStringValue;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: StringServiceExt.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/activityhub/extensions/ActivityHubDateFormat;", "", "skeleton", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getSkeleton", "()Ljava/lang/String;", "MONTH_DAY", "SHORT_MONTH_DAY", "WEEKDAY_MONTH_DAY", "MONTH_DAY_TIME", "TIME", "LONG_MONTH_DAY", "LONG_WEEKDAY_LONG_MONTH_DAY", "LONG_MONTH_DAY_YEAR", "MONTH_DAY_YEAR", "MONTH_YEAR", "LONG_MONTH_YEAR", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ActivityHubDateFormat {
    MONTH_DAY("MMMd"),
    SHORT_MONTH_DAY("MMdd"),
    WEEKDAY_MONTH_DAY("EMMMd"),
    MONTH_DAY_TIME(ParameterizedStringValue.DEFAULT_DATETIME_SKELETON),
    TIME("hmma"),
    LONG_MONTH_DAY("MMMMd"),
    LONG_WEEKDAY_LONG_MONTH_DAY("EEEEMMMMd"),
    LONG_MONTH_DAY_YEAR("yyyyMMMMd"),
    MONTH_DAY_YEAR("yyyyMMMd"),
    MONTH_YEAR("MMMyyyy"),
    LONG_MONTH_YEAR("yyyyMMMM");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String skeleton;

    ActivityHubDateFormat(String str) {
        this.skeleton = str;
    }

    public static EnumEntries<ActivityHubDateFormat> getEntries() {
        return $ENTRIES;
    }

    public final String getSkeleton() {
        return this.skeleton;
    }
}
