package com.google.zxing.client.android.camera;

import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.Camera;
import android.os.AsyncTask;
import android.preference.PreferenceManager;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes15.dex */
public final class AutoFocusManager implements Camera.AutoFocusCallback {
    private static final long AUTO_FOCUS_INTERVAL_MS = 2000;
    private static final Collection<String> FOCUS_MODES_CALLING_AF;
    private static final String TAG = "AutoFocusManager";
    public final Camera camera;
    public boolean focusing;
    public AutoFocusTask outstandingTask;
    public boolean stopped;
    public final boolean useAutoFocus;

    public final class AutoFocusTask extends AsyncTask<Object, Object, Object> {
        public AutoFocusTask() {
        }

        @Override // android.os.AsyncTask
        public final Object doInBackground(Object... objArr) {
            try {
                Thread.sleep(2000L);
            } catch (InterruptedException unused) {
            }
            AutoFocusManager.this.start();
            return null;
        }
    }

    static {
        ArrayList arrayList = new ArrayList(2);
        FOCUS_MODES_CALLING_AF = arrayList;
        arrayList.add("auto");
        arrayList.add("macro");
    }

    public AutoFocusManager(Context context, Camera camera) {
        this.camera = camera;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        String focusMode = camera.getParameters().getFocusMode();
        boolean z2 = defaultSharedPreferences.getBoolean("preferences_auto_focus", true) && FOCUS_MODES_CALLING_AF.contains(focusMode);
        this.useAutoFocus = z2;
        Log.i(TAG, "Current focus mode '" + focusMode + "'; use auto focus? " + z2);
        start();
    }

    public final synchronized void autoFocusAgainLater() {
        if (!this.stopped && this.outstandingTask == null) {
            AutoFocusTask autoFocusTask = new AutoFocusTask();
            try {
                autoFocusTask.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Object[0]);
                this.outstandingTask = autoFocusTask;
            } catch (RejectedExecutionException e2) {
                Log.w(TAG, "Could not request auto focus", e2);
            }
        }
    }

    @Override // android.hardware.Camera.AutoFocusCallback
    public final synchronized void onAutoFocus(boolean z2, Camera camera) {
        this.focusing = false;
        autoFocusAgainLater();
    }

    public final synchronized void start() {
        this.stopped = false;
        if (this.useAutoFocus) {
            this.outstandingTask = null;
            if (!this.focusing) {
                try {
                    this.camera.autoFocus(this);
                    this.focusing = true;
                } catch (RuntimeException e2) {
                    Log.w(TAG, "Unexpected exception while focusing", e2);
                    autoFocusAgainLater();
                }
            }
        }
    }

    public final synchronized void stop() {
        this.stopped = true;
        if (this.useAutoFocus) {
            synchronized (this) {
                try {
                    AutoFocusTask autoFocusTask = this.outstandingTask;
                    if (autoFocusTask != null) {
                        if (autoFocusTask.getStatus() != AsyncTask.Status.FINISHED) {
                            this.outstandingTask.cancel(true);
                        }
                        this.outstandingTask = null;
                    }
                    try {
                        this.focusing = false;
                        this.camera.cancelAutoFocus();
                    } catch (RuntimeException e2) {
                        Log.w(TAG, "Unexpected exception while cancelling focusing", e2);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
