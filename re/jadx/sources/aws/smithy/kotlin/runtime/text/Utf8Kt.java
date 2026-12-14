package aws.smithy.kotlin.runtime.text;

import androidx.core.content.LocusIdCompat$$ExternalSyntheticOutline0;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import kotlin.UInt;
import kotlin.jvm.internal.CharCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Utf8.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class Utf8Kt {
    private static final int MAX_CODEPOINT = 1114111;
    private static final int SUPPLEMENTARY_PLANE_LOW = 65536;

    public static final int byteCountUtf8(byte b2) {
        int iM21624constructorimpl = UInt.m21624constructorimpl(b2);
        if (Integer.compareUnsigned(iM21624constructorimpl, 127) <= 0) {
            return 1;
        }
        if (UInt.m21624constructorimpl(iM21624constructorimpl & 224) == 192) {
            return 2;
        }
        if (UInt.m21624constructorimpl(iM21624constructorimpl & 240) == 224) {
            return 3;
        }
        if (UInt.m21624constructorimpl(iM21624constructorimpl & 248) == 240) {
            return 4;
        }
        throw new IllegalStateException(LocusIdCompat$$ExternalSyntheticOutline0.m(b2, " is not a valid UTF-8 start sequence"));
    }

    public static final char[] codePointToChars(CharCompanionObject charCompanionObject, int i2) {
        Intrinsics.checkNotNullParameter(charCompanionObject, "<this>");
        if (i2 >= 0 && i2 < 65536) {
            return new char[]{(char) i2};
        }
        if (65536 > i2 || i2 >= 1114112) {
            throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "invalid codepoint "));
        }
        int i3 = i2 - 65536;
        return new char[]{(char) (((i3 >>> 10) & 1023) + 55296), (char) ((i3 & 1023) + 56320)};
    }

    public static final boolean isSupplementaryCodePoint(CharCompanionObject charCompanionObject, int i2) {
        Intrinsics.checkNotNullParameter(charCompanionObject, "<this>");
        return 65536 <= i2 && i2 < 1114112;
    }
}
