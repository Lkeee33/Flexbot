package com.scandit.datacapture.barcode.internal.module.count.ui.barcodeindicator;

import android.content.Context;
import android.view.View;
import androidx.camera.video.internal.encoder.EncoderImpl$$ExternalSyntheticLambda3;
import com.scandit.datacapture.barcode.R$drawable;
import com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountBasicOverlayColorScheme;
import com.scandit.datacapture.core.internal.sdk.ui.interpolators.EaseInOutSineInterpolator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class Y extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4343a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y(Context context) {
        int i2;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        int i3 = X.f4342a[NativeBarcodeCountBasicOverlayColorScheme.DEFAULT.ordinal()];
        if (i3 == 1) {
            i2 = R$drawable.sc_ic_barcode_unscanned_background;
        } else {
            if (i3 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i2 = R$drawable.sc_ic_barcode_unscanned_background_alt;
        }
        setBackgroundResource(i2);
    }

    public static final void a(Y this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.f4343a) {
            this$0.f4343a = true;
            this$0.setScaleX(0.667f);
            this$0.setScaleY(0.667f);
            this$0.a();
        }
    }

    public final void a() {
        animate().setInterpolator(new EaseInOutSineInterpolator()).setDuration(1000L).scaleX(1.0f).scaleY(1.0f).withEndAction(new EncoderImpl$$ExternalSyntheticLambda3(this, 4)).start();
    }

    public final void b() {
        onAttachedToWindow();
        if (this.f4343a) {
            return;
        }
        this.f4343a = true;
        setScaleX(0.667f);
        setScaleY(0.667f);
        a();
    }

    public final void c() {
        onDetachedFromWindow();
        clearAnimation();
        this.f4343a = false;
    }
}
