package com.amazon.switchyard.mads.sdk.downloader;

import com.amazon.switchyard.logging.javax.inject.Inject;

/* JADX INFO: loaded from: classes18.dex */
class MemoryHelper {
    private static final String TAG = ApkDownloader.getTag(MemoryHelper.class);
    private Runtime mRuntime;

    @Inject
    public MemoryHelper(Runtime runtime) {
        this.mRuntime = runtime;
    }

    public long getAvailableHeapSpace() {
        long jMaxMemory = this.mRuntime.maxMemory() - (this.mRuntime.totalMemory() - this.mRuntime.freeMemory());
        Long.toString(jMaxMemory);
        return jMaxMemory;
    }
}
