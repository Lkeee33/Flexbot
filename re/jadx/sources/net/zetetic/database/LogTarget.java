package net.zetetic.database;

/* JADX INFO: loaded from: classes20.dex */
public interface LogTarget {
    boolean isLoggable(String str, int i2);

    void log(int i2, String str, String str2, Throwable th);
}
