package org.maplibre.android.maps.renderer.surfaceview;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import org.maplibre.android.maps.renderer.MapRenderer;

/* JADX INFO: loaded from: classes21.dex */
public class SurfaceViewMapRenderer extends MapRenderer {

    @NonNull
    public final MapLibreGLSurfaceView surfaceView;

    /* JADX INFO: renamed from: org.maplibre.android.maps.renderer.surfaceview.SurfaceViewMapRenderer$1, reason: invalid class name */
    public final class AnonymousClass1 implements MapLibreSurfaceView.OnSurfaceViewDetachedListener {
        public AnonymousClass1() {
        }
    }

    public SurfaceViewMapRenderer(Context context, MapLibreGLSurfaceView mapLibreGLSurfaceView, String str) {
        super(context, str);
        this.surfaceView = mapLibreGLSurfaceView;
        mapLibreGLSurfaceView.setDetachedListener(new AnonymousClass1());
    }

    @Override // org.maplibre.android.maps.renderer.MapRenderer
    public final MapRenderer.RenderingRefreshMode getRenderingRefreshMode() {
        MapRenderer.RenderingRefreshMode renderingRefreshMode;
        MapLibreGLSurfaceView.GLThread gLThread = this.surfaceView.renderThread;
        synchronized (gLThread.renderThreadManager) {
            renderingRefreshMode = gLThread.renderMode;
        }
        return renderingRefreshMode;
    }

    @Override // org.maplibre.android.maps.renderer.MapRenderer
    public final View getView() {
        return this.surfaceView;
    }

    @Override // org.maplibre.android.maps.renderer.MapRenderer
    public final void onStart() {
        MapLibreGLSurfaceView.GLThread gLThread = this.surfaceView.renderThread;
        synchronized (gLThread.renderThreadManager) {
            gLThread.requestPaused = false;
            gLThread.requestRender = true;
            gLThread.renderComplete = false;
            gLThread.renderThreadManager.notifyAll();
            while (!gLThread.exited && gLThread.paused && !gLThread.renderComplete) {
                try {
                    gLThread.renderThreadManager.wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    @Override // org.maplibre.android.maps.renderer.MapRenderer
    public final void onStop() {
        MapLibreGLSurfaceView.GLThread gLThread = this.surfaceView.renderThread;
        synchronized (gLThread.renderThreadManager) {
            gLThread.requestPaused = true;
            gLThread.renderThreadManager.notifyAll();
            while (!gLThread.exited && !gLThread.paused) {
                try {
                    gLThread.renderThreadManager.wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    @Override // org.maplibre.android.maps.renderer.MapRendererScheduler
    public final void queueEvent(Runnable runnable) {
        MapLibreGLSurfaceView.GLThread gLThread = this.surfaceView.renderThread;
        synchronized (gLThread.renderThreadManager) {
            gLThread.eventQueue.add(runnable);
            gLThread.renderThreadManager.notifyAll();
        }
    }

    @Override // org.maplibre.android.maps.renderer.MapRendererScheduler
    public final void requestRender() {
        MapLibreGLSurfaceView.GLThread gLThread = this.surfaceView.renderThread;
        synchronized (gLThread.renderThreadManager) {
            gLThread.requestRender = true;
            gLThread.renderThreadManager.notifyAll();
        }
    }

    @Override // org.maplibre.android.maps.renderer.MapRenderer
    public final void setRenderingRefreshMode(MapRenderer.RenderingRefreshMode renderingRefreshMode) {
        this.surfaceView.setRenderingRefreshMode(renderingRefreshMode);
    }

    @Override // org.maplibre.android.maps.renderer.MapRendererScheduler
    public final void waitForEmpty() {
        MapLibreGLSurfaceView.GLThread gLThread = this.surfaceView.renderThread;
        synchronized (gLThread.renderThreadManager) {
            while (!gLThread.eventQueue.isEmpty()) {
                try {
                    gLThread.renderThreadManager.wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }
}
