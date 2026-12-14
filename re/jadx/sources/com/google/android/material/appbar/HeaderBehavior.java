package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.math.MathUtils;

/* JADX INFO: loaded from: classes12.dex */
abstract class HeaderBehavior<V extends View> extends ViewOffsetBehavior<V> {
    private static final int INVALID_POINTER = -1;
    public int activePointerId;

    @Nullable
    public FlingRunnable flingRunnable;
    public boolean isBeingDragged;
    public int lastMotionY;
    public OverScroller scroller;
    public int touchSlop;

    @Nullable
    public VelocityTracker velocityTracker;

    public class FlingRunnable implements Runnable {
        public final V layout;
        public final CoordinatorLayout parent;

        public FlingRunnable(CoordinatorLayout coordinatorLayout, V v2) {
            this.parent = coordinatorLayout;
            this.layout = v2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            HeaderBehavior headerBehavior;
            OverScroller overScroller;
            V v2 = this.layout;
            if (v2 == null || (overScroller = (headerBehavior = HeaderBehavior.this).scroller) == null) {
                return;
            }
            boolean zComputeScrollOffset = overScroller.computeScrollOffset();
            CoordinatorLayout coordinatorLayout = this.parent;
            if (!zComputeScrollOffset) {
                headerBehavior.onFlingFinished(coordinatorLayout, v2);
            } else {
                headerBehavior.setHeaderTopBottomOffset(coordinatorLayout, v2, headerBehavior.scroller.getCurrY());
                v2.postOnAnimation(this);
            }
        }
    }

    public HeaderBehavior() {
        this.activePointerId = -1;
        this.touchSlop = -1;
    }

    public HeaderBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.activePointerId = -1;
        this.touchSlop = -1;
    }

    public boolean canDragView(V v2) {
        return false;
    }

    public int getMaxDragOffset(@NonNull V v2) {
        return -v2.getHeight();
    }

    public int getScrollRangeForDragFling(@NonNull V v2) {
        return v2.getHeight();
    }

    public void onFlingFinished(CoordinatorLayout coordinatorLayout, V v2) {
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0046  */
    /* JADX WARN: Code duplicated, block: B:26:0x0060  */
    /* JADX WARN: Code duplicated, block: B:29:0x0065  */
    /* JADX WARN: Code duplicated, block: B:31:0x0071  */
    /* JADX WARN: Code duplicated, block: B:40:0x008b  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onInterceptTouchEvent(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v2, @NonNull MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        int y2;
        boolean z2;
        OverScroller overScroller;
        int iFindPointerIndex;
        if (this.touchSlop < 0) {
            this.touchSlop = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.isBeingDragged) {
            int i2 = this.activePointerId;
            if (i2 != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i2)) != -1) {
                int y3 = (int) motionEvent.getY(iFindPointerIndex);
                if (Math.abs(y3 - this.lastMotionY) > this.touchSlop) {
                    this.lastMotionY = y3;
                    return true;
                }
                if (motionEvent.getActionMasked() == 0) {
                    this.activePointerId = -1;
                    int x2 = (int) motionEvent.getX();
                    y2 = (int) motionEvent.getY();
                    if (canDragView(v2)) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    this.isBeingDragged = z2;
                    if (z2) {
                        this.lastMotionY = y2;
                        this.activePointerId = motionEvent.getPointerId(0);
                        if (this.velocityTracker == null) {
                            this.velocityTracker = VelocityTracker.obtain();
                        }
                        overScroller = this.scroller;
                        if (overScroller != null) {
                            this.scroller.abortAnimation();
                            return true;
                        }
                    }
                }
                velocityTracker = this.velocityTracker;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
            }
        } else {
            if (motionEvent.getActionMasked() == 0) {
                this.activePointerId = -1;
                int x3 = (int) motionEvent.getX();
                y2 = (int) motionEvent.getY();
                if (canDragView(v2) || !coordinatorLayout.isPointInChildBounds(v2, x3, y2)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                this.isBeingDragged = z2;
                if (z2) {
                    this.lastMotionY = y2;
                    this.activePointerId = motionEvent.getPointerId(0);
                    if (this.velocityTracker == null) {
                        this.velocityTracker = VelocityTracker.obtain();
                    }
                    overScroller = this.scroller;
                    if (overScroller != null && !overScroller.isFinished()) {
                        this.scroller.abortAnimation();
                        return true;
                    }
                }
            }
            velocityTracker = this.velocityTracker;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d8 A[ADDED_TO_REGION] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onTouchEvent(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v2, @NonNull MotionEvent motionEvent) {
        boolean z2;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.activePointerId);
                if (iFindPointerIndex != -1) {
                    int y2 = (int) motionEvent.getY(iFindPointerIndex);
                    int i2 = this.lastMotionY - y2;
                    this.lastMotionY = y2;
                    setHeaderTopBottomOffset(coordinatorLayout, v2, getTopBottomOffsetForScrollingSibling() - i2, getMaxDragOffset(v2), 0);
                }
            }
            if (actionMasked != 3) {
                if (actionMasked == 6) {
                    int i3 = motionEvent.getActionIndex() == 0 ? 1 : 0;
                    this.activePointerId = motionEvent.getPointerId(i3);
                    this.lastMotionY = (int) (motionEvent.getY(i3) + 0.5f);
                }
            }
            z2 = false;
            velocityTracker2 = this.velocityTracker;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            return !this.isBeingDragged || z2;
        }
        VelocityTracker velocityTracker3 = this.velocityTracker;
        if (velocityTracker3 != null) {
            velocityTracker3.addMovement(motionEvent);
            this.velocityTracker.computeCurrentVelocity(1000);
            float yVelocity = this.velocityTracker.getYVelocity(this.activePointerId);
            int i4 = -getScrollRangeForDragFling(v2);
            Runnable runnable = this.flingRunnable;
            if (runnable != null) {
                v2.removeCallbacks(runnable);
                this.flingRunnable = null;
            }
            if (this.scroller == null) {
                this.scroller = new OverScroller(v2.getContext());
            }
            this.scroller.fling(0, getTopAndBottomOffset(), 0, Math.round(yVelocity), 0, 0, i4, 0);
            if (this.scroller.computeScrollOffset()) {
                FlingRunnable flingRunnable = new FlingRunnable(coordinatorLayout, v2);
                this.flingRunnable = flingRunnable;
                v2.postOnAnimation(flingRunnable);
            } else {
                onFlingFinished(coordinatorLayout, v2);
            }
            z2 = true;
        }
        this.isBeingDragged = false;
        this.activePointerId = -1;
        velocityTracker = this.velocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.velocityTracker = null;
        }
        velocityTracker2 = this.velocityTracker;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (this.isBeingDragged) {
        }
        z2 = false;
        this.isBeingDragged = false;
        this.activePointerId = -1;
        velocityTracker = this.velocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.velocityTracker = null;
        }
        velocityTracker2 = this.velocityTracker;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (this.isBeingDragged) {
        }
    }

    public int setHeaderTopBottomOffset(CoordinatorLayout coordinatorLayout, V v2, int i2, int i3, int i4) {
        int iClamp;
        int topAndBottomOffset = getTopAndBottomOffset();
        if (i3 == 0 || topAndBottomOffset < i3 || topAndBottomOffset > i4 || topAndBottomOffset == (iClamp = MathUtils.clamp(i2, i3, i4))) {
            return 0;
        }
        setTopAndBottomOffset(iClamp);
        return topAndBottomOffset - iClamp;
    }

    public final void setHeaderTopBottomOffset(CoordinatorLayout coordinatorLayout, View view, int i2) {
        setHeaderTopBottomOffset(coordinatorLayout, view, i2, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }
}
