package com.scandit.datacapture.barcode.internal.module.ui.popover;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class LinearPopoverButtonViewSettings {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Typeface f5540k = Typeface.DEFAULT;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Lazy f5541l = LazyKt.lazy(C3071h.f5576a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Drawable f5543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5545d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f5546e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5547f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Typeface f5548g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f5549i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f5550j;

    public LinearPopoverButtonViewSettings(int i2, Drawable drawable, String title, String str) {
        int iIntValue = ((Number) f5541l.getValue()).intValue();
        Typeface typeface = f5540k;
        Intrinsics.checkNotNullExpressionValue(typeface, "DEFAULT_TYPE_FACE");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(typeface, "typeface");
        this.f5542a = i2;
        this.f5543b = drawable;
        this.f5544c = title;
        this.f5545d = str;
        this.f5546e = 10.0f;
        this.f5547f = iIntValue;
        this.f5548g = typeface;
        this.f5549i = true;
        this.f5550j = true;
    }
}
