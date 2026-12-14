package com.amazon.rabbit.android.keyforbusiness.common.ui;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.style.DrawableMarginSpan;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.core.content.res.ResourcesCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DrawableSpannedStringBuilder.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a&\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020\b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"DRAWABLE_MARGIN_IN_DP", "", "toLeadingDrawableSpannedString", "Landroid/text/SpannedString;", "", "resources", "Landroid/content/res/Resources;", "drawableResId", "", "drawableTintColor", "RabbitKeyForBusinessCommon-Android_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class DrawableSpannedStringBuilderKt {
    private static final float DRAWABLE_MARGIN_IN_DP = 8.0f;

    public static final SpannedString toLeadingDrawableSpannedString(CharSequence charSequence, Resources resources, @DrawableRes int i2, @ColorInt int i3) {
        Drawable drawableMutate;
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(resources, "resources");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int pixels = ToPixelConverterKt.toPixels(8.0f, resources);
        Drawable drawable = ResourcesCompat.getDrawable(resources, i2, null);
        if (drawable == null || (drawableMutate = drawable.mutate()) == null) {
            spannableStringBuilder.append(charSequence);
        } else {
            drawableMutate.setTint(i3);
            DrawableMarginSpan drawableMarginSpan = new DrawableMarginSpan(drawableMutate, pixels);
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.setSpan(drawableMarginSpan, length, spannableStringBuilder.length(), 17);
        }
        return new SpannedString(spannableStringBuilder);
    }
}
