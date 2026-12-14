package com.amazon.nav.navigation;

import com.amazon.rabbit.android.dvic.presentation.dvicscanvin.scanvin.taskhandler.DVICScanVINTaskHandlerContractKt;
import com.amazon.rabbit.metrics.RouteAssignmentMetricsDelegateImpl;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: ApiDataSource.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/amazon/nav/navigation/ApiDataSource;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "ONLINE", RouteAssignmentMetricsDelegateImpl.HYBRID_MODE, DVICScanVINTaskHandlerContractKt.DVIC_SCAN_VIN_OFFLINE, "HYBRID_PREFER_OFFLINE", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ApiDataSource {
    NONE,
    ONLINE,
    HYBRID,
    OFFLINE,
    HYBRID_PREFER_OFFLINE;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<ApiDataSource> getEntries() {
        return $ENTRIES;
    }
}
