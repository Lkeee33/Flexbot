package qrcode.internals;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QRCodeSquare.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class QRCodeSquareInfo {
    public final QRCodeRegion region;
    public final QRCodeSquareType type;

    public QRCodeSquareInfo(QRCodeSquareType type, QRCodeRegion region) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(region, "region");
        this.type = type;
        this.region = region;
    }

    public static QRCodeSquareInfo copy$default(QRCodeSquareInfo qRCodeSquareInfo, QRCodeSquareType type, QRCodeRegion region, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            type = qRCodeSquareInfo.type;
        }
        if ((i2 & 2) != 0) {
            region = qRCodeSquareInfo.region;
        }
        qRCodeSquareInfo.getClass();
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(region, "region");
        return new QRCodeSquareInfo(type, region);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QRCodeSquareInfo)) {
            return false;
        }
        QRCodeSquareInfo qRCodeSquareInfo = (QRCodeSquareInfo) obj;
        return this.type == qRCodeSquareInfo.type && this.region == qRCodeSquareInfo.region;
    }

    public final int hashCode() {
        return this.region.hashCode() + (this.type.hashCode() * 31);
    }

    public final String toString() {
        return "QRCodeSquareInfo(type=" + this.type + ", region=" + this.region + ')';
    }
}
