package org.maplibre.android.maps.renderer.surfaceview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import androidx.annotation.NonNull;
import com.scandit.datacapture.id.internal.module.isomdl.IsoMdlBleReader$$ExternalSyntheticLambda1;
import java.util.ArrayList;
import org.maplibre.android.maps.renderer.MapRenderer;

/* JADX INFO: loaded from: classes21.dex */
public abstract class MapLibreSurfaceView extends SurfaceView implements SurfaceHolder.Callback2 {
    protected static final String TAG = "MapLibreSurfaceView";
    public boolean detached;
    public OnSurfaceViewDetachedListener detachedListener;
    public MapLibreGLSurfaceView.GLThread renderThread;
    public final RenderThreadManager renderThreadManager;
    public SurfaceViewMapRenderer renderer;

    public interface OnSurfaceViewDetachedListener {
    }

    public static abstract class RenderThread extends Thread {
        public boolean exited;
        public boolean hasSurface;
        public boolean paused;
        public boolean renderComplete;
        public final RenderThreadManager renderThreadManager;
        public boolean requestPaused;
        public boolean shouldExit;
        public boolean waitingForSurface = true;
        public final ArrayList<Runnable> eventQueue = new ArrayList<>();
        public boolean sizeChanged = true;
        public IsoMdlBleReader$$ExternalSyntheticLambda1 finishDrawingRunnable = null;
        public int width = 0;
        public int height = 0;
        public boolean requestRender = true;
        public MapRenderer.RenderingRefreshMode renderMode = MapRenderer.RenderingRefreshMode.WHEN_DIRTY;
        public boolean wantRenderNotification = false;

        public RenderThread(RenderThreadManager renderThreadManager) {
            this.renderThreadManager = renderThreadManager;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$requestRenderAndNotify$0(Runnable runnable, Runnable runnable2) {
            if (runnable != null) {
                runnable.run();
            }
            if (runnable2 != null) {
                runnable2.run();
            }
        }

        public abstract void guardedRun() throws InterruptedException;

        public final void requestExitAndWait() {
            synchronized (this.renderThreadManager) {
                this.shouldExit = true;
                this.renderThreadManager.notifyAll();
                while (!this.exited && isAlive()) {
                    try {
                        this.renderThreadManager.wait(100L);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            RenderThreadManager renderThreadManager = this.renderThreadManager;
            setName("RenderThread " + getId());
            try {
                guardedRun();
            } catch (InterruptedException unused) {
            } finally {
                renderThreadManager.threadExiting(this);
            }
        }
    }

    public static class RenderThreadManager {
        public final synchronized void threadExiting(RenderThread renderThread) {
            renderThread.exited = true;
            notifyAll();
        }
    }

    public MapLibreSurfaceView(Context context) {
        super(context);
        this.renderThreadManager = new RenderThreadManager();
        SurfaceHolder holder = getHolder();
        holder.setFormat(-2);
        holder.addCallback(this);
    }

    public MapLibreSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.renderThreadManager = new RenderThreadManager();
        SurfaceHolder holder = getHolder();
        holder.setFormat(-2);
        holder.addCallback(this);
    }

    public abstract void createRenderThread();

    public final void finalize() throws Throwable {
        try {
            MapLibreGLSurfaceView.GLThread gLThread = this.renderThread;
            if (gLThread != null && gLThread.isAlive()) {
                this.renderThread.requestExitAndWait();
            }
        } finally {
            super.finalize();
        }
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onAttachedToWindow() {
        MapRenderer.RenderingRefreshMode renderingRefreshMode;
        super.onAttachedToWindow();
        if (this.detached && this.renderer != null) {
            MapRenderer.RenderingRefreshMode renderingRefreshMode2 = MapRenderer.RenderingRefreshMode.WHEN_DIRTY;
            MapLibreGLSurfaceView.GLThread gLThread = this.renderThread;
            if (gLThread != null) {
                synchronized (gLThread.renderThreadManager) {
                    renderingRefreshMode = gLThread.renderMode;
                }
            } else {
                renderingRefreshMode = renderingRefreshMode2;
            }
            createRenderThread();
            if (renderingRefreshMode != renderingRefreshMode2) {
                MapLibreGLSurfaceView.GLThread gLThread2 = this.renderThread;
                synchronized (gLThread2.renderThreadManager) {
                    gLThread2.renderMode = renderingRefreshMode;
                    gLThread2.renderThreadManager.notifyAll();
                }
            }
            this.renderThread.start();
        }
        this.detached = false;
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onDetachedFromWindow() {
        OnSurfaceViewDetachedListener onSurfaceViewDetachedListener = this.detachedListener;
        if (onSurfaceViewDetachedListener != null) {
            SurfaceViewMapRenderer.this.nativeReset();
        }
        MapLibreGLSurfaceView.GLThread gLThread = this.renderThread;
        if (gLThread != null && gLThread.isAlive()) {
            this.renderThread.requestExitAndWait();
        }
        this.detached = true;
        super.onDetachedFromWindow();
    }

    public void setDetachedListener(@NonNull OnSurfaceViewDetachedListener onSurfaceViewDetachedListener) {
        if (this.detachedListener != null) {
            throw new IllegalArgumentException("Detached from window listener has been already set.");
        }
        this.detachedListener = onSurfaceViewDetachedListener;
    }

    public void setRenderer(SurfaceViewMapRenderer surfaceViewMapRenderer) {
        if (this.renderThread != null) {
            throw new IllegalStateException("setRenderer has already been called for this instance.");
        }
        this.renderer = surfaceViewMapRenderer;
        createRenderThread();
        this.renderThread.start();
    }

    public void setRenderingRefreshMode(MapRenderer.RenderingRefreshMode renderingRefreshMode) {
        MapLibreGLSurfaceView.GLThread gLThread = this.renderThread;
        synchronized (gLThread.renderThreadManager) {
            gLThread.renderMode = renderingRefreshMode;
            gLThread.renderThreadManager.notifyAll();
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
        MapLibreGLSurfaceView.GLThread gLThread = this.renderThread;
        synchronized (gLThread.renderThreadManager) {
            try {
                gLThread.width = i3;
                gLThread.height = i4;
                gLThread.sizeChanged = true;
                gLThread.requestRender = true;
                gLThread.renderComplete = false;
                if (Thread.currentThread() == gLThread) {
                    return;
                }
                gLThread.renderThreadManager.notifyAll();
                while (!gLThread.exited && !gLThread.paused && !gLThread.renderComplete && gLThread.haveEglContext && gLThread.haveEglSurface && gLThread.readyToDraw()) {
                    try {
                        gLThread.renderThreadManager.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        MapLibreGLSurfaceView.GLThread gLThread = this.renderThread;
        synchronized (gLThread.renderThreadManager) {
            gLThread.hasSurface = true;
            gLThread.finishedCreatingEglSurface = false;
            gLThread.renderThreadManager.notifyAll();
            while (gLThread.waitingForSurface && !gLThread.finishedCreatingEglSurface && !gLThread.exited) {
                try {
                    gLThread.renderThreadManager.wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        MapLibreGLSurfaceView.GLThread gLThread = this.renderThread;
        synchronized (gLThread.renderThreadManager) {
            gLThread.hasSurface = false;
            gLThread.renderThreadManager.notifyAll();
            while (!gLThread.exited && !gLThread.waitingForSurface) {
                try {
                    gLThread.renderThreadManager.wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    @Override // android.view.SurfaceHolder.Callback2
    @Deprecated
    public final void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
    }

    @Override // android.view.SurfaceHolder.Callback2
    public final void surfaceRedrawNeededAsync(SurfaceHolder surfaceHolder, Runnable runnable) {
        MapLibreGLSurfaceView.GLThread gLThread = this.renderThread;
        if (gLThread != null) {
            synchronized (gLThread.renderThreadManager) {
                try {
                    if (Thread.currentThread() == gLThread) {
                        return;
                    }
                    gLThread.wantRenderNotification = true;
                    gLThread.requestRender = true;
                    gLThread.renderComplete = false;
                    gLThread.finishDrawingRunnable = new IsoMdlBleReader$$ExternalSyntheticLambda1(2, gLThread.finishDrawingRunnable, runnable);
                    gLThread.renderThreadManager.notifyAll();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
