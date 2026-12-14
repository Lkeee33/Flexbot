package com.scandit.datacapture.barcode.internal.module.count.ui.barcodeindicator;

import com.scandit.datacapture.core.common.geometry.Point;
import com.scandit.datacapture.core.internal.sdk.common.geometry.Vector;
import com.scandit.datacapture.core.internal.sdk.extensions.PointExtensionsKt;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX INFO: loaded from: classes19.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Point f4280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f4281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Vector f4282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z f4283d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f4284e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ G f4285f;

    public E(G g2, Point center, float f2, Vector normalizedVector, z clusterIndicatorInfo) {
        Intrinsics.checkNotNullParameter(center, "center");
        Intrinsics.checkNotNullParameter(normalizedVector, "normalizedVector");
        Intrinsics.checkNotNullParameter(clusterIndicatorInfo, "clusterIndicatorInfo");
        this.f4285f = g2;
        this.f4280a = center;
        this.f4281b = f2;
        this.f4282c = normalizedVector;
        this.f4283d = clusterIndicatorInfo;
        this.f4284e = new ArrayList();
    }

    public static float a(float f2, int i2) {
        S.f4326a.getClass();
        return RangesKt___RangesKt.coerceIn((f2 / (((Number) Q.f4325b.getValue()).floatValue() * i2)) * 1.2f, 0.5f, 1.0f);
    }

    public static Point a(int i2, Point point, float f2, int i3, Vector vector) {
        S.f4326a.getClass();
        float fFloatValue = ((Number) Q.f4325b.getValue()).floatValue() * (((-i3) / 2.0f) + i2 + 0.5f) * f2;
        return PointExtensionsKt.plus(point, new Point(vector.f7003a * fFloatValue, vector.f7004b * fFloatValue));
    }

    public final L a(int i2, Function0 function0) {
        ArrayList arrayList = this.f4284e;
        L l2 = (L) CollectionsKt___CollectionsKt.getOrNull(arrayList, i2);
        if (l2 != null) {
            return l2;
        }
        L l3 = (L) function0.invoke();
        G g2 = this.f4285f;
        g2.f4287a.addView(l3);
        arrayList.add(l3);
        if (g2.f4289c) {
            l3.b(false);
            l3.m20761a();
            return l3;
        }
        L.b(l3.f4307b, true);
        l3.f4308c.a(true);
        return l3;
    }
}
