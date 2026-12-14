package com.scandit.datacapture.core.internal.module.gl;

import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.view.Choreographer;
import com.scandit.datacapture.core.common.geometry.Size2;
import com.scandit.datacapture.core.internal.module.ui.video.NativeCopiedCameraTexture;
import com.scandit.datacapture.core.internal.sdk.common.graphics.NativeTextureBinding;
import com.scandit.datacapture.core.internal.sdk.ui.NeedsRedrawListener;
import com.scandit.datacapture.core.logger.GlRenderThreadState;
import com.scandit.datacapture.core.logger.SdcLogger;
import com.scandit.datacapture.core.logger.UpdateTexImageCrashEvent;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class l extends HandlerThread implements Choreographer.FrameCallback, NeedsRedrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Size2 f6289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile int f6290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SurfaceTexture f6291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SurfaceTexture f6292d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public EGLSurface f6293e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6294f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i f6295g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Function1 f6296h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f6297i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AtomicBoolean f6298j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Choreographer f6299k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f6300l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final AtomicBoolean f6301m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f6302n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float[] f6303o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ArrayList f6304p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float[] f6305q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Matrix f6306r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final AtomicBoolean f6307s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final AtomicBoolean f6308t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Function0 f6309u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final com.scandit.datacapture.core.internal.module.utils.h f6310v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public volatile boolean f6311w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public volatile boolean f6312x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ArrayList f6313y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final n f6314z;

    public l() {
        super("com.scandit.gl-render-thread");
        Float fValueOf = Float.valueOf(0.0f);
        this.f6289a = new Size2(0.0f, 0.0f);
        this.f6298j = new AtomicBoolean(false);
        this.f6301m = new AtomicBoolean(false);
        this.f6302n = -1L;
        this.f6303o = new float[16];
        this.f6304p = new ArrayList(16);
        this.f6305q = new float[9];
        this.f6306r = new Matrix();
        this.f6307s = new AtomicBoolean(false);
        this.f6308t = new AtomicBoolean(false);
        this.f6310v = new com.scandit.datacapture.core.internal.module.utils.h();
        start();
        this.f6295g = new i(this);
        Float fValueOf2 = Float.valueOf(1.0f);
        this.f6313y = CollectionsKt__CollectionsKt.arrayListOf(fValueOf2, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf2, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf2, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf2);
        this.f6314z = new n();
    }

    public static final void a(l lVar, SurfaceTexture surfaceTexture) {
        lVar.f6308t.set(true);
        if (lVar.f6307s.get()) {
            return;
        }
        try {
            surfaceTexture.updateTexImage();
            com.scandit.datacapture.core.internal.module.utils.h hVar = lVar.f6310v;
            long timestamp = surfaceTexture.getTimestamp();
            long jUptimeMillis = SystemClock.uptimeMillis();
            synchronized (hVar) {
                hVar.f6938c.a(timestamp, jUptimeMillis);
                Unit unit = Unit.INSTANCE;
            }
            hVar.a();
            n nVar = lVar.f6314z;
            NativeCopiedCameraTexture texture = (NativeCopiedCameraTexture) CollectionsKt__MutableCollectionsKt.removeLastOrNull(nVar.f6317b);
            if (texture == null) {
                texture = (NativeCopiedCameraTexture) nVar.f6316a.invoke();
                nVar.f6318c.add(texture);
            }
            surfaceTexture.getTransformMatrix(lVar.f6303o);
            float[] fArr = lVar.f6305q;
            float[] fArr2 = lVar.f6303o;
            fArr[0] = fArr2[0];
            fArr[1] = fArr2[4];
            fArr[2] = fArr2[12];
            fArr[3] = fArr2[1];
            fArr[4] = fArr2[5];
            fArr[5] = fArr2[13];
            fArr[6] = fArr2[2];
            fArr[7] = fArr2[6];
            fArr[8] = fArr2[15];
            float f2 = lVar.f6290b;
            lVar.f6306r.setValues(fArr);
            lVar.f6306r.postTranslate(-0.5f, -0.5f);
            lVar.f6306r.postRotate(f2);
            lVar.f6306r.postTranslate(0.5f, 0.5f);
            lVar.f6306r.getValues(fArr);
            float[] fArr3 = lVar.f6303o;
            float[] fArr4 = lVar.f6305q;
            fArr3[0] = fArr4[0];
            fArr3[4] = fArr4[1];
            fArr3[12] = fArr4[2];
            fArr3[1] = fArr4[3];
            fArr3[5] = fArr4[4];
            fArr3[13] = fArr4[5];
            fArr3[2] = fArr4[6];
            fArr3[6] = fArr4[7];
            fArr3[15] = fArr4[8];
            lVar.f6304p.clear();
            for (float f3 : lVar.f6303o) {
                lVar.f6304p.add(Float.valueOf(f3));
            }
            texture.update(lVar.f6289a, lVar.f6294f, lVar.f6304p);
            n nVar2 = lVar.f6314z;
            nVar2.getClass();
            Intrinsics.checkNotNullParameter(texture, "texture");
            if (!Intrinsics.areEqual(texture, nVar2.f6319d)) {
                NativeCopiedCameraTexture nativeCopiedCameraTexture = nVar2.f6319d;
                nVar2.f6319d = texture;
                if (nativeCopiedCameraTexture != null && !Intrinsics.areEqual(nativeCopiedCameraTexture, nVar2.f6320e) && !Intrinsics.areEqual(nativeCopiedCameraTexture, nVar2.f6319d)) {
                    nVar2.f6317b.add(nativeCopiedCameraTexture);
                }
            }
            lVar.f6308t.set(false);
        } catch (Throwable th) {
            UpdateTexImageCrashEvent updateTexImageCrashEvent = new UpdateTexImageCrashEvent(th, SystemClock.elapsedRealtimeNanos(), lVar.a());
            SdcLogger.INSTANCE.getClass();
            SdcLogger.Companion.get().onEvent$scandit_capture_core(updateTexImageCrashEvent);
        }
    }

    public static final void a(l this$0, SurfaceTexture surfaceTexture, Function0 andThen) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(andThen, "$andThen");
        if (this$0.f6307s.get()) {
            return;
        }
        this$0.a(surfaceTexture);
        a aVar = this$0.f6297i;
        if (aVar != null) {
            aVar.b();
        }
        andThen.invoke();
    }

    public static final void a(l this$0, SurfaceTexture surface, Function1 doOnFrame, Function0 doOnFrameAvailable, boolean z2, Function1 setNeedsRedrawListener) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(surface, "$surface");
        Intrinsics.checkNotNullParameter(doOnFrame, "$doOnFrame");
        Intrinsics.checkNotNullParameter(doOnFrameAvailable, "$doOnFrameAvailable");
        Intrinsics.checkNotNullParameter(setNeedsRedrawListener, "$setNeedsRedrawListener");
        if (this$0.f6307s.get()) {
            return;
        }
        SurfaceTexture surfaceTexture = this$0.f6292d;
        if (surfaceTexture != null) {
            this$0.a(surfaceTexture);
        }
        this$0.f6299k = Choreographer.getInstance();
        a aVar = this$0.f6297i;
        if (aVar != null) {
            aVar.b();
        }
        a aVar2 = this$0.f6297i;
        this$0.f6293e = aVar2 != null ? aVar2.a(surface) : null;
        this$0.f6292d = surface;
        this$0.f6298j.set(true);
        Choreographer choreographer = this$0.f6299k;
        if (choreographer != null) {
            choreographer.postFrameCallback(this$0);
        }
        this$0.f6296h = doOnFrame;
        this$0.f6300l = z2;
        if (z2) {
            setNeedsRedrawListener.invoke(this$0);
        }
        this$0.f6309u = doOnFrameAvailable;
    }

    public final GlRenderThreadState a() {
        this.f6301m.get();
        this.f6298j.get();
        int i2 = g.f6279b.f7016c;
        return new GlRenderThreadState();
    }

    public final void a(SurfaceTexture surfaceTexture) {
        EGLSurface eGLSurface;
        if (Intrinsics.areEqual(this.f6292d, surfaceTexture)) {
            Choreographer choreographer = this.f6299k;
            if (choreographer != null) {
                choreographer.removeFrameCallback(this);
            }
            a aVar = this.f6297i;
            if (aVar != null && (eGLSurface = this.f6293e) != null) {
                EGL14.eglDestroySurface(aVar.f6267a, eGLSurface);
                a.a("destroySurface");
            }
            this.f6293e = null;
            this.f6292d = null;
            this.f6298j.set(false);
            this.f6296h = null;
            this.f6309u = null;
            this.f6299k = null;
        }
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j2) {
        a aVar;
        NativeCopiedCameraTexture texture;
        if (this.f6307s.get()) {
            return;
        }
        if (this.f6300l) {
            this.f6301m.set(false);
            if (j2 <= this.f6302n) {
                return;
            } else {
                this.f6302n = j2;
            }
        } else {
            Choreographer choreographer = this.f6299k;
            if (choreographer != null) {
                choreographer.postFrameCallback(this);
            }
        }
        EGLSurface surface = this.f6293e;
        if (surface == null || (aVar = this.f6297i) == null || !this.f6298j.get()) {
            return;
        }
        Intrinsics.checkNotNullParameter(surface, "readAndWriteSurface");
        EGL14.eglMakeCurrent(aVar.f6267a, surface, surface, aVar.f6268b);
        if (EGL14.eglGetError() == 12288) {
            SurfaceTexture surfaceTexture = this.f6291c;
            if (surfaceTexture != null && this.f6308t.get()) {
                try {
                    surfaceTexture.updateTexImage();
                    this.f6308t.set(false);
                } catch (Throwable th) {
                    UpdateTexImageCrashEvent updateTexImageCrashEvent = new UpdateTexImageCrashEvent(th, j2, a());
                    SdcLogger.INSTANCE.getClass();
                    SdcLogger.Companion.get().onEvent$scandit_capture_core(updateTexImageCrashEvent);
                }
            }
            if (this.f6312x || !this.f6311w || (texture = this.f6314z.f6320e) == null) {
                texture = this.f6314z.f6319d;
            }
            if (texture == null) {
                return;
            }
            Function1 function1 = this.f6296h;
            if (function1 != null) {
                function1.invoke(new j(this.f6313y, new NativeTextureBinding(3553, texture.getTextureId()), this.f6289a, this.f6311w));
            }
            n nVar = this.f6314z;
            nVar.getClass();
            Intrinsics.checkNotNullParameter(texture, "texture");
            if (!Intrinsics.areEqual(texture, nVar.f6320e)) {
                NativeCopiedCameraTexture nativeCopiedCameraTexture = nVar.f6320e;
                nVar.f6320e = texture;
                if (nativeCopiedCameraTexture != null && !Intrinsics.areEqual(nativeCopiedCameraTexture, texture) && !Intrinsics.areEqual(nativeCopiedCameraTexture, nVar.f6319d)) {
                    nVar.f6317b.add(nativeCopiedCameraTexture);
                }
            }
            if (this.f6298j.get()) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                EGL14.eglSwapBuffers(aVar.f6267a, surface);
            }
        }
    }

    @Override // com.scandit.datacapture.core.internal.sdk.ui.NeedsRedrawListener
    public final void setNeedsRedrawInMillis(int i2) {
        if (this.f6307s.get()) {
            return;
        }
        i iVar = this.f6295g;
        if (i2 == 0 && this.f6301m.compareAndSet(false, true)) {
            iVar.sendEmptyMessage(3);
        } else {
            iVar.sendMessage(iVar.obtainMessage(4, Long.valueOf(i2)));
        }
    }
}
