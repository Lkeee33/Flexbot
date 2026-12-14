package com.scandit.datacapture.core.internal.module.ui;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.scandit.datacapture.core.common.geometry.Point;
import java.util.EnumSet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class p implements GestureRecognizer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f6918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final GestureDetector f6919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public GestureListener f6920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public EnumSet f6921d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f6922e;

    public p(Context context, float f2) {
        Intrinsics.checkNotNullParameter(context, "context");
        o oVar = new o(this);
        this.f6918a = oVar;
        this.f6919b = new GestureDetector(context, oVar, new Handler(Looper.getMainLooper()));
        EnumSet enumSetNoneOf = EnumSet.noneOf(NativeGestureType.class);
        Intrinsics.checkNotNullExpressionValue(enumSetNoneOf, "noneOf(...)");
        this.f6921d = enumSetNoneOf;
        this.f6922e = 1.0f / f2;
    }

    public static final Point a(p pVar, MotionEvent motionEvent) {
        pVar.getClass();
        float x2 = motionEvent.getX();
        float f2 = pVar.f6922e;
        return new Point(x2 * f2, motionEvent.getY() * f2);
    }
}
