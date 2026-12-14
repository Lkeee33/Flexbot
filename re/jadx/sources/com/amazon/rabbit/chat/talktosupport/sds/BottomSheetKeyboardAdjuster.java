package com.amazon.rabbit.chat.talktosupport.sds;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.amazon.rabbit.android.log.RLog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BottomSheetKeyboardAdjuster.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/chat/talktosupport/sds/BottomSheetKeyboardAdjuster;", "", "decorView", "Landroid/view/View;", "targetView", "<init>", "(Landroid/view/View;Landroid/view/View;)V", "layoutListener", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "start", "", "stop", "Companion", "RouteExplainability-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BottomSheetKeyboardAdjuster {
    private static final float KEYBOARD_VISIBILITY_THRESHOLD = 0.15f;
    private static final String TAG = "BottomSheetKeyboardAdjuster";
    private final View decorView;
    private ViewTreeObserver.OnGlobalLayoutListener layoutListener;
    private final View targetView;

    public BottomSheetKeyboardAdjuster(View decorView, View targetView) {
        Intrinsics.checkNotNullParameter(decorView, "decorView");
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        this.decorView = decorView;
        this.targetView = targetView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$1(BottomSheetKeyboardAdjuster bottomSheetKeyboardAdjuster) {
        Rect rect = new Rect();
        bottomSheetKeyboardAdjuster.decorView.getWindowVisibleDisplayFrame(rect);
        int height = bottomSheetKeyboardAdjuster.decorView.getRootView().getHeight();
        int i2 = rect.bottom;
        int i3 = rect.top;
        int i4 = ((float) (height - (i2 - i3))) > ((float) height) * 0.15f ? i2 - i3 : -2;
        if (bottomSheetKeyboardAdjuster.targetView.getLayoutParams().height != i4) {
            View view = bottomSheetKeyboardAdjuster.targetView;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = i4;
            view.setLayoutParams(layoutParams);
            bottomSheetKeyboardAdjuster.targetView.requestLayout();
        }
    }

    public final void start() {
        if (this.layoutListener != null) {
            return;
        }
        RLog.i(TAG, "[BottomSheetKeyboardAdjuster] Starting keyboard observation", (Throwable) null);
        this.layoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.amazon.rabbit.chat.talktosupport.sds.BottomSheetKeyboardAdjuster$$ExternalSyntheticLambda0
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                BottomSheetKeyboardAdjuster.start$lambda$1(this.f$0);
            }
        };
        this.decorView.getViewTreeObserver().addOnGlobalLayoutListener(this.layoutListener);
    }

    public final void stop() {
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = this.layoutListener;
        if (onGlobalLayoutListener != null) {
            RLog.i(TAG, "[BottomSheetKeyboardAdjuster] Stopping keyboard observation", (Throwable) null);
            this.decorView.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }
        this.layoutListener = null;
    }
}
