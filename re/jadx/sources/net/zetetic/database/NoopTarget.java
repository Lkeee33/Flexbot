package net.zetetic.database;

/* JADX INFO: loaded from: classes20.dex */
public class NoopTarget implements LogTarget {
    @Override // net.zetetic.database.LogTarget
    public final boolean isLoggable(String str, int i2) {
        return false;
    }

    @Override // net.zetetic.database.LogTarget
    public final void log(int i2, String str, String str2, Throwable th) {
    }
}
