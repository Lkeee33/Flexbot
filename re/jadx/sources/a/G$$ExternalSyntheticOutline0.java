package a;

import com.amazon.rabbit.android.log.RLog;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class G$$ExternalSyntheticOutline0 {
    public static String m(String str, char c2, String str2) {
        return str + c2 + str2;
    }

    public static String m(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static void m(String str, String str2, String str3, Throwable th, String str4) {
        RLog.i(str4, str + str2 + str3, th);
    }
}
