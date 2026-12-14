package software.amazon.awssdk.thirdparty.jackson.core.sym;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes21.dex */
public final class ByteQuadsCanonicalizer {
    private static final int DEFAULT_T_SIZE = 64;
    protected static final int MAX_ENTRIES_FOR_REUSE = 6000;
    private static final int MAX_T_SIZE = 65536;
    private static final int MIN_HASH_SIZE = 16;
    private static final int MULT = 33;
    private static final int MULT2 = 65599;
    private static final int MULT3 = 31;

    public static final class TableInfo {
        public static TableInfo createInitial(int i2) {
            ByteQuadsCanonicalizer._calcTertiaryShift(i2);
            int[] iArr = new int[i2 << 3];
            String[] strArr = new String[i2 << 1];
            return new TableInfo();
        }
    }

    public static int _calcTertiaryShift(int i2) {
        int i3 = i2 >> 2;
        if (i3 < 64) {
            return 4;
        }
        if (i3 <= 256) {
            return 5;
        }
        return i3 <= 1024 ? 6 : 7;
    }

    public static ByteQuadsCanonicalizer createRoot() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return createRoot((((int) jCurrentTimeMillis) + ((int) (jCurrentTimeMillis >>> 32))) | 1);
    }

    public static ByteQuadsCanonicalizer createRoot(int i2) {
        ByteQuadsCanonicalizer byteQuadsCanonicalizer = new ByteQuadsCanonicalizer();
        new AtomicReference(TableInfo.createInitial(64));
        return byteQuadsCanonicalizer;
    }

    public static int multiplyByFourFifths(int i2) {
        return (int) ((((long) i2) * 3435973837L) >>> 32);
    }

    public final String toString() {
        return String.format("[%s: size=%d, hashSize=%d, %d/%d/%d/%d pri/sec/ter/spill (=%s), total:%d]", ByteQuadsCanonicalizer.class.getName(), 0, 0, 0, 0, 0, 0, 0, 0);
    }
}
