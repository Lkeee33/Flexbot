package com.airbnb.lottie.animation.keyframe;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.model.CubicCurveData;
import com.airbnb.lottie.model.content.ShapeData;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.Keyframe;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes22.dex */
public final class ShapeKeyframeAnimation extends BaseKeyframeAnimation<ShapeData, Path> {
    public final Path tempPath;
    public final ShapeData tempShapeData;

    public ShapeKeyframeAnimation(List<Keyframe<ShapeData>> list) {
        super(list);
        this.tempShapeData = new ShapeData();
        this.tempPath = new Path();
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public final Path getValue(Keyframe<ShapeData> keyframe, float f2) {
        ShapeData shapeData = keyframe.startValue;
        ShapeData shapeData2 = keyframe.endValue;
        ShapeData shapeData3 = this.tempShapeData;
        ArrayList arrayList = shapeData3.curves;
        if (shapeData3.initialPoint == null) {
            shapeData3.initialPoint = new PointF();
        }
        boolean z2 = shapeData.closed;
        ArrayList arrayList2 = shapeData.curves;
        shapeData3.closed = z2 || shapeData2.closed;
        int size = arrayList2.size();
        ArrayList arrayList3 = shapeData2.curves;
        if (size != arrayList3.size()) {
            Logger.warning("Curves must have the same number of control points. Shape 1: " + arrayList2.size() + "\tShape 2: " + arrayList3.size());
        }
        int iMin = Math.min(arrayList2.size(), arrayList3.size());
        if (arrayList.size() < iMin) {
            for (int size2 = arrayList.size(); size2 < iMin; size2++) {
                arrayList.add(new CubicCurveData());
            }
        } else if (arrayList.size() > iMin) {
            for (int size3 = arrayList.size() - 1; size3 >= iMin; size3--) {
                arrayList.remove(arrayList.size() - 1);
            }
        }
        PointF pointF = shapeData.initialPoint;
        PointF pointF2 = shapeData2.initialPoint;
        float fLerp = MiscUtils.lerp(pointF.x, pointF2.x, f2);
        float fLerp2 = MiscUtils.lerp(pointF.y, pointF2.y, f2);
        if (shapeData3.initialPoint == null) {
            shapeData3.initialPoint = new PointF();
        }
        shapeData3.initialPoint.set(fLerp, fLerp2);
        for (int size4 = arrayList.size() - 1; size4 >= 0; size4--) {
            CubicCurveData cubicCurveData = (CubicCurveData) arrayList2.get(size4);
            CubicCurveData cubicCurveData2 = (CubicCurveData) arrayList3.get(size4);
            PointF pointF3 = cubicCurveData.controlPoint1;
            PointF pointF4 = cubicCurveData.controlPoint2;
            PointF pointF5 = cubicCurveData.vertex;
            PointF pointF6 = cubicCurveData2.controlPoint1;
            PointF pointF7 = cubicCurveData2.controlPoint2;
            PointF pointF8 = cubicCurveData2.vertex;
            ((CubicCurveData) arrayList.get(size4)).controlPoint1.set(MiscUtils.lerp(pointF3.x, pointF6.x, f2), MiscUtils.lerp(pointF3.y, pointF6.y, f2));
            ((CubicCurveData) arrayList.get(size4)).controlPoint2.set(MiscUtils.lerp(pointF4.x, pointF7.x, f2), MiscUtils.lerp(pointF4.y, pointF7.y, f2));
            ((CubicCurveData) arrayList.get(size4)).vertex.set(MiscUtils.lerp(pointF5.x, pointF8.x, f2), MiscUtils.lerp(pointF5.y, pointF8.y, f2));
        }
        Path path = this.tempPath;
        MiscUtils.getPathFromData(shapeData3, path);
        return path;
    }
}
