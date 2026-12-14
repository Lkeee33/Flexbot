package com.scandit.datacapture.barcode.internal.module.ar.ui.annotations.tip;

import android.view.ViewGroup;
import com.scandit.datacapture.core.common.geometry.Anchor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public abstract class c {
    public static final /* synthetic */ void a(a aVar, Anchor anchor) {
        float f2;
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        int i2 = b.f4135a[anchor.ordinal()];
        if (i2 == 1) {
            f2 = 180.0f;
        } else if (i2 == 2) {
            f2 = 0.0f;
        } else if (i2 == 3) {
            f2 = 90.0f;
        } else {
            if (i2 != 4) {
                throw new IllegalArgumentException("Unsupported anchor: " + anchor);
            }
            f2 = 270.0f;
        }
        aVar.setRotation(f2);
    }

    public static final /* synthetic */ void b(a aVar, Anchor anchor) {
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        int i4 = b.f4135a[anchor.ordinal()];
        int i5 = 0;
        int i6 = 1;
        if (i4 == 1) {
            i2 = 0;
            i3 = 0;
        } else if (i4 != 2) {
            if (i4 == 3) {
                i2 = 0;
                i3 = 0;
                i5 = 1;
            } else {
                if (i4 != 4) {
                    throw new IllegalArgumentException("Unsupported anchor: " + anchor);
                }
                i3 = 0;
                i2 = 1;
            }
            i6 = i3;
        } else {
            i2 = 0;
            i3 = 1;
            i6 = 0;
        }
        ViewGroup.LayoutParams layoutParams = aVar.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.setMargins(i5, i6, i2, i3);
            aVar.setLayoutParams(marginLayoutParams);
        }
    }
}
