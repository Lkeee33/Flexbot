package org.maplibre.android.utils;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import java.text.Normalizer;

/* JADX INFO: loaded from: classes21.dex */
@Keep
class StringUtils {
    @NonNull
    @Keep
    public static String unaccent(@NonNull String str) {
        return Normalizer.normalize(str, Normalizer.Form.NFD).replaceAll("(\\p{InCombiningDiacriticalMarks}|\\p{InCombiningDiacriticalMarksForSymbols}|\\p{InCombiningDiacriticalMarksSupplement})+", "");
    }
}
