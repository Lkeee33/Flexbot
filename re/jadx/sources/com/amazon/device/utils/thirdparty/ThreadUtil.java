package com.amazon.device.utils.thirdparty;

import android.os.Process;

/* JADX INFO: loaded from: classes23.dex */
public class ThreadUtil {
    public static final int BACKGROUND_THREAD_PRIORITY = 4;
    private static final String TAG = "ThreadUtil";

    public static void setCurrentThreadPriorityToBackground() {
        Thread.currentThread().toString();
        Thread.currentThread().setPriority(4);
    }

    public static void tryToBackgroundAllThreads() {
        Process.setThreadPriority(10);
        setCurrentThreadPriorityToBackground();
        tryToBackgroundAllThreadsInParentThreadGroup();
    }

    public static void tryToBackgroundAllThreadsInParentThreadGroup() {
        int iActiveCount = Thread.currentThread().getThreadGroup().getParent().activeCount() * 2;
        Thread[] threadArr = new Thread[iActiveCount];
        Thread.currentThread().getThreadGroup().getParent().enumerate(threadArr, true);
        for (int i2 = 0; i2 < iActiveCount; i2++) {
            Thread thread = threadArr[i2];
            if (thread != null) {
                try {
                    thread.toString();
                    thread.setPriority(4);
                } catch (SecurityException unused) {
                    thread.toString();
                }
            }
        }
    }
}
