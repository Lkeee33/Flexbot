package com.withpersona.sdk2.inquiry.shared;

import android.content.res.Resources;
import android.util.DisplayMetrics;
import androidx.compose.material3.DatePickerDefaults$$ExternalSyntheticOutline0;
import androidx.room.AmbiguousColumnResolver$$ExternalSyntheticOutline0;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt__StringsJVMKt;
import org.bouncycastle.asn1.bc.ExternalValue$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: Extensions.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class ExtensionsKt {
    private static final DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();

    public static final double getDpToPx(double d2) {
        return d2 * ((double) displayMetrics.density);
    }

    public static final String getFormattedResourceName(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Locale locale = Locale.US;
        return ExternalValue$$ExternalSyntheticOutline0.m("[- ]", AmbiguousColumnResolver$$ExternalSyntheticOutline0.m(locale, "US", str, locale, "toLowerCase(...)"), "_");
    }

    public static final double getPxToDp(double d2) {
        return d2 / ((double) displayMetrics.density);
    }

    public static final double getPxToSp(double d2) {
        return d2 / ((double) displayMetrics.scaledDensity);
    }

    public static final double getSpToPx(double d2) {
        return d2 * ((double) displayMetrics.scaledDensity);
    }

    public static final boolean isFallbackInquiryId(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return StringsKt__StringsJVMKt.startsWith(str, "iqfs", true);
    }

    public static final boolean isRegularInquiryId(String str) {
        if (str != null) {
            return StringsKt__StringsJVMKt.startsWith(str, "inq_", true);
        }
        return false;
    }

    public static final String toHexColorString(int i2) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        return DatePickerDefaults$$ExternalSyntheticOutline0.m("#%06X", "format(...)", 1, new Object[]{Integer.valueOf(i2 & 16777215)});
    }
}
