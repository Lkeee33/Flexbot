package defpackage;

import androidx.compose.ui.graphics.Color;
import com.amazon.rabbit.platform.logging.LogExtensionsKt;
import com.amazon.rabbit.platform.logging.Logger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class MetricSchema$$ExternalSyntheticOutline2 {
    public static String m(int i2, int i3, String str) {
        return str.substring(i3, str.length() - i2);
    }

    public static StringBuilder m(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        return sb;
    }

    public static void m(long j2, String str, StringBuilder sb) {
        sb.append((Object) Color.m6612toStringimpl(j2));
        sb.append(str);
    }

    public static void m(String str, String str2, String str3, Throwable th, String str4) {
        Logger platformLogger = LogExtensionsKt.getPlatformLogger();
        Intrinsics.checkNotNullExpressionValue(str, str2);
        platformLogger.i(str3, str4, th);
    }
}
