package com.airbnb.lottie.utils;

import a.V$$ExternalSyntheticOutline0;
import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.FloatRange;
import com.airbnb.lottie.animation.content.KeyPathElementContent;
import com.airbnb.lottie.model.CubicCurveData;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.ShapeData;
import com.amazon.geostudiogam.model.AttributeData$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes22.dex */
public class MiscUtils {
    private static PointF pathFromDataCurrentPoint = new PointF();

    public static PointF addPoints(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static float clamp(float f2, float f3, float f4) {
        return Math.max(f3, Math.min(f4, f2));
    }

    public static int clamp(int i2, int i3, int i4) {
        return Math.max(i3, Math.min(i4, i2));
    }

    public static boolean contains(float f2, float f3, float f4) {
        return f2 >= f3 && f2 <= f4;
    }

    private static int floorDiv(int i2, int i3) {
        int i4 = i2 / i3;
        return (((i2 ^ i3) >= 0) || i2 % i3 == 0) ? i4 : i4 - 1;
    }

    public static int floorMod(float f2, float f3) {
        return floorMod((int) f2, (int) f3);
    }

    private static int floorMod(int i2, int i3) {
        return i2 - (i3 * floorDiv(i2, i3));
    }

    public static void getPathFromData(ShapeData shapeData, Path path) {
        Path path2;
        path.reset();
        PointF pointF = shapeData.initialPoint;
        ArrayList arrayList = shapeData.curves;
        path.moveTo(pointF.x, pointF.y);
        pathFromDataCurrentPoint.set(pointF.x, pointF.y);
        int i2 = 0;
        while (i2 < arrayList.size()) {
            CubicCurveData cubicCurveData = (CubicCurveData) arrayList.get(i2);
            PointF pointF2 = cubicCurveData.controlPoint1;
            PointF pointF3 = cubicCurveData.controlPoint2;
            PointF pointF4 = cubicCurveData.vertex;
            if (pointF2.equals(pathFromDataCurrentPoint) && pointF3.equals(pointF4)) {
                path.lineTo(pointF4.x, pointF4.y);
                path2 = path;
            } else {
                path2 = path;
                path2.cubicTo(pointF2.x, pointF2.y, pointF3.x, pointF3.y, pointF4.x, pointF4.y);
            }
            pathFromDataCurrentPoint.set(pointF4.x, pointF4.y);
            i2++;
            path = path2;
        }
        Path path3 = path;
        if (shapeData.closed) {
            path3.close();
        }
    }

    public static double lerp(double d2, double d3, @FloatRange(from = 0.0d, to = 1.0d) double d4) {
        return AttributeData$$ExternalSyntheticOutline0.m(d3, d2, d4, d2);
    }

    public static float lerp(float f2, float f3, @FloatRange(from = 0.0d, to = 1.0d) float f4) {
        return V$$ExternalSyntheticOutline0.m(f3, f2, f4, f2);
    }

    public static int lerp(int i2, int i3, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        return (int) ((f2 * (i3 - i2)) + i2);
    }

    public static void resolveKeyPath(KeyPath keyPath, int i2, List<KeyPath> list, KeyPath keyPath2, KeyPathElementContent keyPathElementContent) {
        if (keyPath.fullyResolvesTo(i2, keyPathElementContent.getName())) {
            String name = keyPathElementContent.getName();
            keyPath2.getClass();
            KeyPath keyPath3 = new KeyPath(keyPath2);
            keyPath3.keys.add(name);
            KeyPath keyPath4 = new KeyPath(keyPath3);
            keyPath4.resolvedElement = keyPathElementContent;
            list.add(keyPath4);
        }
    }
}
