package org.maplibre.android.maps.renderer;

import android.content.Context;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import org.maplibre.android.LibraryLoader;
import org.maplibre.android.log.Logger;
import org.maplibre.android.maps.MapLibreMap;
import org.maplibre.android.maps.MapLibreMapOptions;

/* JADX INFO: loaded from: classes21.dex */
@Keep
public abstract class MapRenderer implements MapRendererScheduler {
    private static final String TAG = "Mbgl-MapRenderer";
    private MapLibreMap.OnFpsChangedListener onFpsChangedListener;
    private long timeElapsed;
    private long nativePtr = 0;
    private double expectedRenderTime = 0.0d;

    public enum RenderingRefreshMode {
        WHEN_DIRTY,
        CONTINUOUS
    }

    static {
        LibraryLoader.load();
    }

    public MapRenderer(@NonNull Context context, String str) {
        nativeInitialize(this, context.getResources().getDisplayMetrics().density, str);
    }

    public static MapRenderer create(MapLibreMapOptions mapLibreMapOptions, @NonNull Context context, Runnable runnable) {
        String str = mapLibreMapOptions.localIdeographFontFamilyEnabled ? mapLibreMapOptions.localIdeographFontFamily : null;
        return mapLibreMapOptions.textureMode ? MapRendererFactory.newTextureViewMapRenderer(context, new TextureView(context), str, mapLibreMapOptions.translucentTextureSurface, runnable) : MapRendererFactory.newSurfaceViewMapRenderer(context, str, mapLibreMapOptions.zMediaOverlay, runnable);
    }

    private native void nativeInitialize(MapRenderer mapRenderer, float f2, String str);

    private native void nativeOnSurfaceChanged(int i2, int i3);

    private native void nativeOnSurfaceCreated(Surface surface);

    private native void nativeOnSurfaceDestroyed();

    private native void nativeRender();

    private native void nativeSetSwapBehaviorFlush(boolean z2);

    private void updateFps() {
        long jNanoTime = System.nanoTime();
        if (this.timeElapsed > 0) {
            throw null;
        }
        this.timeElapsed = jNanoTime;
    }

    @CallSuper
    public native void finalize() throws Throwable;

    public abstract RenderingRefreshMode getRenderingRefreshMode();

    public abstract View getView();

    public native void nativeReset();

    public void onDestroy() {
    }

    @CallSuper
    public void onDrawFrame() {
        long jNanoTime = System.nanoTime();
        try {
            nativeRender();
        } catch (Error e2) {
            Logger.e(TAG, e2.getMessage());
        }
        double dNanoTime = System.nanoTime() - jNanoTime;
        double d2 = this.expectedRenderTime;
        if (dNanoTime < d2) {
            try {
                Thread.sleep((long) ((d2 - dNanoTime) / 1000000.0d));
            } catch (InterruptedException e3) {
                Logger.e(TAG, e3.getMessage());
            }
        }
    }

    public void onPause() {
    }

    public void onResume() {
    }

    public void onStart() {
    }

    public void onStop() {
    }

    @CallSuper
    public void onSurfaceChanged(int i2, int i3) {
        nativeOnSurfaceChanged(i2, i3);
    }

    @CallSuper
    public void onSurfaceCreated(Surface surface) {
        nativeOnSurfaceCreated(surface);
    }

    @CallSuper
    public void onSurfaceDestroyed() {
        nativeOnSurfaceDestroyed();
    }

    @CallSuper
    public void queueEvent(MapRendererRunnable mapRendererRunnable) {
        queueEvent((Runnable) mapRendererRunnable);
    }

    public void setMaximumFps(int i2) {
        if (i2 <= 0) {
            return;
        }
        this.expectedRenderTime = 1.0E9d / ((double) i2);
    }

    public void setOnFpsChangedListener(MapLibreMap.OnFpsChangedListener onFpsChangedListener) {
    }

    public abstract void setRenderingRefreshMode(RenderingRefreshMode renderingRefreshMode);

    public void setSwapBehaviorFlush(boolean z2) {
        nativeSetSwapBehaviorFlush(z2);
    }
}
