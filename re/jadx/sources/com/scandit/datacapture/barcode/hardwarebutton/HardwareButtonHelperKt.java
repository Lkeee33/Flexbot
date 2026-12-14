package com.scandit.datacapture.barcode.hardwarebutton;

import android.view.View;
import androidx.annotation.ChecksSdkIntAtLeast;
import com.scandit.datacapture.barcode.internal.sdk.utils.DeviceUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class HardwareButtonHelperKt {
    @ChecksSdkIntAtLeast(api = 28)
    public static final boolean isHardwareTriggerSupported() {
        return true;
    }

    public static final void setupHardwareTrigger(View view, Integer num, Function1<? super HardwareKeyEvent, Unit> onEvent) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(onEvent, "onEvent");
        if (isHardwareTriggerSupported()) {
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                DeviceUtils.INSTANCE.getClass();
                iIntValue = DeviceUtils.isXCoverDevice$scandit_barcode_capture() ? 1015 : 25;
            }
            view.addOnUnhandledKeyEventListener(new HardwareButtonKeyListener(iIntValue, onEvent));
        }
    }
}
