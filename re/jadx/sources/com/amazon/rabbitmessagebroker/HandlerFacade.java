package com.amazon.rabbitmessagebroker;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;

/* JADX INFO: loaded from: classes17.dex */
class HandlerFacade {
    private volatile Handler handler;
    private final HandlerFactory handlerFactory;
    private volatile HandlerThread handlerThread;
    private final HandlerThreadFactory handlerThreadFactory;
    private final Object lock;
    private final String name;

    public interface HandlerFactory {
        Handler create(Looper looper);
    }

    public interface HandlerThreadFactory {
        HandlerThread create(String str);
    }

    public HandlerFacade(String str) {
        this(str, new HandlerFacade$$ExternalSyntheticLambda0(), new HandlerFacade$$ExternalSyntheticLambda1());
    }

    public HandlerFacade(String str, HandlerFactory handlerFactory, HandlerThreadFactory handlerThreadFactory) {
        this.lock = new Object();
        this.name = str;
        this.handlerFactory = handlerFactory;
        this.handlerThreadFactory = handlerThreadFactory;
    }

    private void maybeStartNew() {
        synchronized (this.lock) {
            try {
                if (this.handlerThread == null) {
                    this.handlerThread = this.handlerThreadFactory.create(this.name);
                    this.handlerThread.start();
                    this.handler = this.handlerFactory.create(this.handlerThread.getLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void postDelayed(Runnable runnable, long j2) {
        synchronized (this.lock) {
            maybeStartNew();
            this.handler.postDelayed(runnable, j2);
        }
    }

    public void removeAllCallbacks() {
        synchronized (this.lock) {
            try {
                if (this.handler != null) {
                    this.handler.removeCallbacksAndMessages(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void removeCallbacks(Runnable runnable) {
        synchronized (this.lock) {
            try {
                if (this.handler != null && runnable != null) {
                    this.handler.removeCallbacks(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void stop() {
        synchronized (this.lock) {
            try {
                if (this.handlerThread != null) {
                    this.handlerThread.quitSafely();
                    this.handlerThread = null;
                    this.handler = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
