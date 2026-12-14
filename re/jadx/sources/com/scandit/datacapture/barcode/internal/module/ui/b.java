package com.scandit.datacapture.barcode.internal.module.ui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.scandit.datacapture.barcode.R$color;
import com.scandit.datacapture.barcode.R$drawable;
import com.scandit.datacapture.core.internal.sdk.utils.PixelExtensionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes19.dex */
public final class b extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f5498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f5499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f5500d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ImageView imageView = new ImageView(context, null, 0);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(PixelExtensionsKt.pxFromDp(40, context), PixelExtensionsKt.pxFromDp(40, context));
        layoutParams.addRule(10);
        layoutParams.addRule(14);
        imageView.setLayoutParams(layoutParams);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setId(View.generateViewId());
        this.f5498b = imageView;
        TextView textView = new TextView(context);
        textView.setTextSize(2, 12.0f);
        textView.setTextColor(textView.getResources().getColorStateList(R$color.sc_icon_button_text, context.getTheme()));
        textView.setGravity(17);
        textView.setMaxWidth(PixelExtensionsKt.pxFromDp(40, context));
        textView.setMaxLines(2);
        textView.setHyphenationFrequency(0);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(12);
        layoutParams2.addRule(14);
        textView.setLayoutParams(layoutParams2);
        this.f5499c = textView;
        TextView textView2 = new TextView(context);
        textView2.setBackground(textView2.getResources().getDrawable(R$drawable.sc_icon_button_badge, context.getTheme()));
        textView2.setTextSize(2, 12.0f);
        textView2.setTextColor(-1);
        textView2.setGravity(17);
        int iPxFromDp = PixelExtensionsKt.pxFromDp(1, context);
        textView2.setPadding(iPxFromDp, iPxFromDp, iPxFromDp, iPxFromDp);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(17, imageView.getId());
        layoutParams3.addRule(6, imageView.getId());
        textView2.setLayoutParams(layoutParams3);
        textView2.setVisibility(8);
        this.f5500d = textView2;
        setClickable(true);
        setFocusable(true);
        addView(imageView);
        addView(textView);
        addView(textView2);
        a(true);
    }

    public final void a(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        TextView textView = this.f5499c;
        textView.setText(value);
        textView.setVisibility((value == null || StringsKt__StringsKt.isBlank(value)) ? 8 : 0);
    }

    public final void a(boolean z2) {
        ImageView imageView = this.f5498b;
        if (z2) {
            imageView.setBackgroundResource(R$drawable.sc_icon_button_background_light);
        } else {
            imageView.setBackgroundResource(R$drawable.sc_icon_button_background_dark);
        }
        imageView.setImageTintList(new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{-2130706433, z2 ? -15591911 : -1}));
    }

    @Override // android.view.View
    public final void setEnabled(boolean z2) {
        super.setEnabled(z2);
        this.f5498b.setEnabled(z2);
        this.f5499c.setEnabled(z2);
    }
}
