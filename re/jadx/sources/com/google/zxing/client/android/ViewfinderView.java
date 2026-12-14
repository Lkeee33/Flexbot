package com.google.zxing.client.android;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import com.google.zxing.ResultPoint;
import com.google.zxing.client.android.camera.CameraManager;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes15.dex */
public final class ViewfinderView extends View {
    private static final long ANIMATION_DELAY = 80;
    private static final int CURRENT_POINT_OPACITY = 160;
    private static final int MAX_RESULT_POINTS = 20;
    private static final int POINT_SIZE = 6;
    public CameraManager cameraManager;
    public ArrayList lastPossibleResultPoints;
    public final int maskColor;
    public final Paint paint;
    public ArrayList possibleResultPoints;
    public final int resultPointColor;

    public ViewfinderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.paint = new Paint(1);
        Resources resources = getResources();
        this.maskColor = resources.getColor(R$color.viewfinder_mask);
        resources.getColor(R$color.result_view);
        this.resultPointColor = resources.getColor(R$color.possible_result_points);
        this.possibleResultPoints = new ArrayList(5);
        this.lastPossibleResultPoints = null;
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    public final void onDraw(Canvas canvas) {
        CameraManager cameraManager = this.cameraManager;
        if (cameraManager == null) {
            return;
        }
        Rect framingRect = cameraManager.getFramingRect();
        Rect framingRectInPreview = this.cameraManager.getFramingRectInPreview();
        if (framingRect == null || framingRectInPreview == null) {
            return;
        }
        this.paint.setColor(this.maskColor);
        float fWidth = framingRect.width() / framingRectInPreview.width();
        float fHeight = framingRect.height() / framingRectInPreview.height();
        ArrayList<ResultPoint> arrayList = this.possibleResultPoints;
        ArrayList<ResultPoint> arrayList2 = this.lastPossibleResultPoints;
        int i2 = framingRect.left;
        int i3 = framingRect.top;
        if (arrayList.isEmpty()) {
            this.lastPossibleResultPoints = null;
        } else {
            this.possibleResultPoints = new ArrayList(5);
            this.lastPossibleResultPoints = arrayList;
            this.paint.setAlpha(160);
            this.paint.setColor(this.resultPointColor);
            synchronized (arrayList) {
                try {
                    for (ResultPoint resultPoint : arrayList) {
                        canvas.drawCircle(((int) (resultPoint.f3332x * fWidth)) + i2, ((int) (resultPoint.f3333y * fHeight)) + i3, 6.0f, this.paint);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (arrayList2 != null) {
            this.paint.setAlpha(80);
            this.paint.setColor(this.resultPointColor);
            synchronized (arrayList2) {
                try {
                    for (ResultPoint resultPoint2 : arrayList2) {
                        canvas.drawCircle(((int) (resultPoint2.f3332x * fWidth)) + i2, ((int) (resultPoint2.f3333y * fHeight)) + i3, 3.0f, this.paint);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        postInvalidateDelayed(80L, framingRect.left - 6, framingRect.top - 6, framingRect.right + 6, framingRect.bottom + 6);
    }

    public void setCameraManager(CameraManager cameraManager) {
        this.cameraManager = cameraManager;
    }
}
