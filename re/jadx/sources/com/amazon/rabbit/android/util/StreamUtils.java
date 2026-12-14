package com.amazon.rabbit.android.util;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.RLog;
import java.io.Closeable;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: compiled from: StreamUtils.kt */
/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/util/StreamUtils;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "closeQuietly", "", "c", "Ljava/io/Closeable;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StreamUtils {
    public static final int $stable = 0;
    public static final StreamUtils INSTANCE = new StreamUtils();
    private static final String TAG = "StreamUtils";

    private StreamUtils() {
    }

    @JvmStatic
    public static final void closeQuietly(Closeable c2) {
        if (c2 == null) {
            return;
        }
        try {
            c2.close();
        } catch (IOException e2) {
            RLog.e(TAG, "Failed to close stream", e2);
        }
    }
}
