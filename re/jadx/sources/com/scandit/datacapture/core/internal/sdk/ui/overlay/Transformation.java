package com.scandit.datacapture.core.internal.sdk.ui.overlay;

import com.scandit.datacapture.core.common.geometry.Point;
import com.scandit.datacapture.core.internal.sdk.common.geometry.PointUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class Transformation {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Transformation f7297d = new Transformation(PointUtilsKt.getPOINT_ZERO());

    public static final class Companion {
    }

    public Transformation(Point rotationPivot) {
        Intrinsics.checkNotNullParameter(rotationPivot, "rotationPivot");
    }
}
