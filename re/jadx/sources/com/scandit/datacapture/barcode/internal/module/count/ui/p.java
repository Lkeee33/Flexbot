package com.scandit.datacapture.barcode.internal.module.count.ui;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.scandit.datacapture.barcode.R$drawable;
import com.scandit.datacapture.barcode.internal.sdk.count.ui.BarcodeCountViewDefaults;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class p extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.scandit.datacapture.barcode.count.ui.view.o f4643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4645c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f4646d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageView f4647e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Context context, com.scandit.datacapture.barcode.count.ui.view.o onStatusButtonTapped) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onStatusButtonTapped, "onStatusButtonTapped");
        this.f4643a = onStatusButtonTapped;
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R$drawable.sc_button_status_enabled);
        imageView.setAdjustViewBounds(true);
        addView(imageView, new FrameLayout.LayoutParams(-1, -1));
        this.f4646d = imageView;
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R$drawable.sc_button_status_active);
        imageView2.setAdjustViewBounds(true);
        imageView2.setAlpha(0.0f);
        addView(imageView2, new FrameLayout.LayoutParams(-1, -1));
        this.f4647e = imageView2;
        BarcodeCountViewDefaults.INSTANCE.getClass();
        CharSequence charSequenceStatusModeButtonContentDescription = NativeBarcodeCountViewDefaults.statusModeButtonContentDescription();
        Intrinsics.checkNotNullExpressionValue(charSequenceStatusModeButtonContentDescription, "statusModeButtonContentDescription(...)");
        setContentDescription(charSequenceStatusModeButtonContentDescription);
        setOnClickListener(new p$$ExternalSyntheticLambda0(this, 0));
    }

    public static final void a(p this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f4645c = false;
    }

    public static final void a(p this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f4643a.invoke();
    }

    @Override // android.view.View
    public final void setEnabled(boolean z2) {
        super.setEnabled(z2);
        if (this.f4644b) {
            setAlpha(z2 ? 1.0f : 0.5f);
        } else {
            this.f4646d.setImageResource(z2 ? R$drawable.sc_button_status_enabled : R$drawable.sc_button_status_disabled);
        }
    }
}
