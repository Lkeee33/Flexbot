package qrcode.internals;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QRCodeSetup.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lqrcode/internals/QRCodeSetup;", "", "<init>", "()V", "", "DEFAULT_PROBE_SIZE", "I", "qrcode-kotlin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QRCodeSetup {
    private static final int DEFAULT_PROBE_SIZE = 7;
    public static final QRCodeSetup INSTANCE = new QRCodeSetup();

    private QRCodeSetup() {
    }

    public static void set$default(QRCodeSetup qRCodeSetup, int i2, int i3, boolean z2, QRCodeSquare[][] qRCodeSquareArr, QRCodeSquare qRCodeSquare, int i4, Object obj) {
        QRCodeSquare qRCodeSquare2 = (i4 & 16) != 0 ? null : qRCodeSquare;
        qRCodeSetup.getClass();
        QRCodeSquare[] qRCodeSquareArr2 = qRCodeSquareArr[i2];
        QRCodeSquare qRCodeSquare3 = qRCodeSquareArr2[i3];
        if (qRCodeSquare3 != null) {
            qRCodeSquare3.dark = z2;
        } else {
            qRCodeSquareArr2[i3] = new QRCodeSquare(z2, i2, i3, qRCodeSquareArr.length, null, 0, 0, qRCodeSquare2, 112);
        }
    }

    public static void setupBottomLeftPositionProbePattern$default(QRCodeSetup qRCodeSetup, QRCodeSquare[][] modules, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 7;
        }
        qRCodeSetup.getClass();
        Intrinsics.checkNotNullParameter(modules, "modules");
        setupPositionProbePattern(0, modules.length - i2, modules, i2);
    }

    public static void setupPositionProbePattern(int i2, int i3, QRCodeSquare[][] modules, int i4) {
        int i5;
        QRCodeRegion qRCodeRegion;
        Intrinsics.checkNotNullParameter(modules, "modules");
        int length = modules.length;
        QRCodeSquare qRCodeSquare = new QRCodeSquare(false, i2, i3, length, new QRCodeSquareInfo(QRCodeSquareType.POSITION_PROBE, QRCodeRegion.UNKNOWN), i4, i4, null, 128);
        if (-1 > i4) {
            return;
        }
        int i6 = -1;
        while (true) {
            if (-1 <= i4) {
                int i7 = -1;
                while (true) {
                    int i8 = i6 + i2;
                    if (i8 >= 0 && i8 < length && (i5 = i7 + i3) >= 0 && i5 < length) {
                        boolean z2 = (i7 >= 0 && i7 < i4 && (i6 == 0 || i6 == i4 + (-1))) || (i6 >= 0 && i6 < i4 && (i7 == 0 || i7 == i4 + (-1))) || (2 <= i6 && i6 < i4 + (-2) && 2 <= i7 && i7 <= i4 + (-3));
                        if (i6 != 0) {
                            int i9 = i4 - 1;
                            if (i6 == i9) {
                                if (i7 == 0) {
                                    qRCodeRegion = QRCodeRegion.BOTTOM_LEFT_CORNER;
                                } else if (i7 == i9) {
                                    qRCodeRegion = QRCodeRegion.BOTTOM_RIGHT_CORNER;
                                } else {
                                    qRCodeRegion = i7 == i4 ? QRCodeRegion.MARGIN : QRCodeRegion.BOTTOM_MID;
                                }
                            } else if (i6 == i4) {
                                qRCodeRegion = QRCodeRegion.MARGIN;
                            } else if (i7 == 0) {
                                qRCodeRegion = QRCodeRegion.LEFT_MID;
                            } else if (i7 == i9) {
                                qRCodeRegion = QRCodeRegion.RIGHT_MID;
                            } else {
                                qRCodeRegion = i7 == i4 ? QRCodeRegion.MARGIN : QRCodeRegion.CENTER;
                            }
                        } else if (i7 == 0) {
                            qRCodeRegion = QRCodeRegion.TOP_LEFT_CORNER;
                        } else if (i7 == i4 - 1) {
                            qRCodeRegion = QRCodeRegion.TOP_RIGHT_CORNER;
                        } else {
                            qRCodeRegion = i7 == i4 ? QRCodeRegion.MARGIN : QRCodeRegion.TOP_MID;
                        }
                        QRCodeSquare[] qRCodeSquareArr = modules[i8];
                        QRCodeSquareInfo qRCodeSquareInfo = new QRCodeSquareInfo(QRCodeSquareType.POSITION_PROBE, qRCodeRegion);
                        int i10 = length;
                        length = i10;
                        qRCodeSquareArr[i5] = new QRCodeSquare(z2, i8, i5, i10, qRCodeSquareInfo, 0, 0, qRCodeSquare, 96);
                    }
                    if (i7 == i4) {
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            if (i6 == i4) {
                return;
            } else {
                i6++;
            }
        }
    }

    public static /* synthetic */ void setupPositionProbePattern$default(QRCodeSetup qRCodeSetup, int i2, int i3, QRCodeSquare[][] qRCodeSquareArr, int i4, int i5, Object obj) {
        if ((i5 & 8) != 0) {
            i4 = 7;
        }
        qRCodeSetup.getClass();
        setupPositionProbePattern(i2, i3, qRCodeSquareArr, i4);
    }

    public static void setupTopLeftPositionProbePattern$default(QRCodeSetup qRCodeSetup, QRCodeSquare[][] modules, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 7;
        }
        qRCodeSetup.getClass();
        Intrinsics.checkNotNullParameter(modules, "modules");
        setupPositionProbePattern(0, 0, modules, i2);
    }

    public static void setupTopRightPositionProbePattern$default(QRCodeSetup qRCodeSetup, QRCodeSquare[][] modules, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 7;
        }
        qRCodeSetup.getClass();
        Intrinsics.checkNotNullParameter(modules, "modules");
        setupPositionProbePattern(modules.length - i2, 0, modules, i2);
    }
}
