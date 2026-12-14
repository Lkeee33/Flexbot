package org.maplibre.android.maps.renderer.textureview;

import android.view.TextureView;
import android.view.View;
import org.maplibre.android.maps.renderer.MapRenderer;

/* JADX INFO: loaded from: classes21.dex */
public class TextureViewMapRenderer extends MapRenderer {
    public GLTextureViewRenderThread renderThread;
    public TextureView textureView;
    public boolean translucentSurface;

    @Override // org.maplibre.android.maps.renderer.MapRenderer
    public final MapRenderer.RenderingRefreshMode getRenderingRefreshMode() {
        throw new RuntimeException("getRenderingRefreshMode is not supported for TextureViewMapRenderer. Use SurfaceViewMapRenderer to set the rendering refresh mode.");
    }

    @Override // org.maplibre.android.maps.renderer.MapRenderer
    public final View getView() {
        return this.textureView;
    }

    @Override // org.maplibre.android.maps.renderer.MapRenderer
    public final void onDestroy() {
        GLTextureViewRenderThread gLTextureViewRenderThread = this.renderThread;
        synchronized (gLTextureViewRenderThread.lock) {
            gLTextureViewRenderThread.shouldExit = true;
            gLTextureViewRenderThread.lock.notifyAll();
            while (!gLTextureViewRenderThread.exited) {
                try {
                    gLTextureViewRenderThread.lock.wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    @Override // org.maplibre.android.maps.renderer.MapRenderer
    public final void onStart() {
        GLTextureViewRenderThread gLTextureViewRenderThread = this.renderThread;
        synchronized (gLTextureViewRenderThread.lock) {
            gLTextureViewRenderThread.paused = false;
            gLTextureViewRenderThread.lock.notifyAll();
        }
    }

    @Override // org.maplibre.android.maps.renderer.MapRenderer
    public final void onStop() {
        GLTextureViewRenderThread gLTextureViewRenderThread = this.renderThread;
        synchronized (gLTextureViewRenderThread.lock) {
            gLTextureViewRenderThread.paused = true;
            gLTextureViewRenderThread.lock.notifyAll();
        }
    }

    @Override // org.maplibre.android.maps.renderer.MapRendererScheduler
    public final void queueEvent(Runnable runnable) {
        GLTextureViewRenderThread gLTextureViewRenderThread = this.renderThread;
        if (runnable == null) {
            gLTextureViewRenderThread.getClass();
            throw new IllegalArgumentException("runnable must not be null");
        }
        synchronized (gLTextureViewRenderThread.lock) {
            gLTextureViewRenderThread.eventQueue.add(runnable);
            gLTextureViewRenderThread.lock.notifyAll();
        }
    }

    @Override // org.maplibre.android.maps.renderer.MapRendererScheduler
    public final void requestRender() {
        GLTextureViewRenderThread gLTextureViewRenderThread = this.renderThread;
        synchronized (gLTextureViewRenderThread.lock) {
            gLTextureViewRenderThread.requestRender = true;
            gLTextureViewRenderThread.lock.notifyAll();
        }
    }

    @Override // org.maplibre.android.maps.renderer.MapRenderer
    public final void setRenderingRefreshMode(MapRenderer.RenderingRefreshMode renderingRefreshMode) {
        throw new RuntimeException("setRenderingRefreshMode is not supported for TextureViewMapRenderer. Use SurfaceViewMapRenderer to set the rendering refresh mode.");
    }

    @Override // org.maplibre.android.maps.renderer.MapRendererScheduler
    public final void waitForEmpty() {
        GLTextureViewRenderThread gLTextureViewRenderThread = this.renderThread;
        synchronized (gLTextureViewRenderThread.lock) {
            while (!gLTextureViewRenderThread.eventQueue.isEmpty()) {
                try {
                    gLTextureViewRenderThread.lock.wait(0L);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }
}
