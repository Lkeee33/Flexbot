package com.amazon.geospatial.offline.cellbased.cellmodels;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CellStatusData.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/geospatial/offline/cellbased/cellmodels/CellStatusData;", "", "cellDiskStatus", "Lcom/amazon/geospatial/offline/cellbased/cellmodels/CellDiskStatus;", "cellDownloadStatus", "Lcom/amazon/geospatial/offline/cellbased/cellmodels/CellDownloadStatus;", "<init>", "(Lcom/amazon/geospatial/offline/cellbased/cellmodels/CellDiskStatus;Lcom/amazon/geospatial/offline/cellbased/cellmodels/CellDownloadStatus;)V", "getCellDiskStatus", "()Lcom/amazon/geospatial/offline/cellbased/cellmodels/CellDiskStatus;", "setCellDiskStatus", "(Lcom/amazon/geospatial/offline/cellbased/cellmodels/CellDiskStatus;)V", "getCellDownloadStatus", "()Lcom/amazon/geospatial/offline/cellbased/cellmodels/CellDownloadStatus;", "setCellDownloadStatus", "(Lcom/amazon/geospatial/offline/cellbased/cellmodels/CellDownloadStatus;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CellStatusData {
    private CellDiskStatus cellDiskStatus;
    private CellDownloadStatus cellDownloadStatus;

    public CellStatusData(CellDiskStatus cellDiskStatus, CellDownloadStatus cellDownloadStatus) {
        Intrinsics.checkNotNullParameter(cellDiskStatus, "cellDiskStatus");
        Intrinsics.checkNotNullParameter(cellDownloadStatus, "cellDownloadStatus");
        this.cellDiskStatus = cellDiskStatus;
        this.cellDownloadStatus = cellDownloadStatus;
    }

    public /* synthetic */ CellStatusData(CellDiskStatus cellDiskStatus, CellDownloadStatus cellDownloadStatus, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(cellDiskStatus, (i2 & 2) != 0 ? CellDownloadStatus.NOT_STARTED : cellDownloadStatus);
    }

    public static /* synthetic */ CellStatusData copy$default(CellStatusData cellStatusData, CellDiskStatus cellDiskStatus, CellDownloadStatus cellDownloadStatus, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            cellDiskStatus = cellStatusData.cellDiskStatus;
        }
        if ((i2 & 2) != 0) {
            cellDownloadStatus = cellStatusData.cellDownloadStatus;
        }
        return cellStatusData.copy(cellDiskStatus, cellDownloadStatus);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CellDiskStatus getCellDiskStatus() {
        return this.cellDiskStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CellDownloadStatus getCellDownloadStatus() {
        return this.cellDownloadStatus;
    }

    public final CellStatusData copy(CellDiskStatus cellDiskStatus, CellDownloadStatus cellDownloadStatus) {
        Intrinsics.checkNotNullParameter(cellDiskStatus, "cellDiskStatus");
        Intrinsics.checkNotNullParameter(cellDownloadStatus, "cellDownloadStatus");
        return new CellStatusData(cellDiskStatus, cellDownloadStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CellStatusData)) {
            return false;
        }
        CellStatusData cellStatusData = (CellStatusData) other;
        return this.cellDiskStatus == cellStatusData.cellDiskStatus && this.cellDownloadStatus == cellStatusData.cellDownloadStatus;
    }

    public final CellDiskStatus getCellDiskStatus() {
        return this.cellDiskStatus;
    }

    public final CellDownloadStatus getCellDownloadStatus() {
        return this.cellDownloadStatus;
    }

    public int hashCode() {
        return this.cellDownloadStatus.hashCode() + (this.cellDiskStatus.hashCode() * 31);
    }

    public final void setCellDiskStatus(CellDiskStatus cellDiskStatus) {
        Intrinsics.checkNotNullParameter(cellDiskStatus, "<set-?>");
        this.cellDiskStatus = cellDiskStatus;
    }

    public final void setCellDownloadStatus(CellDownloadStatus cellDownloadStatus) {
        Intrinsics.checkNotNullParameter(cellDownloadStatus, "<set-?>");
        this.cellDownloadStatus = cellDownloadStatus;
    }

    public String toString() {
        return "CellStatusData(cellDiskStatus=" + this.cellDiskStatus + ", cellDownloadStatus=" + this.cellDownloadStatus + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
