package software.amazon.awssdk.thirdparty.jackson.core.io;

import androidx.compose.animation.core.Motion$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes21.dex */
public final class UTF8Writer extends Writer {
    static final int SURR1_FIRST = 55296;
    static final int SURR1_LAST = 56319;
    static final int SURR2_FIRST = 56320;
    static final int SURR2_LAST = 57343;
    public static final int SURROGATE_BASE = -56613888;

    public static void illegalSurrogate(int i2) throws IOException {
        throw new IOException(illegalSurrogateDesc(i2));
    }

    public static String illegalSurrogateDesc(int i2) {
        if (i2 > 1114111) {
            return Motion$$ExternalSyntheticOutline0.m(") to output; max is 0x10FFFF as per RFC 4627", i2, new StringBuilder("Illegal character point (0x"));
        }
        if (i2 >= 55296) {
            return i2 <= 56319 ? Motion$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, i2, new StringBuilder("Unmatched first part of surrogate pair (0x")) : Motion$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, i2, new StringBuilder("Unmatched second part of surrogate pair (0x"));
        }
        return Motion$$ExternalSyntheticOutline0.m(") to output", i2, new StringBuilder("Illegal character point (0x"));
    }
}
