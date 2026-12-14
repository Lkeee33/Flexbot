package com.scandit.datacapture.barcode.internal.module.spark.ui.minipreview;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.scandit.datacapture.barcode.internal.module.spark.ui.E;
import com.scandit.datacapture.barcode.spark.ui.SparkScanMiniPreviewSize;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.scandit.datacapture.barcode.internal.module.spark.ui.minipreview.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public abstract class AbstractC3057j extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f5409a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC3057j(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        ImageView imageView = new ImageView(context);
        this.f5409a = imageView;
        Lazy lazy = E.A;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(((Number) lazy.getValue()).intValue(), ((Number) lazy.getValue()).intValue());
        layoutParams.addRule(13);
        Unit unit = Unit.INSTANCE;
        addView(imageView, layoutParams);
    }

    public final void a(SparkScanMiniPreviewSize miniPreviewSize) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(miniPreviewSize, "miniPreviewSize");
        int i2 = i.f5408a[miniPreviewSize.ordinal()];
        if (i2 == 1) {
            iIntValue = ((Number) E.B.getValue()).intValue();
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            iIntValue = ((Number) E.A.getValue()).intValue();
        }
        ViewGroup.LayoutParams layoutParams = this.f5409a.getLayoutParams();
        layoutParams.width = iIntValue;
        layoutParams.height = iIntValue;
    }

    @Override // android.view.View
    public final void setEnabled(boolean z2) {
        super.setEnabled(z2);
        this.f5409a.setEnabled(z2);
    }
}
