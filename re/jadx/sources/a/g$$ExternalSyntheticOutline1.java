package a;

import com.amazonaws.DefaultRequest;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g$$ExternalSyntheticOutline1 {
    public static void m(int i2, String str, String str2, String str3, StringBuilder sb) {
        sb.append(i2);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    public static boolean m(String str, String str2, String str3, DefaultRequest defaultRequest, String str4) {
        defaultRequest.setResourcePath(str.replace(str2, str3));
        return defaultRequest.getHeaders().containsKey(str4);
    }
}
