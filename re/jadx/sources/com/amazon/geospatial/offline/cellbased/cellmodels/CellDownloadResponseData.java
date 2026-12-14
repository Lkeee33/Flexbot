package com.amazon.geospatial.offline.cellbased.cellmodels;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.deg.EnrichmentsDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CellDownloadResponseData.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\b\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\bHÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J9\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\b2\b\b\u0002\u0010\t\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0006\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/amazon/geospatial/offline/cellbased/cellmodels/CellDownloadResponseData;", "", "cell", "Lcom/amazon/geospatial/offline/cellbased/cellmodels/Cell;", "downloadStatus", "Lcom/amazon/geospatial/offline/cellbased/cellmodels/CellDownloadStatus;", "eTag", "", "Lcom/amazon/geospatial/offline/cellbased/cellmodels/ETag;", EnrichmentsDaoConstants.COL_PHOTOATTRIBUTEFILEPATH, "<init>", "(Lcom/amazon/geospatial/offline/cellbased/cellmodels/Cell;Lcom/amazon/geospatial/offline/cellbased/cellmodels/CellDownloadStatus;Ljava/lang/String;Ljava/lang/String;)V", "getCell", "()Lcom/amazon/geospatial/offline/cellbased/cellmodels/Cell;", "getDownloadStatus", "()Lcom/amazon/geospatial/offline/cellbased/cellmodels/CellDownloadStatus;", "getETag", "()Ljava/lang/String;", "getFilepath", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CellDownloadResponseData {
    private final Cell cell;
    private final CellDownloadStatus downloadStatus;
    private final String eTag;
    private final String filepath;

    public CellDownloadResponseData(Cell cell, CellDownloadStatus downloadStatus, String str, String filepath) {
        Intrinsics.checkNotNullParameter(cell, "cell");
        Intrinsics.checkNotNullParameter(downloadStatus, "downloadStatus");
        Intrinsics.checkNotNullParameter(filepath, "filepath");
        this.cell = cell;
        this.downloadStatus = downloadStatus;
        this.eTag = str;
        this.filepath = filepath;
    }

    public static /* synthetic */ CellDownloadResponseData copy$default(CellDownloadResponseData cellDownloadResponseData, Cell cell, CellDownloadStatus cellDownloadStatus, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            cell = cellDownloadResponseData.cell;
        }
        if ((i2 & 2) != 0) {
            cellDownloadStatus = cellDownloadResponseData.downloadStatus;
        }
        if ((i2 & 4) != 0) {
            str = cellDownloadResponseData.eTag;
        }
        if ((i2 & 8) != 0) {
            str2 = cellDownloadResponseData.filepath;
        }
        return cellDownloadResponseData.copy(cell, cellDownloadStatus, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Cell getCell() {
        return this.cell;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CellDownloadStatus getDownloadStatus() {
        return this.downloadStatus;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getETag() {
        return this.eTag;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFilepath() {
        return this.filepath;
    }

    public final CellDownloadResponseData copy(Cell cell, CellDownloadStatus downloadStatus, String eTag, String filepath) {
        Intrinsics.checkNotNullParameter(cell, "cell");
        Intrinsics.checkNotNullParameter(downloadStatus, "downloadStatus");
        Intrinsics.checkNotNullParameter(filepath, "filepath");
        return new CellDownloadResponseData(cell, downloadStatus, eTag, filepath);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CellDownloadResponseData)) {
            return false;
        }
        CellDownloadResponseData cellDownloadResponseData = (CellDownloadResponseData) other;
        return Intrinsics.areEqual(this.cell, cellDownloadResponseData.cell) && this.downloadStatus == cellDownloadResponseData.downloadStatus && Intrinsics.areEqual(this.eTag, cellDownloadResponseData.eTag) && Intrinsics.areEqual(this.filepath, cellDownloadResponseData.filepath);
    }

    public final Cell getCell() {
        return this.cell;
    }

    public final CellDownloadStatus getDownloadStatus() {
        return this.downloadStatus;
    }

    public final String getETag() {
        return this.eTag;
    }

    public final String getFilepath() {
        return this.filepath;
    }

    public int hashCode() {
        int iHashCode = (this.downloadStatus.hashCode() + (this.cell.hashCode() * 31)) * 31;
        String str = this.eTag;
        return this.filepath.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public String toString() {
        Cell cell = this.cell;
        CellDownloadStatus cellDownloadStatus = this.downloadStatus;
        String str = this.eTag;
        String str2 = this.filepath;
        StringBuilder sb = new StringBuilder("CellDownloadResponseData(cell=");
        sb.append(cell);
        sb.append(", downloadStatus=");
        sb.append(cellDownloadStatus);
        sb.append(", eTag=");
        return C0742g$$ExternalSyntheticOutline0.m(sb, str, ", filepath=", str2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
