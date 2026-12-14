package com.amazon.camel.droid.common;

import androidx.camera.camera2.internal.Camera2CameraImpl$$ExternalSyntheticOutline0;
import com.amazon.camel.droid.common.exceptions.CamelCoreException;
import com.amazon.camel.droid.common.exceptions.CamelErrorCode;
import com.amazon.camel.droid.common.utils.LoggerUtil;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes23.dex */
public final class CamelExecutorService {
    private static LoggerUtil log = LoggerUtil.getInstance();
    private static ExecutorService executorService = Executors.newCachedThreadPool();

    private CamelExecutorService() {
    }

    public static <T> void execute(Runnable runnable) throws CamelCoreException {
        try {
            executorService.execute(runnable);
        } catch (Exception e2) {
            String strM = Camera2CameraImpl$$ExternalSyntheticOutline0.m(e2, new StringBuilder("Exception occurred while executing task. "));
            log.error(strM);
            throw new CamelCoreException(strM, e2, CamelErrorCode.UNKNOWN_ERROR);
        }
    }

    public static ExecutorService getExecutorService() {
        return executorService;
    }
}
