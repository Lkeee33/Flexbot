package software.amazon.awssdk.thirdparty.jackson.core.io;

/* JADX INFO: loaded from: classes21.dex */
public final class JsonStringEncoder {
    static final int MAX_BYTE_BUFFER_SIZE = 32000;
    static final int MAX_CHAR_BUFFER_SIZE = 32000;
    static final int MIN_BYTE_BUFFER_SIZE = 24;
    static final int MIN_CHAR_BUFFER_SIZE = 16;
    private static final int SURR1_FIRST = 55296;
    private static final int SURR1_LAST = 56319;
    private static final int SURR2_FIRST = 56320;
    private static final int SURR2_LAST = 57343;
    private static final char[] HC = CharTypes.copyHexChars(true);
    private static final byte[] HB = CharTypes.copyHexBytes(true);
    private static final JsonStringEncoder instance = new JsonStringEncoder();

    private static int _convert(int i2, int i3) {
        if (i3 >= 56320 && i3 <= 57343) {
            return (i2 << 10) + i3 + UTF8Writer.SURROGATE_BASE;
        }
        throw new IllegalArgumentException("Broken surrogate pair: first char 0x" + Integer.toHexString(i2) + ", second 0x" + Integer.toHexString(i3) + "; illegal combination");
    }

    private static void _illegal(int i2) {
        throw new IllegalArgumentException(UTF8Writer.illegalSurrogateDesc(i2));
    }

    public static int _initialByteBufSize(int i2) {
        return Math.min(Math.max(24, i2 + 6 + (i2 >> 1)), 32000);
    }

    public static int _initialCharBufSize(int i2) {
        return Math.min(Math.max(16, Math.min((i2 >> 3) + 6, 1000) + i2), 32000);
    }

    public static JsonStringEncoder getInstance() {
        return instance;
    }
}
