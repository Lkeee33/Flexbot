package defpackage;

import com.amazon.rabbit.android.log.RLog;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class MetricSchema$$ExternalSyntheticOutline1 {
    public static char m(int i2, String str) {
        return str.charAt(str.length() - i2);
    }

    public static int m(float f2, int i2, int i3) {
        return (Float.hashCode(f2) + i2) * i3;
    }

    public static String m(StringBuilder sb, String str, String str2, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        return sb.toString();
    }

    public static List m(String str, String str2, String str3, String str4) {
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(str);
        Intrinsics.checkNotNullParameter(str2, str3);
        Intrinsics.checkNotNullParameter(listListOf, str4);
        return listListOf;
    }

    public static void m(int i2, int i3, String str, String str2, StringBuilder sb) {
        sb.append(i2);
        sb.append(str);
        sb.append(i3);
        sb.append(str2);
    }

    public static void m(StringBuilder sb, boolean z2, String str, Throwable th) {
        sb.append(z2);
        RLog.i(str, sb.toString(), th);
    }
}
