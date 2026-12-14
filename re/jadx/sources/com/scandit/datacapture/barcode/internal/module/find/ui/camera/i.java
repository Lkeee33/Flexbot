package com.scandit.datacapture.barcode.internal.module.find.ui.camera;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroup;
import android.widget.Button;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class i extends Button {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f4999c = Color.parseColor("#40000000");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f5000d = Color.parseColor("#FFFBC02C");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f5001e = Color.parseColor("#FFFFFFFF");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Lazy f5002f = LazyKt.lazy(f.f4997a);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Lazy f5003g = LazyKt.lazy(g.f4998a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DecimalFormat f5004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f5005b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        DecimalFormat decimalFormat = new DecimalFormat("0.#", new DecimalFormatSymbols(Locale.ENGLISH));
        decimalFormat.setRoundingMode(RoundingMode.HALF_EVEN);
        this.f5004a = decimalFormat;
        setPadding(0, 0, 0, 0);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(f4999c);
        gradientDrawable.setCornerRadius(90.0f);
        setBackground(gradientDrawable);
        setAllCaps(false);
        this.f5005b = 1.0f;
    }

    public final void a(float f2) {
        String str = this.f5004a.format(Float.valueOf(f2));
        if (!isSelected()) {
            setText(str);
            return;
        }
        setText(str + 'x');
    }

    @Override // android.widget.TextView, android.view.View
    public final void setSelected(boolean z2) {
        int i2;
        Typeface typefaceCreate;
        ViewGroup.LayoutParams layoutParams;
        float f2;
        super.setSelected(z2);
        if (z2) {
            i2 = f5000d;
            typefaceCreate = Typeface.create(getTypeface(), 1);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
            layoutParams = getLayoutParams();
            Lazy lazy = f5002f;
            layoutParams.width = ((Number) lazy.getValue()).intValue();
            layoutParams.height = ((Number) lazy.getValue()).intValue();
            Intrinsics.checkNotNullExpressionValue(layoutParams, "also(...)");
            f2 = 13.0f;
        } else {
            i2 = f5001e;
            typefaceCreate = Typeface.create(getTypeface(), 500, false);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
            layoutParams = getLayoutParams();
            Lazy lazy2 = f5003g;
            layoutParams.width = ((Number) lazy2.getValue()).intValue();
            layoutParams.height = ((Number) lazy2.getValue()).intValue();
            Intrinsics.checkNotNullExpressionValue(layoutParams, "also(...)");
            f2 = 12.0f;
        }
        setTextColor(i2);
        setTextSize(2, f2);
        setTypeface(typefaceCreate);
        setLayoutParams(layoutParams);
        a(this.f5005b);
    }
}
