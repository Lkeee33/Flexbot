package com.amazon.rabbit.android.performance;

import android.view.Choreographer;
import androidx.annotation.VisibleForTesting;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FrameMetricsTracker.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0012\u001a\u00020\u0005J\u0006\u0010\u0013\u001a\u00020\u0005J\u0010\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0004H\u0016J\b\u0010\u0016\u001a\u00020\tH\u0002R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R&\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00048\u0006@BX\u0087\u000e¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/performance/FrameMetricsTracker;", "Landroid/view/Choreographer$FrameCallback;", "onFrame", "Lkotlin/Function1;", "", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "choreographer", "Landroid/view/Choreographer;", "value", "lastFrameTimeNs", "getLastFrameTimeNs$annotations", "()V", "getLastFrameTimeNs", "()J", "isTracking", "", "start", "stop", "doFrame", "frameTimeNanos", "getChoreographer", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FrameMetricsTracker implements Choreographer.FrameCallback {
    public static final int $stable = 8;
    private Choreographer choreographer;
    private boolean isTracking;
    private long lastFrameTimeNs;
    private final Function1<Long, Unit> onFrame;

    /* JADX WARN: Multi-variable type inference failed */
    public FrameMetricsTracker(Function1<? super Long, Unit> onFrame) {
        Intrinsics.checkNotNullParameter(onFrame, "onFrame");
        this.onFrame = onFrame;
    }

    private final Choreographer getChoreographer() {
        Choreographer choreographer = this.choreographer;
        if (choreographer != null) {
            return choreographer;
        }
        Choreographer choreographer2 = Choreographer.getInstance();
        this.choreographer = choreographer2;
        Intrinsics.checkNotNullExpressionValue(choreographer2, "also(...)");
        return choreographer2;
    }

    @VisibleForTesting
    public static /* synthetic */ void getLastFrameTimeNs$annotations() {
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long frameTimeNanos) {
        if (this.isTracking) {
            long j2 = this.lastFrameTimeNs;
            if (j2 > 0) {
                this.onFrame.invoke(Long.valueOf(frameTimeNanos - j2));
            }
            this.lastFrameTimeNs = frameTimeNanos;
            if (this.isTracking) {
                getChoreographer().postFrameCallback(this);
            }
        }
    }

    public final long getLastFrameTimeNs() {
        return this.lastFrameTimeNs;
    }

    public final void start() {
        if (this.isTracking) {
            return;
        }
        this.isTracking = true;
        this.lastFrameTimeNs = 0L;
        getChoreographer().postFrameCallback(this);
    }

    public final void stop() {
        this.isTracking = false;
        Choreographer choreographer = this.choreographer;
        if (choreographer != null) {
            choreographer.removeFrameCallback(this);
        }
        this.lastFrameTimeNs = 0L;
    }
}
