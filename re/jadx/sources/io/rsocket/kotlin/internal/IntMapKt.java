package io.rsocket.kotlin.internal;

/* JADX INFO: compiled from: IntMap.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class IntMapKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final int safeFindNextPositivePowerOfTwo(int i2) {
        if (i2 <= 0) {
            return 1;
        }
        if (i2 >= 1073741824) {
            return 1073741824;
        }
        return 1 << (32 - Integer.numberOfLeadingZeros(i2 - 1));
    }
}
