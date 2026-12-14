package org.maplibre.android.maps.renderer.textureview;

import android.view.TextureView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import java.lang.ref.WeakReference;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import org.maplibre.android.log.Logger;
import org.maplibre.android.maps.renderer.egl.EGLConfigChooser;

/* JADX INFO: loaded from: classes21.dex */
public final class GLTextureViewRenderThread extends TextureViewRenderThread {
    public boolean destroyContext;

    @NonNull
    public final EGLHolder eglHolder;

    public static class EGLHolder {
        private static final int EGL_CONTEXT_CLIENT_VERSION = 12440;
        public EGL10 egl;

        @Nullable
        public EGLConfig eglConfig;
        public final WeakReference<TextureView> textureViewWeakRef;
        public final boolean translucentSurface;
        public EGLDisplay eglDisplay = EGL10.EGL_NO_DISPLAY;
        public EGLContext eglContext = EGL10.EGL_NO_CONTEXT;
        public EGLSurface eglSurface = EGL10.EGL_NO_SURFACE;

        public EGLHolder(WeakReference<TextureView> weakReference, boolean z2) {
            this.textureViewWeakRef = weakReference;
            this.translucentSurface = z2;
        }

        public final void cleanup() {
            destroySurface();
            destroyContext();
            EGLDisplay eGLDisplay = this.eglDisplay;
            EGLDisplay eGLDisplay2 = EGL10.EGL_NO_DISPLAY;
            if (eGLDisplay == eGLDisplay2) {
                return;
            }
            if (!this.egl.eglTerminate(eGLDisplay)) {
                Logger.w("Mbgl-TextureViewRenderThread", String.format("Could not terminate egl. Display %s", this.eglDisplay));
            }
            this.eglDisplay = eGLDisplay2;
        }

        public final boolean createSurface() {
            destroySurface();
            TextureView textureView = this.textureViewWeakRef.get();
            EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
            if (textureView == null || textureView.getSurfaceTexture() == null) {
                this.eglSurface = eGLSurface;
            } else {
                this.eglSurface = this.egl.eglCreateWindowSurface(this.eglDisplay, this.eglConfig, textureView.getSurfaceTexture(), new int[]{12344});
            }
            EGLSurface eGLSurface2 = this.eglSurface;
            if (eGLSurface2 == null || eGLSurface2 == eGLSurface) {
                if (this.egl.eglGetError() == 12299) {
                    Logger.e("Mbgl-TextureViewRenderThread", "createWindowSurface returned EGL_BAD_NATIVE_WINDOW.");
                }
                return false;
            }
            if (this.egl.eglMakeCurrent(this.eglDisplay, eGLSurface2, eGLSurface2, this.eglContext)) {
                return true;
            }
            Logger.w("Mbgl-TextureViewRenderThread", "eglMakeCurrent: " + this.egl.eglGetError());
            return false;
        }

        public final void destroyContext() {
            EGLContext eGLContext = this.eglContext;
            EGLContext eGLContext2 = EGL10.EGL_NO_CONTEXT;
            if (eGLContext == eGLContext2) {
                return;
            }
            if (!this.egl.eglDestroyContext(this.eglDisplay, eGLContext)) {
                Logger.w("Mbgl-TextureViewRenderThread", String.format("Could not destroy egl context. Display %s, Context %s", this.eglDisplay, this.eglContext));
            }
            this.eglContext = eGLContext2;
        }

        public final void destroySurface() {
            EGLSurface eGLSurface = this.eglSurface;
            EGLSurface eGLSurface2 = EGL10.EGL_NO_SURFACE;
            if (eGLSurface == eGLSurface2) {
                return;
            }
            if (!this.egl.eglDestroySurface(this.eglDisplay, eGLSurface)) {
                Logger.w("Mbgl-TextureViewRenderThread", String.format("Could not destroy egl surface. Display %s, Surface %s", this.eglDisplay, this.eglSurface));
            }
            this.eglSurface = eGLSurface2;
        }

        public final void prepare() {
            EGL10 egl10 = (EGL10) EGLContext.getEGL();
            this.egl = egl10;
            EGLDisplay eGLDisplay = this.eglDisplay;
            EGLDisplay eGLDisplay2 = EGL10.EGL_NO_DISPLAY;
            if (eGLDisplay == eGLDisplay2) {
                EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
                this.eglDisplay = eGLDisplayEglGetDisplay;
                if (eGLDisplayEglGetDisplay == eGLDisplay2) {
                    throw new RuntimeException("eglGetDisplay failed");
                }
                if (!this.egl.eglInitialize(eGLDisplayEglGetDisplay, new int[2])) {
                    throw new RuntimeException("eglInitialize failed");
                }
            }
            WeakReference<TextureView> weakReference = this.textureViewWeakRef;
            EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
            if (weakReference == null) {
                this.eglConfig = null;
                this.eglContext = eGLContext;
            } else if (this.eglContext == eGLContext) {
                EGLConfig eGLConfigChooseConfig = new EGLConfigChooser(this.translucentSurface).chooseConfig(this.egl, this.eglDisplay);
                this.eglConfig = eGLConfigChooseConfig;
                this.eglContext = this.egl.eglCreateContext(this.eglDisplay, eGLConfigChooseConfig, eGLContext, new int[]{EGL_CONTEXT_CLIENT_VERSION, 2, 12344});
            }
            if (this.eglContext == eGLContext) {
                throw new RuntimeException("createContext");
            }
        }
    }

    @UiThread
    public GLTextureViewRenderThread(@NonNull TextureView textureView, @NonNull TextureViewMapRenderer textureViewMapRenderer) {
        super(textureView, textureViewMapRenderer);
        this.eglHolder = new EGLHolder(new WeakReference(textureView), textureViewMapRenderer.translucentSurface);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        int i2;
        Runnable runnableRemove;
        boolean z2;
        boolean z3;
        int i3;
        while (true) {
            try {
                synchronized (this.lock) {
                    while (true) {
                        if (this.shouldExit) {
                            this.eglHolder.cleanup();
                            synchronized (this.lock) {
                                this.hasNativeSurface = false;
                                this.exited = true;
                                this.lock.notifyAll();
                            }
                            return;
                        }
                        i2 = -1;
                        if (this.eventQueue.isEmpty()) {
                            if (this.destroySurface) {
                                this.eglHolder.destroySurface();
                                this.destroySurface = false;
                                this.hasNativeSurface = false;
                                this.lock.notifyAll();
                            } else {
                                if (this.destroyContext) {
                                    this.eglHolder.destroyContext();
                                    this.destroyContext = false;
                                } else if (this.surfaceTexture == null || this.paused || !this.requestRender) {
                                    this.lock.wait();
                                } else {
                                    i2 = this.width;
                                    int i4 = this.height;
                                    EGLHolder eGLHolder = this.eglHolder;
                                    if (eGLHolder.eglContext == EGL10.EGL_NO_CONTEXT) {
                                        this.hasNativeSurface = true;
                                        z2 = true;
                                        z3 = false;
                                    } else if (eGLHolder.eglSurface == EGL10.EGL_NO_SURFACE) {
                                        this.hasNativeSurface = true;
                                        z3 = true;
                                        z2 = false;
                                    } else {
                                        this.requestRender = false;
                                        z2 = false;
                                        z3 = false;
                                    }
                                    i3 = i4;
                                }
                                runnableRemove = null;
                            }
                            z2 = false;
                            z3 = false;
                            i3 = -1;
                            runnableRemove = null;
                        } else {
                            runnableRemove = this.eventQueue.remove(0);
                            z2 = false;
                            z3 = false;
                            i3 = -1;
                        }
                    }
                }
                if (runnableRemove != null) {
                    runnableRemove.run();
                } else {
                    if (z2) {
                        this.eglHolder.prepare();
                        synchronized (this.lock) {
                            try {
                                if (this.eglHolder.createSurface()) {
                                    this.mapRenderer.onSurfaceCreated(null);
                                    this.mapRenderer.onSurfaceChanged(i2, i3);
                                } else {
                                    this.destroySurface = true;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } else if (z3) {
                        synchronized (this.lock) {
                            this.eglHolder.createSurface();
                        }
                        this.mapRenderer.onSurfaceChanged(i2, i3);
                    } else if (this.sizeChanged) {
                        this.mapRenderer.onSurfaceChanged(i2, i3);
                        this.sizeChanged = false;
                    } else if (this.eglHolder.eglSurface != EGL10.EGL_NO_SURFACE) {
                        this.mapRenderer.onDrawFrame();
                        EGLHolder eGLHolder2 = this.eglHolder;
                        int iEglGetError = !eGLHolder2.egl.eglSwapBuffers(eGLHolder2.eglDisplay, eGLHolder2.eglSurface) ? eGLHolder2.egl.eglGetError() : 12288;
                        if (iEglGetError == 12288) {
                            continue;
                        } else if (iEglGetError != 12302) {
                            Logger.w("Mbgl-TextureViewRenderThread", "eglSwapBuffer error: " + iEglGetError + ". Waiting or new surface");
                            synchronized (this.lock) {
                                this.surfaceTexture = null;
                                this.destroySurface = true;
                            }
                        } else {
                            Logger.w("Mbgl-TextureViewRenderThread", "Context lost. Waiting for re-aquire");
                            synchronized (this.lock) {
                                this.surfaceTexture = null;
                                this.destroySurface = true;
                                this.destroyContext = true;
                            }
                        }
                    }
                }
            } catch (InterruptedException unused) {
                this.eglHolder.cleanup();
                synchronized (this.lock) {
                    this.hasNativeSurface = false;
                    this.exited = true;
                    this.lock.notifyAll();
                    return;
                }
            } catch (Throwable th2) {
                this.eglHolder.cleanup();
                synchronized (this.lock) {
                    this.hasNativeSurface = false;
                    this.exited = true;
                    this.lock.notifyAll();
                    throw th2;
                }
            }
        }
    }
}
