package com.airbnb.lottie.model.content;

import android.graphics.PointF;
import androidx.media3.common.audio.DefaultGainProvider$$ExternalSyntheticLambda0;
import com.airbnb.lottie.model.CubicCurveData;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes22.dex */
public class ShapeData {
    public boolean closed;
    public final ArrayList curves;
    public PointF initialPoint;

    public ShapeData() {
        this.curves = new ArrayList();
    }

    public ShapeData(PointF pointF, boolean z2, List<CubicCurveData> list) {
        this.initialPoint = pointF;
        this.closed = z2;
        this.curves = new ArrayList(list);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShapeData{numCurves=");
        sb.append(this.curves.size());
        sb.append("closed=");
        return DefaultGainProvider$$ExternalSyntheticLambda0.m(AbstractJsonLexerKt.END_OBJ, sb, this.closed);
    }
}
