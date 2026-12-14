package jp.co.recruit_lifestyle.android.floatingview;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.amazon.rabbit.android.presentation.view.FloatingViewService;

/* JADX INFO: loaded from: classes20.dex */
public final class FullscreenObserverView extends View implements ViewTreeObserver.OnGlobalLayoutListener, View.OnSystemUiVisibilityChangeListener {
    static final int NO_LAST_VISIBILITY = -1;
    private static final int OVERLAY_TYPE = 2038;
    public int mLastUiVisibility;
    public final WindowManager.LayoutParams mParams;
    public final FloatingViewManager mScreenChangedListener;
    public final Rect mWindowRect;

    public FullscreenObserverView(FloatingViewService floatingViewService, FloatingViewManager floatingViewManager) {
        super(floatingViewService);
        this.mScreenChangedListener = floatingViewManager;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.mParams = layoutParams;
        layoutParams.width = 1;
        layoutParams.height = -1;
        layoutParams.type = OVERLAY_TYPE;
        layoutParams.flags = 56;
        layoutParams.format = -3;
        this.mWindowRect = new Rect();
        this.mLastUiVisibility = -1;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnGlobalLayoutListener(this);
        setOnSystemUiVisibilityChangeListener(this);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        getViewTreeObserver().removeOnGlobalLayoutListener(this);
        setOnSystemUiVisibilityChangeListener(null);
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        FloatingViewManager floatingViewManager = this.mScreenChangedListener;
        if (floatingViewManager != null) {
            Rect rect = this.mWindowRect;
            getWindowVisibleDisplayFrame(rect);
            floatingViewManager.onScreenChanged(this.mLastUiVisibility, rect);
        }
    }

    @Override // android.view.View.OnSystemUiVisibilityChangeListener
    public final void onSystemUiVisibilityChange(int i2) {
        this.mLastUiVisibility = i2;
        FloatingViewManager floatingViewManager = this.mScreenChangedListener;
        if (floatingViewManager != null) {
            Rect rect = this.mWindowRect;
            getWindowVisibleDisplayFrame(rect);
            floatingViewManager.onScreenChanged(i2, rect);
        }
    }
}
