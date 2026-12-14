package com.scandit.datacapture.barcode.internal.module.count.ui.barcodeindicator;

import com.scandit.datacapture.core.common.geometry.Point;
import com.scandit.datacapture.core.common.geometry.Quadrilateral;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Quadrilateral f4331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Point f4332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f4333d;

    public V(int i2, Quadrilateral position, Point centerPosition, float f2) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(centerPosition, "centerPosition");
        this.f4330a = i2;
        this.f4331b = position;
        this.f4332c = centerPosition;
        this.f4333d = f2;
    }
}
