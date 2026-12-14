package com.scandit.datacapture.barcode.internal.module.count.ui;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Size;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f4258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f4259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Size f4261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SharedPreferences f4262e;

    public a(int i2, Context context, float f2, float f3) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f4258a = f2;
        this.f4259b = f3;
        this.f4260c = i2;
        this.f4261d = new Size(0, 0);
        this.f4262e = context.getSharedPreferences("com.scandit.barcode.count_shutter_button", 0);
    }
}
