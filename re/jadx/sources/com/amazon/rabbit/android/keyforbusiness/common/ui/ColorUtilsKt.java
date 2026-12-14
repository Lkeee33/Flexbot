package com.amazon.rabbit.android.keyforbusiness.common.ui;

import android.content.Context;
import androidx.annotation.ColorInt;
import com.amazon.rabbit.android.keyforbusiness.common.R;
import com.amazon.rabbit.android.shared.util.ResourceUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ColorUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¨\u0006\u0004"}, d2 = {"getAccentColor", "", "context", "Landroid/content/Context;", "RabbitKeyForBusinessCommon-Android_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ColorUtilsKt {
    @ColorInt
    public static final int getAccentColor(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ResourceUtils.getColorFromAttr$default(ResourceUtils.INSTANCE, context, R.attr.meridianThemeForegroundAccentDefault, null, false, 12, null);
    }
}
