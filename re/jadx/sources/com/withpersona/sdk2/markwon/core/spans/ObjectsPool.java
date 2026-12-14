package com.withpersona.sdk2.markwon.core.spans;

import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes19.dex */
public abstract class ObjectsPool {
    private static final Rect RECT = new Rect();
    private static final RectF RECT_F = new RectF();
    private static final Paint PAINT = new Paint(1);

    private ObjectsPool() {
    }

    public static Paint paint() {
        return PAINT;
    }

    public static Rect rect() {
        return RECT;
    }

    public static RectF rectF() {
        return RECT_F;
    }
}
