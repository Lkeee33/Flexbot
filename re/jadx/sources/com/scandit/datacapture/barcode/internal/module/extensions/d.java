package com.scandit.datacapture.barcode.internal.module.extensions;

import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public abstract class d {
    public static final void a(View view, ViewGroup parent) {
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = view.getLayoutParams().width;
        if (i2 != -2) {
            iMakeMeasureSpec = i2 != -1 ? View.MeasureSpec.makeMeasureSpec(view.getLayoutParams().width, 1073741824) : View.MeasureSpec.makeMeasureSpec(parent.getWidth(), 1073741824);
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(parent.getWidth(), Integer.MIN_VALUE);
        }
        int i3 = view.getLayoutParams().height;
        if (i3 != -2) {
            iMakeMeasureSpec2 = i3 != -1 ? View.MeasureSpec.makeMeasureSpec(view.getLayoutParams().height, 1073741824) : View.MeasureSpec.makeMeasureSpec(parent.getHeight(), 1073741824);
        } else {
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(parent.getHeight(), Integer.MIN_VALUE);
        }
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
    }
}
