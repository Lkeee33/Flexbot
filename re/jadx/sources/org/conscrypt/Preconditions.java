package org.conscrypt;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.react.NativeModuleInitializer$$ExternalSyntheticLambda54;
import org.bouncycastle.asn1.bc.ExternalValue$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes21.dex */
final class Preconditions {
    private Preconditions() {
    }

    private static String badPositionIndex(int i2, int i3, String str) {
        if (i2 < 0) {
            return NativeModuleInitializer$$ExternalSyntheticLambda54.m(i2, str, " (", ") must not be negative");
        }
        if (i3 < 0) {
            throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i3, "negative size: "));
        }
        return str + " (" + i2 + ") must not be greater than size (" + i3 + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    private static String badPositionIndexes(int i2, int i3, int i4) {
        if (i2 < 0 || i2 > i4) {
            return badPositionIndex(i2, i4, "start index");
        }
        return (i3 < 0 || i3 > i4) ? badPositionIndex(i3, i4, "end index") : ExternalValue$$ExternalSyntheticOutline0.m("end index (", i3, ") must not be less than start index (", i2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    public static void checkArgument(boolean z2, String str) {
        if (!z2) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void checkArgument(boolean z2, String str, Object obj) {
        if (!z2) {
            throw new IllegalArgumentException(String.format(str, obj));
        }
    }

    public static <T> T checkNotNull(T t2, String str) {
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException(str);
    }

    public static void checkPositionIndexes(int i2, int i3, int i4) {
        if (i2 < 0 || i3 < i2 || i3 > i4) {
            throw new IndexOutOfBoundsException(badPositionIndexes(i2, i3, i4));
        }
    }
}
