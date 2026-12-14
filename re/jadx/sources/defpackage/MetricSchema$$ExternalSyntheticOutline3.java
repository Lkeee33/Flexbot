package defpackage;

import androidx.compose.ui.graphics.Color;
import java.io.File;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class MetricSchema$$ExternalSyntheticOutline3 {
    public static int m(int i2, int i3, long j2) {
        return (Color.m6611hashCodeimpl(j2) + i2) * i3;
    }

    public static String m(File file, String str) {
        return str + file;
    }

    public static String m(Class cls, String str, String str2) {
        return str + cls + str2;
    }

    public static StringBuilder m(String str, KClass kClass, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(kClass);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb;
    }

    public static void m(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
    }
}
