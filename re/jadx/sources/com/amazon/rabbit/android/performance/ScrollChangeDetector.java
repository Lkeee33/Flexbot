package com.amazon.rabbit.android.performance;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.RLog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r.G$$ExternalSyntheticLambda1;
import r.M$$ExternalSyntheticLambda0;

/* JADX INFO: compiled from: ScrollChangeDetector.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u0015\u001a\u00020\bJ\u0006\u0010\u0016\u001a\u00020\bJ\u0006\u0010\u0017\u001a\u00020\bJ\u0006\u0010\u0018\u001a\u00020\bJ\b\u0010\u0019\u001a\u00020\bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/performance/ScrollChangeDetector;", "", "rootView", "Landroid/view/View;", "screenName", "", "onScrollStart", "Lkotlin/Function0;", "", "onScrollStop", "<init>", "(Landroid/view/View;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "scrollChangedListener", "Landroid/view/ViewTreeObserver$OnScrollChangedListener;", "handler", "Landroid/os/Handler;", "isScrolling", "", "isRegistered", "scrollStopRunnable", "Ljava/lang/Runnable;", "start", "pause", "resume", "stop", "removeListener", "Companion", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ScrollChangeDetector {
    private static final long SCROLL_IDLE_TIMEOUT_MS = 150;
    private static final String TAG = "ScrollChangeDetector";
    private final Handler handler;
    private boolean isRegistered;
    private boolean isScrolling;
    private final Function0<Unit> onScrollStart;
    private final Function0<Unit> onScrollStop;
    private final View rootView;
    private final String screenName;
    private ViewTreeObserver.OnScrollChangedListener scrollChangedListener;
    private final Runnable scrollStopRunnable;
    public static final int $stable = 8;

    public ScrollChangeDetector(View rootView, String screenName, Function0<Unit> onScrollStart, Function0<Unit> onScrollStop) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(onScrollStart, "onScrollStart");
        Intrinsics.checkNotNullParameter(onScrollStop, "onScrollStop");
        this.rootView = rootView;
        this.screenName = screenName;
        this.onScrollStart = onScrollStart;
        this.onScrollStop = onScrollStop;
        this.handler = new Handler(Looper.getMainLooper());
        this.scrollStopRunnable = new ScrollChangeDetector$$ExternalSyntheticLambda0(this, 0);
    }

    public /* synthetic */ ScrollChangeDetector(View view, String str, Function0 function0, Function0 function1, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, str, (i2 & 4) != 0 ? new G$$ExternalSyntheticLambda1(5) : function0, (i2 & 8) != 0 ? new M$$ExternalSyntheticLambda0(5) : function1);
    }

    private final void removeListener() {
        ViewTreeObserver.OnScrollChangedListener onScrollChangedListener = this.scrollChangedListener;
        if (onScrollChangedListener != null) {
            try {
                if (this.rootView.getViewTreeObserver().isAlive()) {
                    this.rootView.getViewTreeObserver().removeOnScrollChangedListener(onScrollChangedListener);
                }
                Unit unit = Unit.INSTANCE;
            } catch (IllegalStateException e2) {
                RLog.w(TAG, "Failed to remove scroll listener: " + e2.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scrollStopRunnable$lambda$0(ScrollChangeDetector scrollChangeDetector) {
        scrollChangeDetector.isScrolling = false;
        scrollChangeDetector.onScrollStop.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$0(ScrollChangeDetector scrollChangeDetector) {
        if (!scrollChangeDetector.isScrolling) {
            scrollChangeDetector.isScrolling = true;
            scrollChangeDetector.onScrollStart.invoke();
        }
        scrollChangeDetector.handler.removeCallbacks(scrollChangeDetector.scrollStopRunnable);
        scrollChangeDetector.handler.postDelayed(scrollChangeDetector.scrollStopRunnable, 150L);
    }

    public final void pause() {
        this.handler.removeCallbacks(this.scrollStopRunnable);
        if (this.isScrolling) {
            this.isScrolling = false;
            this.onScrollStop.invoke();
        }
        removeListener();
        this.isRegistered = false;
    }

    public final void resume() {
        ViewTreeObserver.OnScrollChangedListener onScrollChangedListener;
        if (this.isRegistered || (onScrollChangedListener = this.scrollChangedListener) == null) {
            return;
        }
        this.rootView.getViewTreeObserver().addOnScrollChangedListener(onScrollChangedListener);
        this.isRegistered = true;
    }

    public final void start() {
        if (this.isRegistered) {
            return;
        }
        this.scrollChangedListener = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.amazon.rabbit.android.performance.ScrollChangeDetector$$ExternalSyntheticLambda1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                ScrollChangeDetector.start$lambda$0(this.f$0);
            }
        };
        this.rootView.getViewTreeObserver().addOnScrollChangedListener(this.scrollChangedListener);
        this.isRegistered = true;
    }

    public final void stop() {
        pause();
        this.scrollChangedListener = null;
    }
}
