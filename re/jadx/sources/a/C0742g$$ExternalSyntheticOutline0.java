package a;

import com.amazonaws.DefaultRequest;

/* JADX INFO: renamed from: a.g$$ExternalSyntheticOutline0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0742g$$ExternalSyntheticOutline0 {
    public static String m(String str, String str2, Object obj, String str3, String str4) {
        return str + str2 + obj + str3 + str4;
    }

    public static String m(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb.toString();
    }

    public static StringBuilder m(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        return sb;
    }

    public static boolean m(DefaultRequest defaultRequest, String str, String str2) {
        defaultRequest.setResourcePath(str);
        return defaultRequest.getHeaders().containsKey(str2);
    }
}
