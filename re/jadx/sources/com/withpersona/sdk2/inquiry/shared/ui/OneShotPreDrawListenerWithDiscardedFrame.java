package com.withpersona.sdk2.inquiry.shared.ui;

import android.view.View;
import android.view.ViewTreeObserver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OneShotPreDrawListenerWithDiscardedFrame.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class OneShotPreDrawListenerWithDiscardedFrame implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
    public static final Companion Companion = new Companion(0);
    public final ViewUtilsKt$$ExternalSyntheticLambda0 runnable;
    public final View view;
    public ViewTreeObserver viewTreeObserver;

    /* JADX INFO: compiled from: OneShotPreDrawListenerWithDiscardedFrame.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/shared/ui/OneShotPreDrawListenerWithDiscardedFrame$Companion;", "", "<init>", "()V", "shared_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public OneShotPreDrawListenerWithDiscardedFrame(View view, ViewUtilsKt$$ExternalSyntheticLambda0 viewUtilsKt$$ExternalSyntheticLambda0) {
        this.view = view;
        this.runnable = viewUtilsKt$$ExternalSyntheticLambda0;
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        Intrinsics.checkNotNullExpressionValue(viewTreeObserver, "getViewTreeObserver(...)");
        this.viewTreeObserver = viewTreeObserver;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean zIsAlive = this.viewTreeObserver.isAlive();
        View view = this.view;
        if (zIsAlive) {
            this.viewTreeObserver.removeOnPreDrawListener(this);
        } else {
            view.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view.removeOnAttachStateChangeListener(this);
        this.runnable.run();
        return false;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v2) {
        Intrinsics.checkNotNullParameter(v2, "v");
        ViewTreeObserver viewTreeObserver = v2.getViewTreeObserver();
        Intrinsics.checkNotNullExpressionValue(viewTreeObserver, "getViewTreeObserver(...)");
        this.viewTreeObserver = viewTreeObserver;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v2) {
        Intrinsics.checkNotNullParameter(v2, "v");
        boolean zIsAlive = this.viewTreeObserver.isAlive();
        View view = this.view;
        if (zIsAlive) {
            this.viewTreeObserver.removeOnPreDrawListener(this);
        } else {
            view.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view.removeOnAttachStateChangeListener(this);
    }
}
