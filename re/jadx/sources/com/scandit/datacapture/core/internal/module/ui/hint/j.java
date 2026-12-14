package com.scandit.datacapture.core.internal.module.ui.hint;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.material.navigation.NavigationBarView;
import com.scandit.datacapture.core.R$drawable;
import com.scandit.datacapture.core.common.geometry.Anchor;
import com.scandit.datacapture.core.internal.module.ui.NativeHintAlignment;
import com.scandit.datacapture.core.internal.module.ui.NativeHintCornerStyle;
import com.scandit.datacapture.core.internal.module.ui.NativeHintFont;
import com.scandit.datacapture.core.internal.module.ui.NativeHintHeight;
import com.scandit.datacapture.core.internal.module.ui.NativeHintIcon;
import com.scandit.datacapture.core.internal.module.ui.NativeHintStyle;
import com.scandit.datacapture.core.internal.module.ui.NativeHintWidth;
import com.scandit.datacapture.core.internal.sdk.common.graphics.NativeColor;
import com.scandit.datacapture.core.internal.sdk.utils.PixelExtensionsKt;
import com.scandit.datacapture.core.ui.DataCaptureView;
import com.scandit.datacapture.core.ui.animation.SpringAnimation;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* JADX INFO: loaded from: classes19.dex */
public final class j implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f6878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lazy f6879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f6880c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f6881d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f6882e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f6883f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f6884g;

    public j(DataCaptureView container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.f6878a = LazyKt.lazy(new com.scandit.datacapture.barcode.ar.ui.annotations.l(container, 1));
        this.f6879b = LazyKt.lazy(new com.scandit.datacapture.barcode.data.a(this, 2));
        this.f6880c = LazyKt.lazy(new C3160c(this));
        this.f6881d = true;
        this.f6882e = LazyKt.lazy(new C3159b(this));
        this.f6883f = LazyKt.lazy(new i(this));
        this.f6884g = LazyKt.lazy(C3161d.f6873a);
    }

    public static final void a(j this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ((SpringAnimation) this$0.f6882e.getValue()).animateToFinalPosition(1.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(NativeHintStyle style) {
        int i2;
        int i3;
        Pair pair;
        int i4;
        float f2;
        Float fValueOf = Float.valueOf(17.0f);
        Intrinsics.checkNotNullParameter(style, "style");
        Anchor anchor = style.getAnchor();
        Intrinsics.checkNotNullExpressionValue(anchor, "getAnchor(...)");
        float verticalOffsetRatio = style.getVerticalOffsetRatio();
        NativeHintWidth hintWidth = style.getHintWidth();
        Intrinsics.checkNotNullExpressionValue(hintWidth, "getHintWidth(...)");
        NativeHintHeight hintHeight = style.getHintHeight();
        Intrinsics.checkNotNullExpressionValue(hintHeight, "getHintHeight(...)");
        Lazy lazy = this.f6878a;
        TextView textView = (TextView) lazy.getValue();
        int i5 = AbstractC3158a.f6866b[hintWidth.ordinal()];
        int iPxFromDp$default = -2;
        if (i5 == 1) {
            i2 = -2;
        } else if (i5 != 2) {
            if (i5 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i2 = -2;
        } else {
            i2 = -1;
        }
        int i6 = AbstractC3158a.f6867c[hintHeight.ordinal()];
        if (i6 != 1) {
            if (i6 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            iPxFromDp$default = PixelExtensionsKt.pxFromDp$default(48, (Context) null, 1, (Object) null);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i2, iPxFromDp$default);
        layoutParams.leftMargin = PixelExtensionsKt.pxFromDp$default(4, (Context) null, 1, (Object) null);
        layoutParams.rightMargin = PixelExtensionsKt.pxFromDp$default(4, (Context) null, 1, (Object) null);
        int iPxFromDp$default2 = PixelExtensionsKt.pxFromDp$default(16, (Context) null, 1, (Object) null);
        Lazy lazy2 = this.f6880c;
        layoutParams.topMargin = MathKt__MathJVMKt.roundToInt(((Number) lazy2.getValue()).intValue() * verticalOffsetRatio) + iPxFromDp$default2;
        switch (AbstractC3158a.f6865a[anchor.ordinal()]) {
            case 1:
                layoutParams.addRule(9);
                break;
            case 2:
                layoutParams.addRule(14);
                break;
            case 3:
                layoutParams.addRule(11);
                break;
            case 4:
                layoutParams.topMargin = ((((Number) lazy2.getValue()).intValue() - ((TextView) lazy.getValue()).getHeight()) / 2) + layoutParams.topMargin;
                layoutParams.addRule(9);
                break;
            case 5:
                layoutParams.topMargin = ((((Number) lazy2.getValue()).intValue() - ((TextView) lazy.getValue()).getHeight()) / 2) + layoutParams.topMargin;
                layoutParams.addRule(14);
                break;
            case 6:
                layoutParams.topMargin = (((Number) lazy2.getValue()).intValue() - ((TextView) lazy.getValue()).getHeight()) + layoutParams.topMargin;
                layoutParams.addRule(11);
                break;
            case 7:
                layoutParams.topMargin = ((Number) lazy2.getValue()).intValue() - ((TextView) lazy.getValue()).getHeight();
                layoutParams.addRule(9);
                break;
            case 8:
                layoutParams.topMargin = ((Number) lazy2.getValue()).intValue() - ((TextView) lazy.getValue()).getHeight();
                layoutParams.addRule(14);
                break;
            case 9:
                layoutParams.topMargin = ((Number) lazy2.getValue()).intValue() - ((TextView) lazy.getValue()).getHeight();
                layoutParams.addRule(11);
                break;
        }
        textView.setLayoutParams(layoutParams);
        NativeHintIcon hintIcon = style.getHintIcon();
        Intrinsics.checkNotNullExpressionValue(hintIcon, "getHintIcon(...)");
        int i7 = r.f6892a[hintIcon.ordinal()];
        if (i7 == 1) {
            i3 = 0;
        } else if (i7 == 2) {
            i3 = R$drawable.sc_ic_hint_check;
        } else if (i7 != 3) {
            if (i7 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            i3 = 0;
        } else {
            i3 = R$drawable.sc_ic_hint_exclamation_mark;
        }
        ((TextView) lazy.getValue()).setCompoundDrawablesWithIntrinsicBounds(i3, 0, 0, 0);
        ((TextView) lazy.getValue()).setCompoundDrawablePadding(PixelExtensionsKt.pxFromDp$default(8, (Context) null, 1, (Object) null));
        NativeHintFont font = style.getFont();
        int i8 = font == null ? -1 : AbstractC3158a.f6868d[font.ordinal()];
        if (i8 == -1 || i8 == 1) {
            Pair pair2 = new Pair(fValueOf, Typeface.DEFAULT_BOLD);
            pair = pair2;
        } else {
            if (i8 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            pair = new Pair(Float.valueOf(14.0f), Typeface.DEFAULT);
        }
        float fFloatValue = ((Number) pair.first).floatValue();
        Typeface typeface = (Typeface) pair.second;
        ((TextView) lazy.getValue()).setTextSize(1, fFloatValue);
        ((TextView) lazy.getValue()).setTypeface(typeface);
        NativeColor textColor = style.getTextColor();
        Intrinsics.checkNotNullExpressionValue(textColor, "getTextColor(...)");
        float f3 = 255;
        ((TextView) lazy.getValue()).setTextColor(Color.argb((int) (textColor.getA() * f3), (int) (textColor.getR() * f3), (int) (textColor.getG() * f3), (int) (textColor.getB() * f3)));
        NativeHintAlignment textAlignment = style.getTextAlignment();
        Intrinsics.checkNotNullExpressionValue(textAlignment, "getTextAlignment(...)");
        int i9 = AbstractC3158a.f6869e[textAlignment.ordinal()];
        if (i9 == 1) {
            i4 = NavigationBarView.ITEM_GRAVITY_START_CENTER;
        } else if (i9 == 2) {
            i4 = 17;
        } else {
            if (i9 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i4 = 8388629;
        }
        ((TextView) lazy.getValue()).setGravity(i4);
        NativeColor backgroundColor = style.getBackgroundColor();
        Intrinsics.checkNotNullExpressionValue(backgroundColor, "getBackgroundColor(...)");
        ((TextView) lazy.getValue()).getBackground().setTint(Color.argb((int) (backgroundColor.getA() * f3), (int) (backgroundColor.getR() * f3), (int) (backgroundColor.getG() * f3), (int) (backgroundColor.getB() * f3)));
        this.f6881d = style.isAnimatedIntoView();
        NativeHintCornerStyle hintCornerStyle = style.getHintCornerStyle();
        Intrinsics.checkNotNullExpressionValue(hintCornerStyle, "getHintCornerStyle(...)");
        Drawable background = ((TextView) lazy.getValue()).getBackground();
        Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        GradientDrawable gradientDrawable = (GradientDrawable) background;
        int i10 = AbstractC3158a.f6870f[hintCornerStyle.ordinal()];
        if (i10 == 1) {
            f2 = 10.0f;
        } else {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            f2 = 0.0f;
        }
        gradientDrawable.setCornerRadius(f2);
        ((TextView) lazy.getValue()).setMaxLines(style.getMaxLines());
        ((TextView) lazy.getValue()).setEllipsize(TextUtils.TruncateAt.END);
    }
}
