package com.amazon.switchyard.logging.util;

import android.os.SystemClock;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes18.dex */
public class TimeHelper {
    @Inject
    public TimeHelper() {
    }

    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }

    public long uptimeMillis() {
        return SystemClock.uptimeMillis();
    }
}
