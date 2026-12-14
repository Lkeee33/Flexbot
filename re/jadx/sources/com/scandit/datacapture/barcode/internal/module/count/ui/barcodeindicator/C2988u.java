package com.scandit.datacapture.barcode.internal.module.count.ui.barcodeindicator;

import android.content.Context;
import android.graphics.LightingColorFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.scandit.datacapture.barcode.R$drawable;
import com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountBasicOverlayColorScheme;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.scandit.datacapture.barcode.internal.module.count.ui.barcodeindicator.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C2988u extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f4393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Y f4394b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2988u(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setClickable(true);
        setFocusable(true);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        Y y2 = new Y(context2);
        this.f4394b = y2;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        addView(y2, layoutParams);
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R$drawable.sc_ic_barcode_scanned);
        imageView.setAdjustViewBounds(true);
        this.f4393a = imageView;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 17;
        addView(imageView, layoutParams2);
    }

    public final void a(Integer num, NativeBarcodeCountBasicOverlayColorScheme colorScheme) {
        ImageView imageView;
        ImageView imageView2;
        Intrinsics.checkNotNullParameter(colorScheme, "colorScheme");
        ImageView imageView3 = this.f4393a;
        Y y2 = null;
        if (num == null) {
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(ExtendedNewsfeedRow.ICON);
                imageView2 = null;
            } else {
                imageView2 = imageView3;
            }
            imageView2.setImageBitmap(null);
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(ExtendedNewsfeedRow.ICON);
                imageView3 = null;
            }
            imageView3.clearColorFilter();
            return;
        }
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ExtendedNewsfeedRow.ICON);
            imageView = null;
        } else {
            imageView = imageView3;
        }
        imageView.setImageResource(num.intValue());
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ExtendedNewsfeedRow.ICON);
            imageView3 = null;
        }
        imageView3.clearColorFilter();
        Y y3 = this.f4394b;
        if (y3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("warningBackground");
        } else {
            y2 = y3;
        }
        y2.getClass();
        Intrinsics.checkNotNullParameter(colorScheme, "<set-?>");
    }

    public final void a(Integer num, Integer num2, NativeBarcodeCountBasicOverlayColorScheme colorScheme) {
        ImageView imageView;
        ImageView imageView2;
        Intrinsics.checkNotNullParameter(colorScheme, "colorScheme");
        ImageView imageView3 = this.f4393a;
        Y y2 = null;
        if (num == null || num2 == null) {
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(ExtendedNewsfeedRow.ICON);
                imageView = null;
            } else {
                imageView = imageView3;
            }
            imageView.setImageBitmap(null);
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(ExtendedNewsfeedRow.ICON);
                imageView3 = null;
            }
            imageView3.clearColorFilter();
        } else {
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(ExtendedNewsfeedRow.ICON);
                imageView2 = null;
            } else {
                imageView2 = imageView3;
            }
            imageView2.setImageResource(num.intValue());
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(ExtendedNewsfeedRow.ICON);
                imageView3 = null;
            }
            imageView3.setColorFilter(new LightingColorFilter(-1, num2.intValue()));
        }
        Y y3 = this.f4394b;
        if (y3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("warningBackground");
        } else {
            y2 = y3;
        }
        y2.getClass();
        Intrinsics.checkNotNullParameter(colorScheme, "<set-?>");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Y y2 = this.f4394b;
        if (y2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("warningBackground");
            y2 = null;
        }
        y2.b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Y y2 = this.f4394b;
        if (y2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("warningBackground");
            y2 = null;
        }
        y2.c();
    }
}
