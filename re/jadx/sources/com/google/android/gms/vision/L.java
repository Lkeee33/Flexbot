package com.google.android.gms.vision;

import android.util.Log;
import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public class L {
    public static boolean isLoggable(int i2) {
        return 4 <= i2;
    }

    public static int zza(String str, Object... objArr) {
        if (isLoggable(2)) {
            return Log.v("Vision", String.format(str, objArr));
        }
        return 0;
    }

    public static int zza(Throwable th, String str, Object... objArr) {
        if (!isLoggable(6)) {
            return 0;
        }
        if (isLoggable(3)) {
            return Log.e("Vision", String.format(str, objArr), th);
        }
        String str2 = String.format(str, objArr);
        String strValueOf = String.valueOf(th);
        StringBuilder sb = new StringBuilder(strValueOf.length() + str2.length() + 2);
        sb.append(str2);
        sb.append(": ");
        sb.append(strValueOf);
        return Log.e("Vision", sb.toString());
    }

    public static int zzb(String str, Object... objArr) {
        if (isLoggable(3)) {
            return Log.d("Vision", String.format(str, objArr));
        }
        return 0;
    }

    public static int zzc(String str, Object... objArr) {
        if (isLoggable(6)) {
            return Log.e("Vision", String.format(str, objArr));
        }
        return 0;
    }
}
