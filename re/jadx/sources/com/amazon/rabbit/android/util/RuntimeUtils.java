package com.amazon.rabbit.android.util;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: compiled from: RuntimeUtils.kt */
/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\t\u001a\u00020\u0007H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/util/RuntimeUtils;", "", "<init>", "()V", "LOW_MEMORY_THRESHOLD", "", "LOW_MEMORY_BUFFER_SIZE", "", "REGULAR_MEMORY_BUFFER_SIZE", "calculateOptimalDefaultStreamBufferSize", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RuntimeUtils {
    public static final int $stable = 0;
    public static final RuntimeUtils INSTANCE = new RuntimeUtils();
    private static final int LOW_MEMORY_BUFFER_SIZE = 512;
    private static final long LOW_MEMORY_THRESHOLD = 100000000;
    private static final int REGULAR_MEMORY_BUFFER_SIZE = 2048;

    private RuntimeUtils() {
    }

    @JvmStatic
    public static final int calculateOptimalDefaultStreamBufferSize() {
        return Runtime.getRuntime().maxMemory() < LOW_MEMORY_THRESHOLD ? 512 : 2048;
    }
}
