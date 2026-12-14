package com.google.android.gms.internal.clearcut;

import androidx.compose.ui.graphics.vector.PathBuilder;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class zzbe$$ExternalSyntheticOutline0 {
    public static PathBuilder m(float f2, float f3, float f4, float f5) {
        PathBuilder pathBuilder = new PathBuilder();
        pathBuilder.moveTo(f2, f3);
        pathBuilder.lineToRelative(f4, f5);
        return pathBuilder;
    }

    public static String m(int i2, int i3, String str) {
        StringBuilder sb = new StringBuilder(i2);
        sb.append(str);
        sb.append(i3);
        return sb.toString();
    }

    public static String m(String str, KClass kClass, String str2, KClass kClass2) {
        return str + kClass + str2 + kClass2;
    }

    public static String m(StringBuilder sb, double d2, String str) {
        sb.append(d2);
        sb.append(str);
        return sb.toString();
    }
}
