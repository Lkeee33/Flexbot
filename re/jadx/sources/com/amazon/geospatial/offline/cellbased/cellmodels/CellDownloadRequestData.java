package com.amazon.geospatial.offline.cellbased.cellmodels;

import com.amazon.geospatial.offline.cellbased.cellwarehouse.CellMetadata;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CellDownloadRequestData.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/amazon/geospatial/offline/cellbased/cellmodels/CellDownloadRequestData;", "", "cell", "Lcom/amazon/geospatial/offline/cellbased/cellmodels/Cell;", "eTag", "", "Lcom/amazon/geospatial/offline/cellbased/cellmodels/ETag;", "lastDownloadDate", "Ljava/util/Calendar;", "<init>", "(Lcom/amazon/geospatial/offline/cellbased/cellmodels/Cell;Ljava/lang/String;Ljava/util/Calendar;)V", "getCell", "()Lcom/amazon/geospatial/offline/cellbased/cellmodels/Cell;", "getETag", "()Ljava/lang/String;", "getLastDownloadDate", "()Ljava/util/Calendar;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CellDownloadRequestData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Cell cell;
    private final String eTag;
    private final Calendar lastDownloadDate;

    /* JADX INFO: compiled from: CellDownloadRequestData.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/geospatial/offline/cellbased/cellmodels/CellDownloadRequestData$Companion;", "", "<init>", "()V", "fromCellMetadata", "Lcom/amazon/geospatial/offline/cellbased/cellmodels/CellDownloadRequestData;", "metadata", "Lcom/amazon/geospatial/offline/cellbased/cellwarehouse/CellMetadata;", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CellDownloadRequestData fromCellMetadata(CellMetadata metadata) {
            Intrinsics.checkNotNullParameter(metadata, "metadata");
            return new CellDownloadRequestData(metadata.getCell(), metadata.getETag(), metadata.getLastDownloadDate());
        }
    }

    public CellDownloadRequestData(Cell cell, String str, Calendar calendar) {
        Intrinsics.checkNotNullParameter(cell, "cell");
        this.cell = cell;
        this.eTag = str;
        this.lastDownloadDate = calendar;
    }

    public static /* synthetic */ CellDownloadRequestData copy$default(CellDownloadRequestData cellDownloadRequestData, Cell cell, String str, Calendar calendar, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            cell = cellDownloadRequestData.cell;
        }
        if ((i2 & 2) != 0) {
            str = cellDownloadRequestData.eTag;
        }
        if ((i2 & 4) != 0) {
            calendar = cellDownloadRequestData.lastDownloadDate;
        }
        return cellDownloadRequestData.copy(cell, str, calendar);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Cell getCell() {
        return this.cell;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getETag() {
        return this.eTag;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Calendar getLastDownloadDate() {
        return this.lastDownloadDate;
    }

    public final CellDownloadRequestData copy(Cell cell, String eTag, Calendar lastDownloadDate) {
        Intrinsics.checkNotNullParameter(cell, "cell");
        return new CellDownloadRequestData(cell, eTag, lastDownloadDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CellDownloadRequestData)) {
            return false;
        }
        CellDownloadRequestData cellDownloadRequestData = (CellDownloadRequestData) other;
        return Intrinsics.areEqual(this.cell, cellDownloadRequestData.cell) && Intrinsics.areEqual(this.eTag, cellDownloadRequestData.eTag) && Intrinsics.areEqual(this.lastDownloadDate, cellDownloadRequestData.lastDownloadDate);
    }

    public final Cell getCell() {
        return this.cell;
    }

    public final String getETag() {
        return this.eTag;
    }

    public final Calendar getLastDownloadDate() {
        return this.lastDownloadDate;
    }

    public int hashCode() {
        int iHashCode = this.cell.hashCode() * 31;
        String str = this.eTag;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Calendar calendar = this.lastDownloadDate;
        return iHashCode2 + (calendar != null ? calendar.hashCode() : 0);
    }

    public String toString() {
        return "CellDownloadRequestData(cell=" + this.cell + ", eTag=" + this.eTag + ", lastDownloadDate=" + this.lastDownloadDate + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
