package com.amazon.rabbit.profiler;

import android.os.Debug;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: compiled from: MethodTracer.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0011\u001a\u00020\u0012H\u0007J\b\u0010\u0013\u001a\u00020\u0012H\u0007R&\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058\u0006@BX\u0087\u000e¢\u0006\u000e\n\u0000\u0012\u0004\b\u0007\u0010\u0003\u001a\u0004\b\u0006\u0010\bR\u001a\u0010\t\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u000b\u0010\u0003R\u001c\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u0003\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/profiler/MethodTracer;", "", "<init>", "()V", "value", "", "isStarted", "isStarted$annotations", "()Z", "currentTraceFileName", "", "getCurrentTraceFileName$annotations", "bufferSize", "", "getBufferSize$annotations", "getBufferSize", "()I", "start", "", "stop", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MethodTracer {
    private static String currentTraceFileName;
    private static boolean isStarted;
    public static final MethodTracer INSTANCE = new MethodTracer();
    private static final int bufferSize = 268435456;
    public static final int $stable = 8;

    private MethodTracer() {
    }

    public static final int getBufferSize() {
        return bufferSize;
    }

    @JvmStatic
    public static /* synthetic */ void getBufferSize$annotations() {
    }

    @JvmStatic
    private static /* synthetic */ void getCurrentTraceFileName$annotations() {
    }

    public static final boolean isStarted() {
        return isStarted;
    }

    @JvmStatic
    public static /* synthetic */ void isStarted$annotations() {
    }

    @JvmStatic
    public static final synchronized void start() {
        if (!isStarted) {
            isStarted = true;
            String str = "method-trace-" + System.currentTimeMillis() + ".trace";
            currentTraceFileName = str;
            Debug.startMethodTracing(str, bufferSize);
        }
    }

    @JvmStatic
    public static final synchronized void stop() {
        if (isStarted) {
            isStarted = false;
            Debug.stopMethodTracing();
            currentTraceFileName = null;
        }
    }
}
