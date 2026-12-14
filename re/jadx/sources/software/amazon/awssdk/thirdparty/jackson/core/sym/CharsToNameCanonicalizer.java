package software.amazon.awssdk.thirdparty.jackson.core.sym;

import java.util.concurrent.atomic.AtomicReference;
import software.amazon.awssdk.thirdparty.jackson.core.StreamReadConstraints;
import software.amazon.awssdk.thirdparty.jackson.core.TokenStreamFactory;

/* JADX INFO: loaded from: classes21.dex */
public final class CharsToNameCanonicalizer {
    private static final int DEFAULT_T_SIZE = 64;
    public static final int HASH_MULT = 33;
    static final int MAX_COLL_CHAIN_LENGTH = 150;
    static final int MAX_ENTRIES_FOR_REUSE = 12000;
    private static final int MAX_T_SIZE = 65536;

    public static final class Bucket {
    }

    public static final class TableInfo {
        public static TableInfo createInitial(int i2) {
            String[] strArr = new String[i2];
            Bucket[] bucketArr = new Bucket[i2 >> 1];
            return new TableInfo();
        }
    }

    private static int _thresholdSize(int i2) {
        return i2 - (i2 >> 2);
    }

    @Deprecated
    public static CharsToNameCanonicalizer createRoot() {
        return createRoot((TokenStreamFactory) null);
    }

    @Deprecated
    public static CharsToNameCanonicalizer createRoot(int i2) {
        return createRoot(null, i2);
    }

    public static CharsToNameCanonicalizer createRoot(TokenStreamFactory tokenStreamFactory) {
        return createRoot(tokenStreamFactory, 0);
    }

    public static CharsToNameCanonicalizer createRoot(TokenStreamFactory tokenStreamFactory, int i2) {
        if (i2 == 0) {
            System.identityHashCode(tokenStreamFactory);
        }
        if (tokenStreamFactory == null) {
            StreamReadConstraints.defaults();
        }
        CharsToNameCanonicalizer charsToNameCanonicalizer = new CharsToNameCanonicalizer();
        new AtomicReference(TableInfo.createInitial(64));
        return charsToNameCanonicalizer;
    }
}
