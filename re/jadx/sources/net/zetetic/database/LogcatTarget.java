package net.zetetic.database;

import android.util.Log;

/* JADX INFO: loaded from: classes20.dex */
public class LogcatTarget implements LogTarget {
    @Override // net.zetetic.database.LogTarget
    public final boolean isLoggable(String str, int i2) {
        return Log.isLoggable(str, i2);
    }

    @Override // net.zetetic.database.LogTarget
    public final void log(int i2, String str, String str2, Throwable th) {
        if (i2 == 4) {
            Log.i(str, str2, th);
            return;
        }
        if (i2 == 5) {
            Log.w(str, str2, th);
        } else if (i2 == 6) {
            Log.e(str, str2, th);
        } else {
            if (i2 != 7) {
                return;
            }
            Log.wtf(str, str2, th);
        }
    }
}
