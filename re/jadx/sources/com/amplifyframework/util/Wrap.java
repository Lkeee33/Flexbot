package com.amplifyframework.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amplifyframework.core.model.ModelIdentifier;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes26.dex */
public final class Wrap {
    private Wrap() {
    }

    @Nullable
    public static String inBackticks(@Nullable String str) {
        return Empty.check(str) ? str : GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("`", str, "`");
    }

    @Nullable
    public static String inBraces(@Nullable String str) {
        if (str == null) {
            return null;
        }
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m(VectorFormat.DEFAULT_PREFIX, str, VectorFormat.DEFAULT_SUFFIX);
    }

    @Nullable
    public static String inDoubleQuotes(@Nullable String str) {
        if (str == null) {
            return null;
        }
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m(ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR, str, ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR);
    }

    @Nullable
    public static String inParentheses(@Nullable String str) {
        if (str == null) {
            return null;
        }
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("(", str, CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    public static String inPrettyBraces(@Nullable String str, @NonNull String str2, @NonNull String str3) {
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(" ");
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("\n", str2, str3, str, "\n");
        sbM.append(str2);
        sb.append(inBraces(sbM.toString()));
        return sb.toString();
    }

    @Nullable
    public static String inSingleQuotes(@Nullable String str) {
        if (str == null) {
            return null;
        }
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("'", str, "'");
    }
}
