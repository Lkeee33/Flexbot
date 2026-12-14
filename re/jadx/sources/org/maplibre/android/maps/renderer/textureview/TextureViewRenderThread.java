package org.maplibre.android.maps.renderer.textureview;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes21.dex */
public abstract class TextureViewRenderThread extends Thread implements TextureView.SurfaceTextureListener {
    protected static final String TAG = "Mbgl-TextureViewRenderThread";
    public boolean destroySurface;
    public boolean exited;
    public boolean hasNativeSurface;
    public int height;

    @NonNull
    public final TextureViewMapRenderer mapRenderer;
    public boolean paused;
    public boolean requestRender;
    public boolean shouldExit;
    public boolean sizeChanged;

    @Nullable
    public SurfaceTexture surfaceTexture;
    public int width;
    public final Object lock = new Object();
    public final LinkedList<Runnable> eventQueue = new LinkedList<>();

    @UiThread
    public TextureViewRenderThread(@NonNull TextureView textureView, @NonNull TextureViewMapRenderer textureViewMapRenderer) {
        textureView.setOpaque(!textureViewMapRenderer.translucentSurface);
        textureView.setSurfaceTextureListener(this);
        this.mapRenderer = textureViewMapRenderer;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    @UiThread
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i2, int i3) {
        synchronized (this.lock) {
            this.surfaceTexture = surfaceTexture;
            this.width = i2;
            this.height = i3;
            this.requestRender = true;
            this.lock.notifyAll();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    @UiThread
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        synchronized (this.lock) {
            this.surfaceTexture = null;
            this.destroySurface = true;
            this.requestRender = false;
            this.lock.notifyAll();
            while (this.hasNativeSurface && !this.exited) {
                try {
                    this.lock.wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    @UiThread
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i2, int i3) {
        synchronized (this.lock) {
            this.width = i2;
            this.height = i3;
            this.sizeChanged = true;
            this.requestRender = true;
            this.lock.notifyAll();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    @UiThread
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
