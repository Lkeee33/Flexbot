package org.maplibre.android.maps.renderer.surfaceview;

import a.C0742g$$ExternalSyntheticOutline0;
import android.content.Context;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.util.Log;
import com.scandit.datacapture.id.internal.module.isomdl.IsoMdlBleReader$$ExternalSyntheticLambda1;
import java.lang.ref.WeakReference;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import org.maplibre.android.maps.renderer.MapRenderer;
import org.maplibre.android.maps.renderer.egl.EGLLogWrapper;

/* JADX INFO: loaded from: classes21.dex */
public class MapLibreGLSurfaceView extends MapLibreSurfaceView {
    public GLSurfaceView.EGLConfigChooser eglConfigChooser;
    public GLSurfaceView.EGLContextFactory eglContextFactory;
    public GLSurfaceView.EGLWindowSurfaceFactory eglWindowSurfaceFactory;
    public boolean preserveEGLContextOnPause;
    public final WeakReference<MapLibreGLSurfaceView> viewWeakReference;

    public static class EglHelper {
        public EGL10 mEgl;
        public EGLConfig mEglConfig;
        public EGLContext mEglContext;
        public EGLDisplay mEglDisplay;
        public EGLSurface mEglSurface;
        public final WeakReference<MapLibreGLSurfaceView> mGLSurfaceViewWeakRef;

        public EglHelper(WeakReference weakReference) {
            this.mGLSurfaceViewWeakRef = weakReference;
        }

        public static String formatEglError(String str, int i2) {
            StringBuilder sbM = C0742g$$ExternalSyntheticOutline0.m(str, " failed: ");
            sbM.append(EGLLogWrapper.getErrorString(i2));
            return sbM.toString();
        }

        public static void logEglErrorAsWarning(String str, String str2, int i2) {
            Log.w(str, formatEglError(str2, i2));
        }

        public final boolean createSurface() {
            if (this.mEgl == null) {
                Log.e("MapLibreSurfaceView", "egl not initialized");
                return false;
            }
            if (this.mEglDisplay == null) {
                Log.e("MapLibreSurfaceView", "eglDisplay not initialized");
                return false;
            }
            if (this.mEglConfig == null) {
                Log.e("MapLibreSurfaceView", "mEglConfig not initialized");
                return false;
            }
            destroySurfaceImp();
            MapLibreGLSurfaceView mapLibreGLSurfaceView = this.mGLSurfaceViewWeakRef.get();
            if (mapLibreGLSurfaceView != null) {
                this.mEglSurface = mapLibreGLSurfaceView.eglWindowSurfaceFactory.createWindowSurface(this.mEgl, this.mEglDisplay, this.mEglConfig, mapLibreGLSurfaceView.getHolder());
            } else {
                this.mEglSurface = null;
            }
            EGLSurface eGLSurface = this.mEglSurface;
            if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
                if (this.mEgl.eglGetError() == 12299) {
                    Log.e("MapLibreSurfaceView", "createWindowSurface returned EGL_BAD_NATIVE_WINDOW.");
                }
                return false;
            }
            if (this.mEgl.eglMakeCurrent(this.mEglDisplay, eGLSurface, eGLSurface, this.mEglContext)) {
                return true;
            }
            logEglErrorAsWarning("MapLibreSurfaceView", "eglMakeCurrent", this.mEgl.eglGetError());
            return false;
        }

        public final void destroySurfaceImp() {
            EGLSurface eGLSurface;
            EGLSurface eGLSurface2 = this.mEglSurface;
            if (eGLSurface2 == null || eGLSurface2 == (eGLSurface = EGL10.EGL_NO_SURFACE)) {
                return;
            }
            this.mEgl.eglMakeCurrent(this.mEglDisplay, eGLSurface, eGLSurface, this.mEglContext);
            MapLibreGLSurfaceView mapLibreGLSurfaceView = this.mGLSurfaceViewWeakRef.get();
            if (mapLibreGLSurfaceView != null) {
                mapLibreGLSurfaceView.eglWindowSurfaceFactory.destroySurface(this.mEgl, this.mEglDisplay, this.mEglSurface);
            }
            this.mEglSurface = null;
        }

        public final void start() {
            try {
                EGL10 egl10 = (EGL10) EGLContext.getEGL();
                this.mEgl = egl10;
                EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
                this.mEglDisplay = eGLDisplayEglGetDisplay;
                if (eGLDisplayEglGetDisplay == EGL10.EGL_NO_DISPLAY) {
                    Log.e("MapLibreSurfaceView", "eglGetDisplay failed");
                    return;
                }
                if (!this.mEgl.eglInitialize(eGLDisplayEglGetDisplay, new int[2])) {
                    Log.e("MapLibreSurfaceView", "eglInitialize failed");
                    return;
                }
                MapLibreGLSurfaceView mapLibreGLSurfaceView = this.mGLSurfaceViewWeakRef.get();
                if (mapLibreGLSurfaceView == null) {
                    this.mEglConfig = null;
                    this.mEglContext = null;
                } else {
                    EGLConfig eGLConfigChooseConfig = mapLibreGLSurfaceView.eglConfigChooser.chooseConfig(this.mEgl, this.mEglDisplay);
                    this.mEglConfig = eGLConfigChooseConfig;
                    if (eGLConfigChooseConfig == null) {
                        Log.e("MapLibreSurfaceView", "failed to select an EGL configuration");
                        return;
                    }
                    this.mEglContext = mapLibreGLSurfaceView.eglContextFactory.createContext(this.mEgl, this.mEglDisplay, eGLConfigChooseConfig);
                }
                EGLContext eGLContext = this.mEglContext;
                if (eGLContext == null || eGLContext == EGL10.EGL_NO_CONTEXT) {
                    this.mEglContext = null;
                    Log.e("MapLibreSurfaceView", "createContext failed");
                    return;
                }
                this.mEglSurface = null;
            } catch (Exception e2) {
                Log.e("MapLibreSurfaceView", "createContext failed: ", e2);
            }
        }
    }

    public static class GLThread extends MapLibreSurfaceView.RenderThread {
        public EglHelper eglHelper;
        public boolean finishedCreatingEglSurface;
        public boolean haveEglContext;
        public boolean haveEglSurface;
        public WeakReference<MapLibreGLSurfaceView> mSurfaceViewWeakRef;
        public boolean surfaceIsBad;

        /* JADX WARN: Code duplicated, block: B:175:0x01f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // org.maplibre.android.maps.renderer.surfaceview.MapLibreSurfaceView.RenderThread
        public final void guardedRun() throws InterruptedException {
            IsoMdlBleReader$$ExternalSyntheticLambda1 isoMdlBleReader$$ExternalSyntheticLambda1;
            boolean z2;
            MapLibreGLSurfaceView mapLibreGLSurfaceView;
            this.eglHelper = new EglHelper(this.mSurfaceViewWeakRef);
            int i2 = 0;
            this.haveEglContext = false;
            this.haveEglSurface = false;
            this.wantRenderNotification = false;
            boolean z3 = false;
            boolean z4 = false;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            boolean z5 = false;
            int i7 = 0;
            int i8 = 0;
            IsoMdlBleReader$$ExternalSyntheticLambda1 isoMdlBleReader$$ExternalSyntheticLambda2 = null;
            while (true) {
                Runnable runnableRemove = null;
                while (true) {
                    try {
                        synchronized (this.renderThreadManager) {
                            while (true) {
                                if (this.shouldExit) {
                                    synchronized (this.renderThreadManager) {
                                        stopEglSurfaceLocked();
                                        stopEglContextLocked();
                                    }
                                    return;
                                }
                                if (!this.eventQueue.isEmpty()) {
                                    runnableRemove = this.eventQueue.remove(i2);
                                    break;
                                }
                                boolean z6 = this.paused;
                                boolean z7 = this.requestPaused;
                                if (z6 != z7) {
                                    this.paused = z7;
                                    this.renderThreadManager.notifyAll();
                                } else {
                                    z7 = false;
                                }
                                if (z3) {
                                    stopEglSurfaceLocked();
                                    stopEglContextLocked();
                                    z3 = false;
                                }
                                if (z7 && this.haveEglSurface) {
                                    stopEglSurfaceLocked();
                                }
                                if (z7 && this.haveEglContext && ((mapLibreGLSurfaceView = this.mSurfaceViewWeakRef.get()) == null || !mapLibreGLSurfaceView.preserveEGLContextOnPause)) {
                                    stopEglContextLocked();
                                }
                                if (!this.hasSurface && !this.waitingForSurface) {
                                    if (this.haveEglSurface) {
                                        stopEglSurfaceLocked();
                                    }
                                    this.waitingForSurface = true;
                                    this.surfaceIsBad = false;
                                    this.renderThreadManager.notifyAll();
                                }
                                if (this.hasSurface && this.waitingForSurface) {
                                    this.waitingForSurface = false;
                                    this.renderThreadManager.notifyAll();
                                }
                                if (z4) {
                                    this.wantRenderNotification = false;
                                    this.renderComplete = true;
                                    this.renderThreadManager.notifyAll();
                                    z4 = false;
                                }
                                IsoMdlBleReader$$ExternalSyntheticLambda1 isoMdlBleReader$$ExternalSyntheticLambda3 = this.finishDrawingRunnable;
                                if (isoMdlBleReader$$ExternalSyntheticLambda3 != null) {
                                    this.finishDrawingRunnable = null;
                                    isoMdlBleReader$$ExternalSyntheticLambda2 = isoMdlBleReader$$ExternalSyntheticLambda3;
                                }
                                if (readyToDraw()) {
                                    if (!this.haveEglContext) {
                                        try {
                                            this.eglHelper.start();
                                            this.haveEglContext = true;
                                            this.renderThreadManager.notifyAll();
                                            i3 = 1;
                                        } catch (RuntimeException unused) {
                                            this.renderThreadManager.notifyAll();
                                            synchronized (this.renderThreadManager) {
                                                stopEglSurfaceLocked();
                                                stopEglContextLocked();
                                                return;
                                            }
                                        }
                                    }
                                    if (this.haveEglContext && !this.haveEglSurface) {
                                        this.haveEglSurface = true;
                                        i4 = 1;
                                        i5 = 1;
                                        i6 = 1;
                                    }
                                    if (this.haveEglSurface) {
                                        if (this.sizeChanged) {
                                            i7 = this.width;
                                            i8 = this.height;
                                            this.wantRenderNotification = true;
                                            this.sizeChanged = false;
                                            i4 = 1;
                                            i6 = 1;
                                        }
                                        i2 = 0;
                                        this.requestRender = false;
                                        this.renderThreadManager.notifyAll();
                                        if (!this.wantRenderNotification) {
                                            break;
                                        }
                                        z5 = true;
                                        break;
                                    }
                                } else if (isoMdlBleReader$$ExternalSyntheticLambda2 != null) {
                                    Log.w("MapLibreSurfaceView", "Warning, !readyToDraw() but waiting for draw finished! Early reporting draw finished.");
                                    isoMdlBleReader$$ExternalSyntheticLambda2.run();
                                    isoMdlBleReader$$ExternalSyntheticLambda2 = null;
                                }
                                this.renderThreadManager.wait();
                                i2 = 0;
                            }
                        }
                        if (runnableRemove != null) {
                            break;
                        }
                        if (i4 != 0) {
                            if (this.eglHelper.createSurface()) {
                                synchronized (this.renderThreadManager) {
                                    this.finishedCreatingEglSurface = true;
                                    this.renderThreadManager.notifyAll();
                                }
                                i4 = i2;
                            } else {
                                synchronized (this.renderThreadManager) {
                                    this.finishedCreatingEglSurface = true;
                                    this.surfaceIsBad = true;
                                    this.renderThreadManager.notifyAll();
                                }
                            }
                            synchronized (this.renderThreadManager) {
                                stopEglSurfaceLocked();
                                stopEglContextLocked();
                                throw th;
                            }
                        }
                        if (i5 != 0) {
                            i5 = i2;
                        }
                        if (i3 != 0) {
                            MapLibreGLSurfaceView mapLibreGLSurfaceView2 = this.mSurfaceViewWeakRef.get();
                            if (mapLibreGLSurfaceView2 != null) {
                                isoMdlBleReader$$ExternalSyntheticLambda1 = null;
                                mapLibreGLSurfaceView2.renderer.onSurfaceCreated(null);
                            } else {
                                isoMdlBleReader$$ExternalSyntheticLambda1 = null;
                            }
                            i3 = i2;
                        } else {
                            isoMdlBleReader$$ExternalSyntheticLambda1 = null;
                        }
                        if (i6 != 0) {
                            MapLibreGLSurfaceView mapLibreGLSurfaceView3 = this.mSurfaceViewWeakRef.get();
                            if (mapLibreGLSurfaceView3 != null) {
                                mapLibreGLSurfaceView3.renderer.onSurfaceChanged(i7, i8);
                            }
                            i6 = i2;
                        }
                        MapLibreGLSurfaceView mapLibreGLSurfaceView4 = this.mSurfaceViewWeakRef.get();
                        if (mapLibreGLSurfaceView4 != null) {
                            mapLibreGLSurfaceView4.renderer.onDrawFrame();
                            if (isoMdlBleReader$$ExternalSyntheticLambda2 != null) {
                                isoMdlBleReader$$ExternalSyntheticLambda2.run();
                                isoMdlBleReader$$ExternalSyntheticLambda2 = isoMdlBleReader$$ExternalSyntheticLambda1;
                            }
                        }
                        EglHelper eglHelper = this.eglHelper;
                        int iEglGetError = !eglHelper.mEgl.eglSwapBuffers(eglHelper.mEglDisplay, eglHelper.mEglSurface) ? eglHelper.mEgl.eglGetError() : 12288;
                        if (iEglGetError == 12288) {
                            z2 = true;
                        } else if (iEglGetError != 12302) {
                            EglHelper.logEglErrorAsWarning("MapLibreSurfaceView", "eglSwapBuffers", iEglGetError);
                            synchronized (this.renderThreadManager) {
                                z2 = true;
                                this.surfaceIsBad = true;
                                this.renderThreadManager.notifyAll();
                            }
                        } else {
                            z2 = true;
                            z3 = true;
                        }
                        if (z5) {
                            z4 = z2;
                            z5 = false;
                        }
                        i2 = 0;
                    } catch (Throwable th) {
                        synchronized (this.renderThreadManager) {
                            stopEglSurfaceLocked();
                            stopEglContextLocked();
                            throw th;
                        }
                    }
                }
                runnableRemove.run();
            }
        }

        public final boolean readyToDraw() {
            if (this.paused || !this.hasSurface || this.width <= 0 || this.height <= 0) {
                return false;
            }
            return (this.requestRender || this.renderMode == MapRenderer.RenderingRefreshMode.CONTINUOUS) && !this.surfaceIsBad;
        }

        public final void stopEglContextLocked() {
            if (this.haveEglContext) {
                EglHelper eglHelper = this.eglHelper;
                EGLDisplay eGLDisplay = eglHelper.mEglDisplay;
                if (eGLDisplay != null) {
                    EGL10 egl10 = eglHelper.mEgl;
                    EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
                    egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
                }
                if (eglHelper.mEglContext != null) {
                    MapLibreGLSurfaceView mapLibreGLSurfaceView = eglHelper.mGLSurfaceViewWeakRef.get();
                    if (mapLibreGLSurfaceView != null) {
                        mapLibreGLSurfaceView.eglContextFactory.destroyContext(eglHelper.mEgl, eglHelper.mEglDisplay, eglHelper.mEglContext);
                    }
                    eglHelper.mEglContext = null;
                }
                EGLDisplay eGLDisplay2 = eglHelper.mEglDisplay;
                if (eGLDisplay2 != null) {
                    eglHelper.mEgl.eglTerminate(eGLDisplay2);
                    eglHelper.mEglDisplay = null;
                }
                this.haveEglContext = false;
                this.renderThreadManager.notifyAll();
            }
        }

        public final void stopEglSurfaceLocked() {
            if (this.haveEglSurface) {
                this.haveEglSurface = false;
                this.eglHelper.destroySurfaceImp();
            }
        }
    }

    public MapLibreGLSurfaceView(Context context) {
        super(context);
        this.viewWeakReference = new WeakReference<>(this);
    }

    public MapLibreGLSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.viewWeakReference = new WeakReference<>(this);
    }

    @Override // org.maplibre.android.maps.renderer.surfaceview.MapLibreSurfaceView
    public final void createRenderThread() {
        WeakReference<MapLibreGLSurfaceView> weakReference = this.viewWeakReference;
        GLThread gLThread = new GLThread(weakReference.get().renderThreadManager);
        gLThread.mSurfaceViewWeakRef = weakReference;
        this.renderThread = gLThread;
    }

    public void setEGLConfigChooser(GLSurfaceView.EGLConfigChooser eGLConfigChooser) {
        if (this.renderThread != null) {
            throw new IllegalStateException("setRenderer has already been called for this instance.");
        }
        this.eglConfigChooser = eGLConfigChooser;
    }

    public void setEGLContextFactory(GLSurfaceView.EGLContextFactory eGLContextFactory) {
        if (this.renderThread != null) {
            throw new IllegalStateException("setRenderer has already been called for this instance.");
        }
        this.eglContextFactory = eGLContextFactory;
    }

    public void setEGLWindowSurfaceFactory(GLSurfaceView.EGLWindowSurfaceFactory eGLWindowSurfaceFactory) {
        if (this.renderThread != null) {
            throw new IllegalStateException("setRenderer has already been called for this instance.");
        }
        this.eglWindowSurfaceFactory = eGLWindowSurfaceFactory;
    }

    public void setPreserveEGLContextOnPause(boolean z2) {
        this.preserveEGLContextOnPause = z2;
    }

    @Override // org.maplibre.android.maps.renderer.surfaceview.MapLibreSurfaceView
    public void setRenderer(SurfaceViewMapRenderer surfaceViewMapRenderer) {
        if (this.eglConfigChooser == null) {
            throw new IllegalStateException("No eglConfigChooser provided");
        }
        if (this.eglContextFactory == null) {
            throw new IllegalStateException("No eglContextFactory provided");
        }
        if (this.eglWindowSurfaceFactory == null) {
            throw new IllegalStateException("No eglWindowSurfaceFactory provided");
        }
        super.setRenderer(surfaceViewMapRenderer);
    }
}
