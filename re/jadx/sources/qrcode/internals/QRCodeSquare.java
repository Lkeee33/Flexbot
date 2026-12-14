package qrcode.internals;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QRCodeSquare.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class QRCodeSquare {
    public final int col;
    public final int colSize;
    public boolean dark;
    public final int moduleSize;
    public final QRCodeSquare parent;
    public boolean rendered;
    public final int row;
    public final int rowSize;
    public final QRCodeSquareInfo squareInfo;

    public QRCodeSquare(boolean z2, int i2, int i3, int i4, QRCodeSquareInfo squareInfo, int i5, int i6, QRCodeSquare qRCodeSquare) {
        Intrinsics.checkNotNullParameter(squareInfo, "squareInfo");
        this.dark = z2;
        this.row = i2;
        this.col = i3;
        this.moduleSize = i4;
        this.squareInfo = squareInfo;
        this.rowSize = i5;
        this.colSize = i6;
        this.parent = qRCodeSquare;
    }

    public /* synthetic */ QRCodeSquare(boolean z2, int i2, int i3, int i4, QRCodeSquareInfo qRCodeSquareInfo, int i5, int i6, QRCodeSquare qRCodeSquare, int i7) {
        this(z2, i2, i3, i4, (i7 & 16) != 0 ? new QRCodeSquareInfo(QRCodeSquareType.DEFAULT, QRCodeRegion.UNKNOWN) : qRCodeSquareInfo, (i7 & 32) != 0 ? 1 : i5, (i7 & 64) != 0 ? 1 : i6, (i7 & 128) != 0 ? null : qRCodeSquare);
    }

    public static int absoluteX$default(QRCodeSquare qRCodeSquare, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = 25;
        }
        return qRCodeSquare.col * i2;
    }

    public static int absoluteY$default(QRCodeSquare qRCodeSquare, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = 25;
        }
        return qRCodeSquare.row * i2;
    }

    public static QRCodeSquare copy$default(QRCodeSquare qRCodeSquare, boolean z2, int i2, int i3, int i4, QRCodeSquareInfo squareInfo, int i5, int i6, QRCodeSquare qRCodeSquare2, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z2 = qRCodeSquare.dark;
        }
        if ((i7 & 2) != 0) {
            i2 = qRCodeSquare.row;
        }
        if ((i7 & 4) != 0) {
            i3 = qRCodeSquare.col;
        }
        if ((i7 & 8) != 0) {
            i4 = qRCodeSquare.moduleSize;
        }
        if ((i7 & 16) != 0) {
            squareInfo = qRCodeSquare.squareInfo;
        }
        if ((i7 & 32) != 0) {
            i5 = qRCodeSquare.rowSize;
        }
        if ((i7 & 64) != 0) {
            i6 = qRCodeSquare.colSize;
        }
        if ((i7 & 128) != 0) {
            qRCodeSquare2 = qRCodeSquare.parent;
        }
        QRCodeSquare qRCodeSquare3 = qRCodeSquare2;
        qRCodeSquare.getClass();
        Intrinsics.checkNotNullParameter(squareInfo, "squareInfo");
        int i8 = i5;
        int i9 = i6;
        QRCodeSquareInfo qRCodeSquareInfo = squareInfo;
        int i10 = i3;
        return new QRCodeSquare(z2, i2, i10, i4, qRCodeSquareInfo, i8, i9, qRCodeSquare3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || QRCodeSquare.class != obj.getClass()) {
            return false;
        }
        QRCodeSquare qRCodeSquare = (QRCodeSquare) obj;
        return this.row == qRCodeSquare.row && this.col == qRCodeSquare.col && this.rowSize == qRCodeSquare.rowSize && this.colSize == qRCodeSquare.colSize;
    }

    public final int hashCode() {
        return (((((this.row * 31) + this.col) * 31) + this.rowSize) * 31) + this.colSize;
    }

    public final String toString() {
        return "QRCodeSquare(dark=" + this.dark + ", row=" + this.row + ", col=" + this.col + ", moduleSize=" + this.moduleSize + ", squareInfo=" + this.squareInfo + ", rowSize=" + this.rowSize + ", colSize=" + this.colSize + ", parent=" + this.parent + ')';
    }
}
