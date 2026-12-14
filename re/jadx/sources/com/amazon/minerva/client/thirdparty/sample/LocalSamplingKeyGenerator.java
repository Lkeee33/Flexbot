package com.amazon.minerva.client.thirdparty.sample;

import android.util.Log;
import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes26.dex */
public class LocalSamplingKeyGenerator {
    private static final String TAG = "MetricEventSampler";
    private static int sLocalSamplingKey = -1;
    private static int sResetSamplingKeyInSeconds = 86400;
    private static ScheduledExecutorService sScheduler;

    public static int getLocalSamplingKey() {
        if (sLocalSamplingKey == -1) {
            setLocalSamplingKey();
            scheduleUpdateSamplingKey();
        }
        return sLocalSamplingKey;
    }

    private static void scheduleUpdateSamplingKey() {
        Runnable runnable = new Runnable() { // from class: com.amazon.minerva.client.thirdparty.sample.LocalSamplingKeyGenerator.1
            @Override // java.lang.Runnable
            public void run() {
                LocalSamplingKeyGenerator.setLocalSamplingKey();
            }
        };
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        sScheduler = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        int i2 = sResetSamplingKeyInSeconds;
        scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleAtFixedRate(runnable, i2, i2, TimeUnit.SECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setLocalSamplingKey() {
        sLocalSamplingKey = new Random().nextInt(100);
        Log.i(TAG, "Set local sampling key to " + sLocalSamplingKey);
    }
}
