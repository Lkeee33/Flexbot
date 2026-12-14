package com.amazon.rabbit.android.shared.util;

import android.content.Context;
import android.graphics.Typeface;
import androidx.annotation.FontRes;
import androidx.core.content.res.ResourcesCompat;
import com.amazon.rabbit.android.shared.R;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
public final class TypefaceUtils {

    public enum TypefaceType {
        REGULAR(R.font.opensans_regular),
        MEDIUM(R.font.opensans_semibold),
        BOLD(R.font.opensans_bold);


        @FontRes
        private final int fontRes;

        TypefaceType(int i2) {
            this.fontRes = i2;
        }
    }

    private TypefaceUtils() {
    }

    public static Typeface getDefaultTypeface(Context context) {
        return getTypeface(context, TypefaceType.REGULAR);
    }

    public static Typeface getTypeface(Context context, TypefaceType typefaceType) {
        return ResourcesCompat.getFont(context, typefaceType.fontRes);
    }
}
