package com.scandit.datacapture.barcode.internal.sdk.utils;

import android.os.Build;
import androidx.annotation.VisibleForTesting;
import androidx.room.AmbiguousColumnResolver$$ExternalSyntheticOutline0;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\bÀ\u0002\u0018\u00002\u00020\u0001R0\u0010\f\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u0004\u0010\u0005\u0012\u0004\b\n\u0010\u000b\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lcom/scandit/datacapture/barcode/internal/sdk/utils/DeviceUtils;", "", "", "kotlin.jvm.PlatformType", "a", "Ljava/lang/String;", "getModelName$scandit_barcode_capture", "()Ljava/lang/String;", "setModelName$scandit_barcode_capture", "(Ljava/lang/String;)V", "getModelName$scandit_barcode_capture$annotations", "()V", "modelName", "scandit-barcode-capture"}, k = 1, mv = {1, 9, 0})
public final class DeviceUtils {
    public static final DeviceUtils INSTANCE = new DeviceUtils();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private static String modelName = Build.MODEL;

    private DeviceUtils() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getModelName$scandit_barcode_capture$annotations() {
    }

    public static boolean isXCoverDevice$scandit_barcode_capture() {
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"(sm-g388|sm-g389).*", "(sm-g390|sm-g398).*", "(sm-g525).*", "(sm-g715).*", "(sm-g736).*", "(sm-g556).*", "(sm-g766).*"});
        if ((listListOf instanceof Collection) && listListOf.isEmpty()) {
            return false;
        }
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            Regex regex = new Regex((String) it.next(), RegexOption.IGNORE_CASE);
            INSTANCE.getClass();
            String str = modelName;
            Intrinsics.checkNotNull(str);
            Locale locale = Locale.ENGLISH;
            if (regex.matches(StringsKt__StringsKt.trim((CharSequence) StringsKt__StringsJVMKt.replace$default(AmbiguousColumnResolver$$ExternalSyntheticOutline0.m(locale, "ENGLISH", str, locale, "toLowerCase(...)"), "samsung-", "", false, 4, (Object) null)).toString())) {
                return true;
            }
        }
        return false;
    }
}
