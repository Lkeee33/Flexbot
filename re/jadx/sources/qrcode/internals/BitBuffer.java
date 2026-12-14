package qrcode.internals;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BitBuffer.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lqrcode/internals/BitBuffer;", "", "<init>", "()V", "qrcode-kotlin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BitBuffer {
    public int[] buffer = new int[32];
    public int lengthInBits = 0;

    public final void put(int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            boolean z2 = true;
            if (((i2 >>> ((i3 - i4) - 1)) & 1) != 1) {
                z2 = false;
            }
            put(z2);
        }
    }

    public final void put(boolean z2) {
        int i2 = this.lengthInBits;
        int[] iArr = this.buffer;
        if (i2 == iArr.length * 8) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length + 32);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
            this.buffer = iArrCopyOf;
        }
        if (z2) {
            int[] iArr2 = this.buffer;
            int i3 = this.lengthInBits;
            int i4 = i3 / 8;
            iArr2[i4] = (128 >>> (i3 % 8)) | iArr2[i4];
        }
        this.lengthInBits++;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int i2 = this.lengthInBits;
        for (int i3 = 0; i3 < i2; i3++) {
            sb.append(((this.buffer[i3 / 8] >>> (7 - (i3 % 8))) & 1) == 1 ? '1' : '0');
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
