package com.amazon.geospatial.offline.cellbased.cellmodels;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import java.security.InvalidParameterException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: Cell.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B/\b\u0016\u0012\n\u0010\u0006\u001a\u00060\u0007j\u0002`\b\u0012\n\u0010\t\u001a\u00060\u0007j\u0002`\b\u0012\f\b\u0002\u0010\n\u001a\u00060\u0007j\u0002`\u000b¢\u0006\u0004\b\u0004\u0010\fJ\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0000J\u0010\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u0003J\u0006\u0010\u001c\u001a\u00020\u0003J\u0006\u0010\u001d\u001a\u00020\u0003J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010!\u001a\u00020\u0007H\u0096\u0080\u0004R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\t\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001a\u0010\n\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006#"}, d2 = {"Lcom/amazon/geospatial/offline/cellbased/cellmodels/Cell;", "", "cellID", "", "<init>", "(Ljava/lang/String;)V", "x", "", "Lcom/amazon/geospatial/offline/cellbased/cellmodels/CellIndex;", "y", "zoom", "Lcom/amazon/geospatial/offline/cellbased/cellmodels/Zoom;", "(III)V", "getX", "()I", "setX", "(I)V", "getY", "setY", "getZoom", "setZoom", "getCellID", "()Ljava/lang/String;", "distanceTo", "", "otherCell", "formattedCellIDUsingSeparator", "separator", "tempArchiveFilePath", "getFileName", "equals", "", "other", "hashCode", "Companion", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Cell {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int MAX_ZOOM = 16;
    private int x;
    private int y;
    private int zoom;

    /* JADX INFO: compiled from: Cell.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0007\u001a\u00020\b2\n\u0010\t\u001a\u00060\u0005j\u0002`\u0006J\u001c\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00052\n\u0010\t\u001a\u00060\u0005j\u0002`\u0006H\u0002R\u0012\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/geospatial/offline/cellbased/cellmodels/Cell$Companion;", "", "<init>", "()V", "MAX_ZOOM", "", "Lcom/amazon/geospatial/offline/cellbased/cellmodels/Zoom;", "validateZoom", "", "zoom", "validateCellIndex", "index", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void validateCellIndex(int index, int zoom) {
            int i2 = (1 << zoom) - 1;
            if (index < 0 || index > i2) {
                throw new NumberFormatException(j$a$$ExternalSyntheticOutline1.m(index, "Invalid cell index: "));
            }
        }

        public final void validateZoom(int zoom) {
            if (zoom < 0 || zoom > 16) {
                throw new NumberFormatException(j$a$$ExternalSyntheticOutline1.m(zoom, "Invalid zoom value: "));
            }
        }
    }

    public Cell(int i2, int i3, int i4) {
        this.x = -1;
        this.y = -1;
        this.zoom = -1;
        Companion companion = INSTANCE;
        companion.validateZoom(i4);
        companion.validateCellIndex(i2, i4);
        companion.validateCellIndex(i3, i4);
        this.x = i2;
        this.y = i3;
        this.zoom = i4;
    }

    public /* synthetic */ Cell(int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, i3, (i5 & 4) != 0 ? 14 : i4);
    }

    public Cell(String cellID) {
        Intrinsics.checkNotNullParameter(cellID, "cellID");
        this.x = -1;
        this.y = -1;
        this.zoom = -1;
        String[] strArr = (String[]) StringsKt__StringsKt.split$default((CharSequence) cellID, new String[]{"/"}, false, 0, 6, (Object) null).toArray(new String[0]);
        if (strArr.length != 3) {
            throw new InvalidParameterException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Incompatible cellID: ", cellID));
        }
        this.x = Integer.parseInt(strArr[1]);
        this.y = Integer.parseInt(strArr[2]);
        int i2 = Integer.parseInt(strArr[0]);
        this.zoom = i2;
        Companion companion = INSTANCE;
        companion.validateZoom(i2);
        companion.validateCellIndex(this.x, this.zoom);
        companion.validateCellIndex(this.y, this.zoom);
    }

    public static /* synthetic */ String formattedCellIDUsingSeparator$default(Cell cell, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = "_";
        }
        return cell.formattedCellIDUsingSeparator(str);
    }

    public final double distanceTo(Cell otherCell) {
        Intrinsics.checkNotNullParameter(otherCell, "otherCell");
        double dAbs = Math.abs(otherCell.x - this.x);
        double d2 = 2;
        return Math.sqrt(Math.pow(Math.abs(otherCell.y - this.y), d2) + Math.pow(dAbs, d2));
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, Cell.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.geospatial.offline.cellbased.cellmodels.Cell");
        Cell cell = (Cell) other;
        return cell.x == this.x && cell.y == this.y && cell.zoom == this.zoom;
    }

    public final String formattedCellIDUsingSeparator(String separator) {
        Intrinsics.checkNotNullParameter(separator, "separator");
        return this.zoom + separator + this.x + separator + this.y;
    }

    public final String getCellID() {
        return this.zoom + "/" + this.x + "/" + this.y;
    }

    public final String getFileName() {
        return ExifInterface$$ExternalSyntheticOutline0.m(").sxdb", this.zoom, Camera2CapturePipeline$$ExternalSyntheticOutline0.m("(", this.x, ", ", this.y, ", "));
    }

    public final int getX() {
        return this.x;
    }

    public final int getY() {
        return this.y;
    }

    public final int getZoom() {
        return this.zoom;
    }

    public int hashCode() {
        return getCellID().hashCode();
    }

    public final void setX(int i2) {
        this.x = i2;
    }

    public final void setY(int i2) {
        this.y = i2;
    }

    public final void setZoom(int i2) {
        this.zoom = i2;
    }

    public final String tempArchiveFilePath() {
        return this.zoom + "_" + this.x + "_" + this.y + "_temp.zip";
    }
}
