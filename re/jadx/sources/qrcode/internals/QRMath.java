package qrcode.internals;

import kotlin.Metadata;

/* JADX INFO: compiled from: QRMath.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Lqrcode/internals/QRMath;", "", "<init>", "()V", "", "EXP_TABLE", "[I", "LOG_TABLE", "qrcode-kotlin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QRMath {
    public static final QRMath INSTANCE = new QRMath();
    private static final int[] EXP_TABLE = new int[256];
    private static final int[] LOG_TABLE = new int[256];

    static {
        int i2;
        int i3 = 0;
        while (true) {
            if (i3 >= 8) {
                break;
            }
            EXP_TABLE[i3] = 1 << i3;
            i3++;
        }
        for (i2 = 8; i2 < 256; i2++) {
            int[] iArr = EXP_TABLE;
            iArr[i2] = ((iArr[i2 - 4] ^ iArr[i2 - 5]) ^ iArr[i2 - 6]) ^ iArr[i2 - 8];
        }
        for (int i4 = 0; i4 < 255; i4++) {
            LOG_TABLE[EXP_TABLE[i4]] = i4;
        }
    }

    private QRMath() {
    }

    public static int gexp(int i2) {
        while (i2 < 0) {
            i2 += 255;
        }
        while (i2 >= 256) {
            i2 -= 255;
        }
        return EXP_TABLE[i2];
    }

    public static int glog(int i2) {
        return LOG_TABLE[i2];
    }
}
