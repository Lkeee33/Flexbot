package net.zetetic.database.sqlcipher;

import android.os.StatFs;
import com.amazon.nebulasdk.gateways.online.BitmapUtils;
import com.amazon.rabbit.android.metrics.CorrelationIdMetricsHelper;

/* JADX INFO: loaded from: classes20.dex */
public final class SQLiteGlobal {
    private static final String TAG = "SQLiteGlobal";
    private static int sDefaultPageSize = 4096;
    private static final Object sLock = new Object();
    private static int sWALConnectionPoolSize = 10;

    private SQLiteGlobal() {
    }

    public static String getDefaultJournalMode() {
        return CorrelationIdMetricsHelper.ATTRIBUTE_DELETE;
    }

    public static int getDefaultPageSize() {
        synchronized (sLock) {
            try {
                if (sDefaultPageSize == 0) {
                    sDefaultPageSize = new StatFs("/data").getBlockSize();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return 4096;
    }

    public static String getDefaultSyncMode() {
        return BitmapUtils.EVENT_ATTRIBUTE_ORIENTATION_NORMAL;
    }

    public static int getJournalSizeLimit() {
        return 10000;
    }

    public static int getWALAutoCheckpoint() {
        return Math.max(1, 1000);
    }

    public static int getWALConnectionPoolSize() {
        return sWALConnectionPoolSize;
    }

    public static String getWALSyncMode() {
        return BitmapUtils.EVENT_ATTRIBUTE_ORIENTATION_NORMAL;
    }

    private static native int nativeReleaseMemory();

    public static int releaseMemory() {
        return nativeReleaseMemory();
    }

    public static void setWALConnectionPoolSize(int i2) {
        sWALConnectionPoolSize = i2;
    }
}
