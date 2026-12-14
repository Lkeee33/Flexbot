package jp.co.recruit_lifestyle.android.floatingview;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.amazon.rabbit.android.presentation.view.FloatingViewService;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes20.dex */
public final class FloatingViewManager implements View.OnTouchListener, TrashViewListener {
    public static final int DISPLAY_MODE_HIDE_ALWAYS = 2;
    public static final int DISPLAY_MODE_HIDE_FULLSCREEN = 3;
    public static final int DISPLAY_MODE_SHOW_ALWAYS = 1;
    public static final int MOVE_DIRECTION_DEFAULT = 0;
    public static final int MOVE_DIRECTION_LEFT = 1;
    public static final int MOVE_DIRECTION_NEAREST = 4;
    public static final int MOVE_DIRECTION_NONE = 3;
    public static final int MOVE_DIRECTION_RIGHT = 2;
    public static final int MOVE_DIRECTION_THROWN = 5;
    public static final float SHAPE_CIRCLE = 1.0f;
    public static final float SHAPE_RECTANGLE = 1.4142f;
    public final FloatingViewService mContext;
    public final FloatingViewService mFloatingViewListener;
    public final FullscreenObserverView mFullscreenObserverView;
    public final Resources mResources;
    public FloatingView mTargetFloatingView;
    public final TrashView mTrashView;
    public final WindowManager mWindowManager;
    public final DisplayMetrics mDisplayMetrics = new DisplayMetrics();
    public final Rect mFloatingViewRect = new Rect();
    public final Rect mTrashViewRect = new Rect();
    public boolean mIsMoveAccept = false;
    public final int mDisplayMode = 3;
    public final Rect mSafeInsetRect = new Rect();
    public final ArrayList<FloatingView> mFloatingViewList = new ArrayList<>();

    public static class Options {
        public int moveDirection = 0;
    }

    public FloatingViewManager(FloatingViewService floatingViewService, FloatingViewService floatingViewService2) {
        this.mContext = floatingViewService;
        this.mResources = floatingViewService.getResources();
        this.mWindowManager = (WindowManager) floatingViewService.getSystemService("window");
        this.mFloatingViewListener = floatingViewService2;
        this.mFullscreenObserverView = new FullscreenObserverView(floatingViewService, this);
        this.mTrashView = new TrashView(floatingViewService);
    }

    public static Rect findCutoutSafeArea(@NonNull Activity activity) {
        DisplayCutout displayCutout;
        Rect rect = new Rect();
        WindowInsets rootWindowInsets = activity.getWindow().getDecorView().getRootWindowInsets();
        if (rootWindowInsets != null && (displayCutout = rootWindowInsets.getDisplayCutout()) != null) {
            rect.set(displayCutout.getSafeInsetLeft(), displayCutout.getSafeInsetTop(), displayCutout.getSafeInsetRight(), displayCutout.getSafeInsetBottom());
        }
        return rect;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0028  */
    /* JADX WARN: Code duplicated, block: B:13:0x002a  */
    public final void onScreenChanged(int i2, Rect rect) {
        boolean z2;
        boolean z3 = rect.top == 0;
        if (i2 == -1) {
            Display defaultDisplay = this.mWindowManager.getDefaultDisplay();
            DisplayMetrics displayMetrics = this.mDisplayMetrics;
            defaultDisplay.getRealMetrics(displayMetrics);
            if (rect.width() - displayMetrics.widthPixels == 0 && rect.bottom - displayMetrics.heightPixels == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else if ((i2 & 2) == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z4 = this.mResources.getConfiguration().orientation == 1;
        FloatingView floatingView = this.mTargetFloatingView;
        int i3 = floatingView.mBaseNavigationBarRotatedHeight;
        Rect rect2 = floatingView.mSafeInsetRect;
        int i4 = floatingView.mBaseStatusBarRotatedHeight;
        if (z3) {
            floatingView.mStatusBarHeight = 0;
        } else if (rect2.top != 0) {
            if (z4) {
                floatingView.mStatusBarHeight = 0;
            } else {
                floatingView.mStatusBarHeight = i4;
            }
        } else if (z4) {
            floatingView.mStatusBarHeight = floatingView.mBaseStatusBarHeight;
        } else {
            floatingView.mStatusBarHeight = i4;
        }
        int i5 = rect.left;
        if (rect2.bottom != 0) {
            floatingView.mTouchXOffset = i5;
        } else {
            floatingView.mTouchXOffset = (z2 || i5 <= 0) ? 0 : i3;
        }
        floatingView.mTouchYOffset = z4 ? rect2.top : 0;
        boolean zHasSoftNavigationBar = floatingView.hasSoftNavigationBar();
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        floatingView.mWindowManager.getDefaultDisplay().getRealMetrics(displayMetrics2);
        int i6 = displayMetrics2.heightPixels - rect.bottom;
        int i7 = displayMetrics2.widthPixels - floatingView.mMetrics.widthPixels;
        int i8 = floatingView.mBaseNavigationBarHeight;
        int i9 = i8 - i6;
        if (!z2) {
            if (((i9 == 0 || i8 != 0) && (zHasSoftNavigationBar || i8 == 0)) || zHasSoftNavigationBar) {
                floatingView.mNavigationBarVerticalOffset = 0;
            } else {
                floatingView.mNavigationBarVerticalOffset = -i6;
            }
            floatingView.mNavigationBarHorizontalOffset = 0;
        } else if (z4) {
            if (zHasSoftNavigationBar || i8 == 0) {
                floatingView.mNavigationBarVerticalOffset = i8;
            } else {
                floatingView.mNavigationBarVerticalOffset = 0;
            }
            floatingView.mNavigationBarHorizontalOffset = 0;
        } else if (floatingView.mIsTablet) {
            floatingView.mNavigationBarVerticalOffset = i3;
            floatingView.mNavigationBarHorizontalOffset = 0;
        } else {
            floatingView.mNavigationBarVerticalOffset = 0;
            if (!zHasSoftNavigationBar && i3 != 0) {
                floatingView.mNavigationBarHorizontalOffset = 0;
            } else if (zHasSoftNavigationBar && i3 == 0) {
                floatingView.mNavigationBarHorizontalOffset = i7;
            } else {
                floatingView.mNavigationBarHorizontalOffset = i3;
            }
        }
        floatingView.refreshLimitRect();
        if (this.mDisplayMode != 3) {
            return;
        }
        this.mIsMoveAccept = false;
        FloatingView floatingView2 = this.mTargetFloatingView;
        FloatingView.FloatingAnimationHandler floatingAnimationHandler = floatingView2.mAnimationHandler;
        int i10 = floatingAnimationHandler.mState;
        TrashView trashView = this.mTrashView;
        if (i10 == 0) {
            ArrayList<FloatingView> arrayList = this.mFloatingViewList;
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                arrayList.get(i11).setVisibility(z3 ? 8 : 0);
            }
            TrashView.AnimationHandler animationHandler = trashView.mAnimationHandler;
            animationHandler.removeMessages(1);
            animationHandler.removeMessages(2);
            animationHandler.sendAnimationMessage(3);
            ImageView imageView = trashView.mActionTrashIconView;
            imageView.setScaleX(1.0f);
            imageView.setScaleY(1.0f);
            return;
        }
        if (i10 == 1) {
            if (i10 != 2) {
                floatingAnimationHandler.mIsChangeState = true;
            }
            floatingAnimationHandler.mState = 2;
            floatingView2.mIsMoveAccept = false;
            floatingView2.setVisibility(8);
            TrashView.AnimationHandler animationHandler2 = trashView.mAnimationHandler;
            animationHandler2.removeMessages(1);
            animationHandler2.removeMessages(2);
            animationHandler2.sendAnimationMessage(3);
            ImageView imageView2 = trashView.mActionTrashIconView;
            imageView2.setScaleX(1.0f);
            imageView2.setScaleY(1.0f);
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z2;
        boolean zIntersects;
        int action = motionEvent.getAction();
        if (action != 0 && !this.mIsMoveAccept) {
            return false;
        }
        int i2 = this.mTargetFloatingView.mAnimationHandler.mState;
        FloatingView floatingView = (FloatingView) view;
        this.mTargetFloatingView = floatingView;
        Rect rect = this.mFloatingViewRect;
        TrashView trashView = this.mTrashView;
        if (action == 0) {
            this.mIsMoveAccept = true;
        } else if (action == 2) {
            boolean z3 = trashView.mIsEnabled;
            FrameLayout frameLayout = trashView.mRootView;
            FrameLayout frameLayout2 = trashView.mTrashIconRootView;
            ImageView imageView = trashView.mFixedTrashIconView;
            if (z3) {
                float paddingLeft = imageView.getPaddingLeft();
                float paddingTop = imageView.getPaddingTop();
                float width = (imageView.getWidth() - paddingLeft) - imageView.getPaddingRight();
                float height = (imageView.getHeight() - paddingTop) - imageView.getPaddingBottom();
                float x2 = frameLayout2.getX() + paddingLeft;
                float height2 = ((frameLayout.getHeight() - frameLayout2.getY()) - paddingTop) - height;
                DisplayMetrics displayMetrics = trashView.mMetrics;
                int i3 = (int) (x2 - (displayMetrics.density * 30.0f));
                int i4 = -frameLayout.getHeight();
                float f2 = displayMetrics.density;
                float f3 = 30.0f * f2;
                int i5 = (int) ((f2 * 4.0f) + height2 + height);
                Rect rect2 = this.mTrashViewRect;
                rect2.set(i3, i4, (int) (f3 + x2 + width), i5);
                FloatingView floatingView2 = this.mTargetFloatingView;
                int xByTouch = floatingView2.getXByTouch();
                int yByTouch = floatingView2.getYByTouch();
                rect.set(xByTouch, yByTouch, floatingView2.getWidth() + xByTouch, floatingView2.getHeight() + yByTouch);
                zIntersects = Rect.intersects(rect2, rect);
            } else {
                zIntersects = false;
            }
            boolean z4 = i2 == 1;
            if (zIntersects) {
                FloatingView floatingView3 = this.mTargetFloatingView;
                float paddingLeft2 = imageView.getPaddingLeft();
                int width2 = (int) ((((imageView.getWidth() - paddingLeft2) - imageView.getPaddingRight()) / 2.0f) + frameLayout2.getX() + paddingLeft2);
                float height3 = imageView.getHeight();
                float paddingBottom = imageView.getPaddingBottom();
                int paddingTop2 = (int) ((((height3 - imageView.getPaddingTop()) - paddingBottom) / 2.0f) + ((frameLayout.getHeight() - frameLayout2.getY()) - height3) + paddingBottom);
                FloatingView.FloatingAnimationHandler floatingAnimationHandler = floatingView3.mAnimationHandler;
                if (floatingAnimationHandler.mState != 1) {
                    floatingAnimationHandler.mIsChangeState = true;
                }
                floatingAnimationHandler.mState = 1;
                floatingAnimationHandler.mTargetPositionX = width2;
                floatingAnimationHandler.mTargetPositionY = paddingTop2;
            }
            if (zIntersects && !z4) {
                this.mTargetFloatingView.performHapticFeedback(0);
            } else if (!zIntersects && z4) {
                FloatingView floatingView4 = this.mTargetFloatingView;
                FloatingView.FloatingAnimationHandler floatingAnimationHandler2 = floatingView4.mAnimationHandler;
                if (floatingAnimationHandler2.mState != 0) {
                    floatingAnimationHandler2.mIsChangeState = true;
                }
                floatingAnimationHandler2.mState = 0;
                float xByTouch2 = floatingView4.getXByTouch();
                float yByTouch2 = floatingView4.getYByTouch();
                floatingAnimationHandler2.mTouchPositionX = xByTouch2;
                floatingAnimationHandler2.mTouchPositionY = yByTouch2;
            }
        } else if (action == 1 || action == 3) {
            if (i2 == 1) {
                FloatingView.FloatingAnimationHandler floatingAnimationHandler3 = floatingView.mAnimationHandler;
                if (floatingAnimationHandler3.mState != 2) {
                    floatingAnimationHandler3.mIsChangeState = true;
                }
                floatingAnimationHandler3.mState = 2;
                z2 = false;
                floatingView.mIsMoveAccept = false;
                floatingView.setVisibility(8);
                trashView.getClass();
            } else {
                z2 = false;
            }
            this.mIsMoveAccept = z2;
            FloatingViewService floatingViewService = this.mFloatingViewListener;
            if (floatingViewService != null) {
                FloatingView floatingView5 = this.mTargetFloatingView;
                boolean z5 = floatingView5.mAnimationHandler.mState == 2;
                WindowManager.LayoutParams layoutParams = floatingView5.mParams;
                floatingViewService.onTouchFinished(z5, layoutParams.x, layoutParams.y);
            }
        }
        if (i2 == 1) {
            trashView.onTouchFloatingView(motionEvent, rect.left, rect.top);
            return false;
        }
        WindowManager.LayoutParams layoutParams2 = this.mTargetFloatingView.mParams;
        trashView.onTouchFloatingView(motionEvent, layoutParams2.x, layoutParams2.y);
        return false;
    }

    public final void onTrashAnimationEnd() {
        FloatingViewService floatingViewService;
        FloatingView floatingView = this.mTargetFloatingView;
        int i2 = floatingView.mAnimationHandler.mState;
        ArrayList<FloatingView> arrayList = this.mFloatingViewList;
        if (i2 == 2) {
            int iIndexOf = arrayList.indexOf(floatingView);
            if (iIndexOf != -1) {
                try {
                    this.mWindowManager.removeViewImmediate(floatingView);
                } catch (IllegalArgumentException unused) {
                }
                arrayList.remove(iIndexOf);
            }
            if (arrayList.isEmpty() && (floatingViewService = this.mFloatingViewListener) != null) {
                floatingViewService.onFinishFloatingView();
            }
        }
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.get(i3).mIsDraggable = true;
        }
    }

    public final void removeAllViewToWindow() {
        WindowManager windowManager = this.mWindowManager;
        try {
            windowManager.removeViewImmediate(this.mFullscreenObserverView);
        } catch (IllegalArgumentException unused) {
        }
        try {
            windowManager.removeViewImmediate(this.mTrashView);
        } catch (IllegalArgumentException unused2) {
        }
        ArrayList<FloatingView> arrayList = this.mFloatingViewList;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            try {
                windowManager.removeViewImmediate(arrayList.get(i2));
            } catch (IllegalArgumentException unused3) {
            }
        }
        arrayList.clear();
    }
}
