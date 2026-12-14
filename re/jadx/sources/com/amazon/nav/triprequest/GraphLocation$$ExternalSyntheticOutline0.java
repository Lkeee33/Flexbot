package com.amazon.nav.triprequest;

import android.os.Parcel;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class GraphLocation$$ExternalSyntheticOutline0 {
    public static int m(int i2, int i3, long j2) {
        return (Long.valueOf(j2).hashCode() + i2) * i3;
    }

    public static String m(String str, Exception exc) {
        return str + exc;
    }

    public static String m(StringBuilder sb, float f2, char c2) {
        sb.append(f2);
        sb.append(c2);
        return sb.toString();
    }

    public static StringBuilder m(String str, String str2, String str3, String str4, boolean z2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(z2);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb;
    }

    public static void m(Parcel parcel, int i2, Boolean bool) {
        parcel.writeInt(i2);
        parcel.writeInt(bool.booleanValue() ? 1 : 0);
    }

    public static void m(StringBuilder sb, float f2, String str, float f3, String str2) {
        sb.append(f2);
        sb.append(str);
        sb.append(f3);
        sb.append(str2);
    }
}
