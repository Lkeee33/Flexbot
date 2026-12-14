package com.amazon.rabbit.android.lse;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LSEModeExtras.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/lse/LSERefreshSource;", "", "<init>", "(Ljava/lang/String;I)V", "APP_LAUNCH", "AUTH_SUCCESS", "SERVICE_AREA_CHANGE", "PICKUP_COMPLETE", "LOW_CONNECTIVITY", "APP_FOREGROUND", "ODCS_PUSH", "EXIT_OFFLINE_MODE", "END_SESSION", "PERIODIC", "attributeName", "", "getAttributeName", "()Ljava/lang/String;", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum LSERefreshSource {
    APP_LAUNCH,
    AUTH_SUCCESS,
    SERVICE_AREA_CHANGE,
    PICKUP_COMPLETE,
    LOW_CONNECTIVITY,
    APP_FOREGROUND,
    ODCS_PUSH,
    EXIT_OFFLINE_MODE,
    END_SESSION,
    PERIODIC;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<LSERefreshSource> getEntries() {
        return $ENTRIES;
    }

    public final String getAttributeName() {
        String lowerCase = name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }
}
