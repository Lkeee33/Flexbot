package org.maplibre.android.maps.renderer;

import android.content.Context;
import android.view.Surface;
import android.view.TextureView;
import androidx.annotation.NonNull;
import org.maplibre.android.maps.renderer.egl.EGLConfigChooser;
import org.maplibre.android.maps.renderer.egl.EGLContextFactory;
import org.maplibre.android.maps.renderer.egl.EGLWindowSurfaceFactory;
import org.maplibre.android.maps.renderer.surfaceview.GLSurfaceViewMapRenderer;
import org.maplibre.android.maps.renderer.surfaceview.MapLibreGLSurfaceView;
import org.maplibre.android.maps.renderer.surfaceview.SurfaceViewMapRenderer;
import org.maplibre.android.maps.renderer.textureview.GLTextureViewRenderThread;
import org.maplibre.android.maps.renderer.textureview.TextureViewMapRenderer;

/* JADX INFO: loaded from: classes21.dex */
public final class OpenGLRendererStrategy {
    private OpenGLRendererStrategy() {
    }

    public static void attachTextureRenderThread(@NonNull TextureView textureView, @NonNull TextureViewMapRenderer textureViewMapRenderer) {
        GLTextureViewRenderThread gLTextureViewRenderThread = new GLTextureViewRenderThread(textureView, textureViewMapRenderer);
        textureViewMapRenderer.renderThread = gLTextureViewRenderThread;
        gLTextureViewRenderThread.setName("TextureViewRenderer");
        textureViewMapRenderer.renderThread.start();
    }

    public static SurfaceViewMapRenderer createSurfaceViewRenderer(@NonNull Context context, String str, boolean z2, Runnable runnable) {
        MapLibreGLSurfaceView mapLibreGLSurfaceView = new MapLibreGLSurfaceView(context);
        mapLibreGLSurfaceView.setZOrderMediaOverlay(z2);
        return new GLSurfaceViewMapRenderer(context, mapLibreGLSurfaceView, str, runnable) { // from class: org.maplibre.android.maps.renderer.OpenGLRendererStrategy.1
            public final /* synthetic */ Runnable val$initCallback;

            {
                this.val$initCallback = runnable;
                mapLibreGLSurfaceView.setEGLContextFactory(new EGLContextFactory());
                mapLibreGLSurfaceView.setEGLWindowSurfaceFactory(new EGLWindowSurfaceFactory());
                mapLibreGLSurfaceView.setEGLConfigChooser(new EGLConfigChooser());
                mapLibreGLSurfaceView.setRenderer(this);
                mapLibreGLSurfaceView.setRenderingRefreshMode(MapRenderer.RenderingRefreshMode.WHEN_DIRTY);
                mapLibreGLSurfaceView.setPreserveEGLContextOnPause(true);
            }

            @Override // org.maplibre.android.maps.renderer.MapRenderer
            public final void onSurfaceCreated(Surface surface) {
                this.val$initCallback.run();
                super.onSurfaceCreated(surface);
            }
        };
    }
}
