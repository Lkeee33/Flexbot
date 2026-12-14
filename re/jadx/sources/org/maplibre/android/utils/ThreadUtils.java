package org.maplibre.android.utils;

import android.content.Context;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import org.maplibre.android.exceptions.CalledFromWorkerThreadException;

/* JADX INFO: loaded from: classes21.dex */
public class ThreadUtils {
    private static Boolean debug;

    public static void checkThread(@NonNull String str) {
        Boolean bool = debug;
        if (bool == null) {
            throw new IllegalStateException("ThreadUtils isn't correctly initialised");
        }
        if (bool.booleanValue() && Looper.myLooper() != Looper.getMainLooper()) {
            throw new CalledFromWorkerThreadException(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, " interactions should happen on the UI thread."));
        }
    }

    public static ThreadUtils init(@NonNull Context context) {
        debug = Boolean.valueOf((context.getApplicationInfo().flags & 2) != 0);
        return null;
    }
}
