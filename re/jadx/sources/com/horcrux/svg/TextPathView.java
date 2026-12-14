package com.horcrux.svg;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;

/* JADX INFO: loaded from: classes15.dex */
@SuppressLint({"ViewConstructor"})
public final class TextPathView extends TextView {
    public String mHref;
    public TextProperties$TextPathMidLine mMidLine;
    public TextProperties$TextPathSide mSide;
    public SVGLength mStartOffset;

    @Override // com.horcrux.svg.TextView, com.horcrux.svg.GroupView, com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public final void draw(Canvas canvas, Paint paint, float f2) {
        drawGroup(canvas, paint, f2);
    }

    @Override // com.horcrux.svg.TextView, com.horcrux.svg.GroupView, com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public final Path getPath(Canvas canvas, Paint paint) {
        return getGroupPath(canvas, paint);
    }

    @Override // com.horcrux.svg.GroupView
    public final void popGlyphContext() {
    }

    @Override // com.horcrux.svg.TextView, com.horcrux.svg.GroupView
    public final void pushGlyphContext() {
    }

    @Override // com.horcrux.svg.TextView
    public final void setMethod(String str) {
        TextProperties$TextPathMethod.valueOf(str);
        invalidate();
    }
}
