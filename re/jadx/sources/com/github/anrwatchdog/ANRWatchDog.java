package com.github.anrwatchdog;

import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

/* JADX INFO: loaded from: classes5.dex */
public class ANRWatchDog extends Thread {
    private static final int DEFAULT_ANR_TIMEOUT = 5000;
    public final ANRInterceptor _anrInterceptor;
    public ANRListener _anrListener;
    public final InterruptionListener _interruptionListener;
    public String _namePrefix;
    public volatile boolean _reported;
    public volatile long _tick;
    public final AnonymousClass4 _ticker;
    public final int _timeoutInterval;
    public final Handler _uiHandler;
    private static final ANRListener DEFAULT_ANR_LISTENER = new ANRListener() { // from class: com.github.anrwatchdog.ANRWatchDog.1
        @Override // com.github.anrwatchdog.ANRWatchDog.ANRListener
        public final void onAppNotResponding(ANRError aNRError) {
            throw aNRError;
        }
    };
    private static final ANRInterceptor DEFAULT_ANR_INTERCEPTOR = new ANRInterceptor() { // from class: com.github.anrwatchdog.ANRWatchDog.2
    };
    private static final InterruptionListener DEFAULT_INTERRUPTION_LISTENER = new InterruptionListener() { // from class: com.github.anrwatchdog.ANRWatchDog.3
    };

    public interface ANRInterceptor {
    }

    public interface ANRListener {
        void onAppNotResponding(ANRError aNRError);
    }

    public interface InterruptionListener {
    }

    public ANRWatchDog() {
        this(0);
    }

    /* JADX WARN: Type inference failed for: r3v7, types: [com.github.anrwatchdog.ANRWatchDog$4] */
    public ANRWatchDog(int i2) {
        this._anrListener = DEFAULT_ANR_LISTENER;
        this._anrInterceptor = DEFAULT_ANR_INTERCEPTOR;
        this._interruptionListener = DEFAULT_INTERRUPTION_LISTENER;
        this._uiHandler = new Handler(Looper.getMainLooper());
        this._namePrefix = "";
        this._tick = 0L;
        this._reported = false;
        this._ticker = new Runnable() { // from class: com.github.anrwatchdog.ANRWatchDog.4
            @Override // java.lang.Runnable
            public final void run() {
                ANRWatchDog aNRWatchDog = ANRWatchDog.this;
                aNRWatchDog._tick = 0L;
                aNRWatchDog._reported = false;
            }
        };
        this._timeoutInterval = 5000;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        setName("|ANR-WatchDog|");
        long j2 = this._timeoutInterval;
        while (!isInterrupted()) {
            boolean z2 = this._tick == 0;
            this._tick += j2;
            if (z2) {
                this._uiHandler.post(this._ticker);
            }
            try {
                Thread.sleep(j2);
                if (this._tick != 0 && !this._reported) {
                    if (Debug.isDebuggerConnected() || Debug.waitingForDebugger()) {
                        Log.w("ANRWatchdog", "An ANR was detected but ignored because the debugger is connected (you can prevent this with setIgnoreDebugger(true))");
                        this._reported = true;
                    } else {
                        this._anrInterceptor.getClass();
                        this._anrListener.onAppNotResponding(this._namePrefix != null ? ANRError.New(this._tick, this._namePrefix, false) : ANRError.NewMainOnly(this._tick));
                        j2 = this._timeoutInterval;
                        this._reported = true;
                    }
                }
            } catch (InterruptedException e2) {
                ((AnonymousClass3) this._interruptionListener).getClass();
                Log.w("ANRWatchdog", "Interrupted: " + e2.getMessage());
                return;
            }
        }
    }

    public final void setANRListener(ANRListener aNRListener) {
        if (aNRListener == null) {
            this._anrListener = DEFAULT_ANR_LISTENER;
        } else {
            this._anrListener = aNRListener;
        }
    }
}
