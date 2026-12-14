package a;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class F$$ExternalSyntheticOutline3 {
    public static String m(int i2, StringBuilder sb) {
        sb.append(Integer.toHexString(i2));
        return sb.toString();
    }

    public static String m(String str, int i2, int i3, int i4, String str2) {
        String strSubstring = str.substring(i4, i2 + i3);
        Intrinsics.checkNotNullExpressionValue(strSubstring, str2);
        return strSubstring;
    }

    public static void m(int i2, String str, String str2, String str3, StringBuilder sb) {
        sb.append(str);
        sb.append(str2);
        sb.append(i2);
        sb.append(str3);
    }

    public static void m(StringBuilder sb, List list, String str, boolean z2, String str2) {
        sb.append(list);
        sb.append(str);
        sb.append(z2);
        sb.append(str2);
    }
}
