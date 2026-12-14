package org.maplibre.android.maps.renderer;

import android.content.Context;
import android.view.Surface;
import android.view.TextureView;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import org.maplibre.android.maps.renderer.surfaceview.SurfaceViewMapRenderer;
import org.maplibre.android.maps.renderer.textureview.TextureViewMapRenderer;

/* JADX INFO: loaded from: classes21.dex */
@Keep
public final class MapRendererFactory {
    private MapRendererFactory() {
    }

    public static SurfaceViewMapRenderer newSurfaceViewMapRenderer(@NonNull Context context, String str, boolean z2, Runnable runnable) {
        return RendererStrategy.createSurfaceViewRenderer(context, str, z2, runnable);
    }

    public static TextureViewMapRenderer newTextureViewMapRenderer(@NonNull Context context, TextureView textureView, String str, boolean z2, Runnable runnable) {
        TextureViewMapRenderer textureViewMapRenderer = new TextureViewMapRenderer(context, textureView, str, z2, runnable) { // from class: org.maplibre.android.maps.renderer.MapRendererFactory.1
            public final /* synthetic */ Runnable val$initCallback;

            {
                this.val$initCallback = runnable;
                this.textureView = textureView;
                this.translucentSurface = z2;
            }

            @Override // org.maplibre.android.maps.renderer.MapRenderer
            public final void onSurfaceCreated(Surface surface) {
                this.val$initCallback.run();
                super.onSurfaceCreated(surface);
            }
        };
        RendererStrategy.attachTextureRenderThread(textureView, textureViewMapRenderer);
        return textureViewMapRenderer;
    }
}
