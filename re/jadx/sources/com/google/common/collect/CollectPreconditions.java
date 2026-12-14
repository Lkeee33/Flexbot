package com.google.common.collect;

import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import androidx.media3.common.util.CodecSpecificDataUtil$$ExternalSyntheticOutline1;
import com.google.common.base.Preconditions;
import com.google.crypto.tink.mac.AesCmacKeyManager$$ExternalSyntheticLambda0;

/* JADX INFO: loaded from: classes12.dex */
public final class CollectPreconditions {
    public static void checkEntryNotNull(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException(PendingValue$$ExternalSyntheticOutline0.m(obj2, "null key in entry: null="));
        }
        if (obj2 == null) {
            throw new NullPointerException(AesCmacKeyManager$$ExternalSyntheticLambda0.m(obj, "null value in entry: ", "=null"));
        }
    }

    public static int checkNonnegative(int i2, String str) {
        if (i2 >= 0) {
            return i2;
        }
        throw new IllegalArgumentException(CodecSpecificDataUtil$$ExternalSyntheticOutline1.m(i2, str, " cannot be negative but was: "));
    }

    public static long checkNonnegative(long j2, String str) {
        if (j2 >= 0) {
            return j2;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + j2);
    }

    public static void checkPositive(int i2, String str) {
        if (i2 <= 0) {
            throw new IllegalArgumentException(CodecSpecificDataUtil$$ExternalSyntheticOutline1.m(i2, str, " must be positive but was: "));
        }
    }

    public static void checkRemove(boolean z2) {
        Preconditions.checkState(z2, "no calls to next() since the last call to remove()");
    }
}
