package com.withpersona.sdk2.markwon.utils;

import android.text.Spanned;

/* JADX INFO: loaded from: classes19.dex */
public abstract class LeadingMarginUtils {
    private LeadingMarginUtils() {
    }

    public static boolean selfEnd(int i2, CharSequence charSequence, Object obj) {
        return (charSequence instanceof Spanned) && ((Spanned) charSequence).getSpanEnd(obj) == i2;
    }

    public static boolean selfStart(int i2, CharSequence charSequence, Object obj) {
        return (charSequence instanceof Spanned) && ((Spanned) charSequence).getSpanStart(obj) == i2;
    }
}
