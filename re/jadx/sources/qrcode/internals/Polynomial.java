package qrcode.internals;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX INFO: compiled from: Polynomial.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class Polynomial {
    public final int[] data;

    public Polynomial(int[] num, int i2) {
        Intrinsics.checkNotNullParameter(num, "num");
        int length = num.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                i3 = -1;
                break;
            } else if (num[i3] != 0) {
                break;
            } else {
                i3++;
            }
        }
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(i3, 0);
        int length2 = (num.length - iCoerceAtLeast) + i2;
        int[] iArr = new int[length2];
        for (int i4 = 0; i4 < length2; i4++) {
            iArr[i4] = 0;
        }
        this.data = iArr;
        int length3 = num.length - iCoerceAtLeast;
        for (int i5 = 0; i5 < length3; i5++) {
            iArr[i5] = num[iCoerceAtLeast + i5];
        }
    }

    public final Polynomial mod(Polynomial other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int[] iArr = this.data;
        int length = iArr.length;
        int[] iArr2 = other.data;
        if (length - iArr2.length < 0) {
            return this;
        }
        QRMath qRMath = QRMath.INSTANCE;
        int i2 = iArr[0];
        qRMath.getClass();
        int iGlog = QRMath.glog(i2) - QRMath.glog(iArr2[0]);
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        int length2 = iArr2.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length2) {
            int i5 = iArr2[i3];
            int i6 = iArrCopyOf[i4];
            QRMath.INSTANCE.getClass();
            iArrCopyOf[i4] = QRMath.gexp(QRMath.glog(i5) + iGlog) ^ i6;
            i3++;
            i4++;
        }
        return new Polynomial(iArrCopyOf, 0).mod(other);
    }
}
