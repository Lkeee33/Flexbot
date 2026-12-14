package net.zetetic.database.sqlcipher;

import android.os.CancellationSignal;

/* JADX INFO: loaded from: classes20.dex */
public final class SQLiteDirectCursorDriver implements SQLiteCursorDriver {
    public final CancellationSignal mCancellationSignal;
    public final SQLiteDatabase mDatabase;
    public final String mEditTable;
    public final String mSql;

    public SQLiteDirectCursorDriver(SQLiteDatabase sQLiteDatabase, String str, String str2, CancellationSignal cancellationSignal) {
        this.mDatabase = sQLiteDatabase;
        this.mEditTable = str2;
        this.mSql = str;
        this.mCancellationSignal = cancellationSignal;
    }

    public final String toString() {
        return "SQLiteDirectCursorDriver: " + this.mSql;
    }
}
