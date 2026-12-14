package org.maplibre.android.maps.renderer;

import android.content.Context;
import android.view.TextureView;
import androidx.annotation.NonNull;
import org.maplibre.android.maps.renderer.surfaceview.SurfaceViewMapRenderer;
import org.maplibre.android.maps.renderer.textureview.TextureViewMapRenderer;

/* JADX INFO: loaded from: classes21.dex */
public final class RendererStrategy {
    private RendererStrategy() {
    }

    public static void attachTextureRenderThread(@NonNull TextureView textureView, @NonNull TextureViewMapRenderer textureViewMapRenderer) {
        OpenGLRendererStrategy.attachTextureRenderThread(textureView, textureViewMapRenderer);
    }

    public static SurfaceViewMapRenderer createSurfaceViewRenderer(@NonNull Context context, String str, boolean z2, Runnable runnable) {
        return OpenGLRendererStrategy.createSurfaceViewRenderer(context, str, z2, runnable);
    }
}
