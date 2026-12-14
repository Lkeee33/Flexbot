package com.facebook.react.views.view;

import com.amazon.rabbit.android.amxl.onroad.util.weight.WeightUnit;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.math.MathKt__MathJVMKt;

/* JADX INFO: compiled from: ColorUtil.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0007J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0007H\u0002¨\u0006\r"}, d2 = {"Lcom/facebook/react/views/view/ColorUtil;", "", "<init>", "()V", "normalize", "", "r", "", WeightUnit.GRAMS, "b", "a", "clamp255", "value", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ColorUtil {
    public static final ColorUtil INSTANCE = new ColorUtil();

    private ColorUtil() {
    }

    private final int clamp255(double value) {
        return Math.max(0, Math.min(255, MathKt__MathJVMKt.roundToInt(value)));
    }

    @JvmStatic
    public static final int normalize(double r2, double g2, double b2, double a2) {
        ColorUtil colorUtil = INSTANCE;
        return (colorUtil.clamp255(r2) << 16) | (colorUtil.clamp255(a2 * ((double) 255)) << 24) | (colorUtil.clamp255(g2) << 8) | colorUtil.clamp255(b2);
    }
}
