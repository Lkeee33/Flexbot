package com.github.anrwatchdog;

import android.os.Looper;
import androidx.media3.muxer.MuxerUtil$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.github.anrwatchdog.ANRError$$._Thread;
import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes5.dex */
public final class ANRError extends Error {
    private static final long serialVersionUID = 1;

    public ANRError(ANRError$$._Thread _thread, long j2) {
        super(MuxerUtil$$ExternalSyntheticOutline0.m(j2, "Application Not Responding for at least ", " ms."), _thread);
    }

    public static ANRError New(long j2, String str, boolean z2) {
        final Thread thread = Looper.getMainLooper().getThread();
        TreeMap treeMap = new TreeMap(new Comparator<Thread>() { // from class: com.github.anrwatchdog.ANRError.1
            @Override // java.util.Comparator
            public final int compare(Thread thread2, Thread thread3) {
                Thread thread4 = thread2;
                Thread thread5 = thread3;
                if (thread4 == thread5) {
                    return 0;
                }
                Thread thread6 = thread;
                if (thread4 == thread6) {
                    return 1;
                }
                if (thread5 == thread6) {
                    return -1;
                }
                return thread5.getName().compareTo(thread4.getName());
            }
        });
        for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
            if (entry.getKey() == thread || (entry.getKey().getName().startsWith(str) && (z2 || entry.getValue().length > 0))) {
                treeMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (!treeMap.containsKey(thread)) {
            treeMap.put(thread, thread.getStackTrace());
        }
        ANRError$$._Thread _thread = null;
        for (Map.Entry entry2 : treeMap.entrySet()) {
            _thread = new ANRError$$((StackTraceElement[]) entry2.getValue(), getThreadTitle((Thread) entry2.getKey())).new _Thread(_thread);
        }
        return new ANRError(_thread, j2);
    }

    public static ANRError NewMainOnly(long j2) {
        Thread thread = Looper.getMainLooper().getThread();
        return new ANRError(new ANRError$$(thread.getStackTrace(), getThreadTitle(thread)).new _Thread(null), j2);
    }

    private static String getThreadTitle(Thread thread) {
        return thread.getName() + " (state = " + thread.getState() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
