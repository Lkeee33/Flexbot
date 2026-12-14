package com.android.volley;

import a.C0742g$$ExternalSyntheticOutline0;
import a.G$$ExternalSyntheticOutline0;
import android.os.SystemClock;
import android.util.Log;
import androidx.camera.core.CameraInfo;
import androidx.media3.muxer.MuxerUtil$$ExternalSyntheticOutline0;
import com.amazonaws.services.s3.model.InstructionFileId;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: classes26.dex */
public class VolleyLog {
    public static String TAG = "Volley";
    public static boolean DEBUG = Log.isLoggable("Volley", 2);
    private static final String CLASS_NAME = VolleyLog.class.getName();

    public static class MarkerLog {
        public static final boolean ENABLED = VolleyLog.DEBUG;
        private static final long MIN_DURATION_FOR_LOGGING_MS = 0;
        public final ArrayList mMarkers = new ArrayList();
        public boolean mFinished = false;

        public static class Marker {
            public final String name;
            public final long thread;
            public final long time;

            public Marker(String str, long j2, long j3) {
                this.name = str;
                this.thread = j2;
                this.time = j3;
            }
        }

        public final synchronized void add(long j2, String str) {
            if (this.mFinished) {
                throw new IllegalStateException("Marker added to finished log");
            }
            this.mMarkers.add(new Marker(str, j2, SystemClock.elapsedRealtime()));
        }

        public final void finalize() throws Throwable {
            if (this.mFinished) {
                return;
            }
            finish("Request on the loose");
            VolleyLog.e("Marker log finalized without finish() - uncaught exit point for request", new Object[0]);
        }

        public final synchronized void finish(String str) {
            long j2;
            this.mFinished = true;
            ArrayList arrayList = this.mMarkers;
            if (arrayList.size() == 0) {
                j2 = 0;
            } else {
                j2 = ((Marker) arrayList.get(arrayList.size() - 1)).time - ((Marker) arrayList.get(0)).time;
            }
            if (j2 <= 0) {
                return;
            }
            long j3 = ((Marker) this.mMarkers.get(0)).time;
            VolleyLog.d("(%-4d ms) %s", Long.valueOf(j2), str);
            for (Marker marker : this.mMarkers) {
                long j4 = marker.time;
                VolleyLog.d("(+%-4d) [%2d] %s", Long.valueOf(j4 - j3), Long.valueOf(marker.thread), marker.name);
                j3 = j4;
            }
        }
    }

    private static String buildMessage(String str, Object... objArr) {
        String string;
        if (objArr != null) {
            str = String.format(Locale.US, str, objArr);
        }
        StackTraceElement[] stackTrace = new Throwable().fillInStackTrace().getStackTrace();
        for (int i2 = 2; i2 < stackTrace.length; i2++) {
            if (!stackTrace[i2].getClassName().equals(CLASS_NAME)) {
                String className = stackTrace[i2].getClassName();
                String strSubstring = className.substring(className.lastIndexOf(46) + 1);
                StringBuilder sbM = C0742g$$ExternalSyntheticOutline0.m(strSubstring.substring(strSubstring.lastIndexOf(36) + 1), InstructionFileId.DOT);
                sbM.append(stackTrace[i2].getMethodName());
                string = sbM.toString();
                Locale locale = Locale.US;
                return G$$ExternalSyntheticOutline0.m(MuxerUtil$$ExternalSyntheticOutline0.m(Thread.currentThread().getId(), "[", "] ", string), ": ", str);
            }
        }
        string = CameraInfo.IMPLEMENTATION_TYPE_UNKNOWN;
        Locale locale2 = Locale.US;
        return G$$ExternalSyntheticOutline0.m(MuxerUtil$$ExternalSyntheticOutline0.m(Thread.currentThread().getId(), "[", "] ", string), ": ", str);
    }

    public static void d(String str, Object... objArr) {
        buildMessage(str, objArr);
    }

    public static void e(String str, Object... objArr) {
        Log.e(TAG, buildMessage(str, objArr));
    }

    public static void e(Throwable th, String str, Object... objArr) {
        Log.e(TAG, buildMessage(str, objArr), th);
    }

    public static void setTag(String str) {
        d("Changing log tag to %s", str);
        TAG = str;
        DEBUG = Log.isLoggable(str, 2);
    }

    public static void v(String str, Object... objArr) {
        if (DEBUG) {
            buildMessage(str, objArr);
        }
    }

    public static void wtf(String str, Object... objArr) {
        Log.wtf(TAG, buildMessage(str, objArr));
    }

    public static void wtf(Throwable th, String str, Object... objArr) {
        Log.wtf(TAG, buildMessage(str, objArr), th);
    }
}
