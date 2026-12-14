package com.scandit.datacapture.barcode.internal.module.count.ui;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.scandit.datacapture.barcode.R$drawable;
import com.scandit.datacapture.barcode.internal.module.ui.animation.PulsingView;
import com.scandit.datacapture.core.internal.sdk.utils.PixelExtensionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class n extends FrameLayout {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f4638e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f4639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f4640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f4641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PulsingView f4642d;

    public n(Context context, int i2, int i3, l lVar) {
        super(context);
        this.f4639a = lVar;
        this.f4640b = new i();
        int iPxFromDp$default = PixelExtensionsKt.pxFromDp$default(i3, (Context) null, 1, (Object) null);
        int iPxFromDp$default2 = PixelExtensionsKt.pxFromDp$default(i2, (Context) null, 1, (Object) null);
        setClickable(true);
        setFocusable(true);
        Intrinsics.checkNotNullParameter(this, "container");
        int[] gradientColors = {com.scandit.datacapture.barcode.internal.module.extensions.a.a(-1, 0), com.scandit.datacapture.barcode.internal.module.extensions.a.a(-1, 0), -1};
        Intrinsics.checkNotNullParameter(this, "container");
        Intrinsics.checkNotNullParameter(gradientColors, "gradientColors");
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        PulsingView pulsingView = new PulsingView(context2, iPxFromDp$default, iPxFromDp$default2, gradientColors);
        addView(pulsingView, 0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iPxFromDp$default, iPxFromDp$default);
        layoutParams.gravity = 17;
        pulsingView.setLayoutParams(layoutParams);
        this.f4642d = pulsingView;
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R$drawable.sc_button_shutter);
        imageView.setAdjustViewBounds(true);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iPxFromDp$default2, iPxFromDp$default2);
        layoutParams2.gravity = 17;
        addView(imageView, layoutParams2);
        this.f4641c = imageView;
        addOnAttachStateChangeListener(new m(this));
    }

    @Override // android.view.View
    public final void setEnabled(boolean z2) {
        super.setEnabled(z2);
        setClickable(z2);
        setFocusable(z2);
        this.f4641c.setAlpha(z2 ? 1.0f : 0.5f);
    }
}
