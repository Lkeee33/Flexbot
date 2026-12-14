package org.reactnative.maskedview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.view.View;
import com.amazon.mobile.attestation.AttestationMetricValue;
import com.facebook.react.views.view.ReactViewGroup;

/* JADX INFO: loaded from: classes21.dex */
public class RNCMaskedView extends ReactViewGroup {
    private static final String TAG = "RNCMaskedView";
    public Bitmap mBitmapMask;
    public boolean mBitmapMaskInvalidated;
    public final Paint mPaint;
    public final PorterDuffXfermode mPorterDuffXferMode;
    public int mRenderingMode;

    public RNCMaskedView(Context context) {
        super(context);
        this.mBitmapMask = null;
        this.mBitmapMaskInvalidated = false;
        this.mRenderingMode = 2;
        this.mPaint = new Paint(1);
        this.mPorterDuffXferMode = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
    }

    public static Bitmap getBitmapFromView(View view) {
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        if (view.getMeasuredWidth() <= 0 || view.getMeasuredHeight() <= 0) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getMeasuredWidth(), view.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        view.draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.mBitmapMaskInvalidated) {
            View childAt = getChildAt(0);
            if (childAt != null) {
                childAt.setVisibility(0);
                Bitmap bitmap = this.mBitmapMask;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                this.mBitmapMask = getBitmapFromView(childAt);
                childAt.setVisibility(4);
            }
            this.mBitmapMaskInvalidated = false;
        }
        if (this.mBitmapMask != null) {
            int i2 = this.mRenderingMode;
            Paint paint = this.mPaint;
            setLayerType(i2, paint);
            paint.setXfermode(this.mPorterDuffXferMode);
            canvas.drawBitmap(this.mBitmapMask, 0.0f, 0.0f, paint);
            paint.setXfermode(null);
        }
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mBitmapMaskInvalidated = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        View childAt;
        super.onDescendantInvalidated(view, view2);
        if (!this.mBitmapMaskInvalidated && (childAt = getChildAt(0)) != null && childAt.equals(view)) {
            this.mBitmapMaskInvalidated = true;
        }
        invalidate();
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        super.onLayout(z2, i2, i3, i4, i5);
        if (z2) {
            this.mBitmapMaskInvalidated = true;
        }
    }

    public void setRenderingMode(String str) {
        this.mRenderingMode = str.equals(AttestationMetricValue.KEYSTORE_SOFTWARE) ? 1 : 2;
    }
}
