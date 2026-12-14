package com.amazon.flex.scheduling.ui.viewutils;

import android.text.SpannableString;
import android.text.style.StrikethroughSpan;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextUtil.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"strikeout", "Landroid/text/SpannableString;", "", "FlexScheduling-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TextUtilKt {
    public static final SpannableString strikeout(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new StrikethroughSpan(), 0, spannableString.length(), 33);
        return spannableString;
    }
}
