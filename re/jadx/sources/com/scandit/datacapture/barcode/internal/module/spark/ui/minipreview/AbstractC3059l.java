package com.scandit.datacapture.barcode.internal.module.spark.ui.minipreview;

import android.R;
import android.content.Context;
import android.graphics.drawable.StateListDrawable;
import com.scandit.datacapture.barcode.R$drawable;
import com.scandit.datacapture.barcode.spark.ui.SparkScanMiniPreviewSize;
import com.scandit.datacapture.core.source.TorchState;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.scandit.datacapture.barcode.internal.module.spark.ui.minipreview.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public abstract class AbstractC3059l {
    public static StateListDrawable a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, context.getDrawable(R$drawable.sc_ic_spark_scan_close_pressed));
        stateListDrawable.addState(new int[]{R.attr.state_enabled}, context.getDrawable(R$drawable.sc_ic_spark_scan_close));
        stateListDrawable.addState(new int[0], context.getDrawable(R$drawable.sc_ic_spark_scan_close_disabled));
        return stateListDrawable;
    }

    public static StateListDrawable a(Context context, SparkScanMiniPreviewSize miniPreviewSize) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(miniPreviewSize, "miniPreviewSize");
        int i2 = AbstractC3058k.f5410a[miniPreviewSize.ordinal()];
        if (i2 == 1) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            stateListDrawable.addState(new int[]{R.attr.state_pressed}, context.getDrawable(R$drawable.sc_spark_scan_collapsed_pressed));
            stateListDrawable.addState(new int[0], context.getDrawable(R$drawable.sc_spark_scan_collapsed));
            return stateListDrawable;
        }
        if (i2 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        StateListDrawable stateListDrawable2 = new StateListDrawable();
        stateListDrawable2.addState(new int[]{R.attr.state_pressed}, context.getDrawable(R$drawable.sc_spark_scan_expanded_pressed));
        stateListDrawable2.addState(new int[0], context.getDrawable(R$drawable.sc_spark_scan_expanded));
        return stateListDrawable2;
    }

    public static StateListDrawable a(Context context, TorchState torchState) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(torchState, "torchState");
        if (AbstractC3058k.f5411b[torchState.ordinal()] == 1) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            stateListDrawable.addState(new int[]{R.attr.state_pressed}, context.getDrawable(R$drawable.sc_ic_spark_scan_torch_on_pressed));
            stateListDrawable.addState(new int[0], context.getDrawable(R$drawable.sc_ic_spark_scan_torch_on));
            return stateListDrawable;
        }
        StateListDrawable stateListDrawable2 = new StateListDrawable();
        stateListDrawable2.addState(new int[]{R.attr.state_pressed}, context.getDrawable(R$drawable.sc_ic_spark_scan_torch_off_pressed));
        stateListDrawable2.addState(new int[0], context.getDrawable(R$drawable.sc_ic_spark_scan_torch_off));
        return stateListDrawable2;
    }

    public static StateListDrawable a(Context context, boolean z2) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (z2) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            stateListDrawable.addState(new int[]{R.attr.state_pressed}, context.getDrawable(com.scandit.datacapture.core.R$drawable.sc_ic_zoomed_in_pressed));
            stateListDrawable.addState(new int[0], context.getDrawable(com.scandit.datacapture.core.R$drawable.sc_ic_zoomed_in));
            return stateListDrawable;
        }
        if (z2) {
            throw new NoWhenBranchMatchedException();
        }
        StateListDrawable stateListDrawable2 = new StateListDrawable();
        stateListDrawable2.addState(new int[]{R.attr.state_pressed}, context.getDrawable(com.scandit.datacapture.core.R$drawable.sc_ic_zoomed_out_pressed));
        stateListDrawable2.addState(new int[0], context.getDrawable(com.scandit.datacapture.core.R$drawable.sc_ic_zoomed_out));
        return stateListDrawable2;
    }
}
