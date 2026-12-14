package com.amazon.rabbit.android.presentation.core;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.drawerlayout.widget.DrawerLayout;
import com.amazon.rabbit.android.log.RLog;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public class RabbitDrawerLayout extends DrawerLayout {
    private static final String TAG = "RabbitDrawerLayout";
    private boolean mIsDisallowIntercept;

    public RabbitDrawerLayout(Context context) {
        super(context);
        this.mIsDisallowIntercept = false;
    }

    public RabbitDrawerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mIsDisallowIntercept = false;
    }

    public RabbitDrawerLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.mIsDisallowIntercept = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        try {
            if (motionEvent.getPointerCount() <= 1 || !this.mIsDisallowIntercept) {
                return super.dispatchTouchEvent(motionEvent);
            }
            requestDisallowInterceptTouchEvent(false);
            boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
            requestDisallowInterceptTouchEvent(true);
            return zDispatchTouchEvent;
        } catch (IllegalArgumentException | IndexOutOfBoundsException e2) {
            RLog.wtf(TAG, "Exception on the touch event for RabbitDrawerLayout", e2);
            return true;
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout, android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z2) {
        this.mIsDisallowIntercept = z2;
        super.requestDisallowInterceptTouchEvent(z2);
    }
}
