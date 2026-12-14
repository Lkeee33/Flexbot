package com.amazon.geospatial.offline.cellbased;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: GeospatialCellHelper.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0010\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000ej\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u0012"}, d2 = {"Lcom/amazon/geospatial/offline/cellbased/DownloadStreamState;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "IN_PROGRESS", "PAUSED", "CANCELING", "CANCELED", "COMPLETED", "FAILED", "allowsProgress", "", "getAllowsProgress", "()Z", "isFinished", "canCancel", "getCanCancel", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum DownloadStreamState {
    IDLE,
    IN_PROGRESS,
    PAUSED,
    CANCELING,
    CANCELED,
    COMPLETED,
    FAILED;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<DownloadStreamState> getEntries() {
        return $ENTRIES;
    }

    public final boolean getAllowsProgress() {
        return this == IDLE || this == IN_PROGRESS || this == COMPLETED;
    }

    public final boolean getCanCancel() {
        return this == IN_PROGRESS || this == PAUSED;
    }

    public final boolean isFinished() {
        return this == COMPLETED || this == FAILED || this == CANCELED;
    }
}
