package com.amazon.rabbit.android.data.dao;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteStatement;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public abstract class RabbitSQLiteOpenHelper extends SQLiteOpenHelper implements EncryptedDatabase {
    private static final String TAG = "com.amazon.rabbit.android.data.dao.RabbitSQLiteOpenHelper";
    private final Context mContext;

    public RabbitSQLiteOpenHelper(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i2) {
        super(context, str, cursorFactory, i2);
        this.mContext = context;
    }

    public final void deleteAllData(String... strArr) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.beginTransaction();
        try {
            for (String str : strArr) {
                writableDatabase.delete(str, null, null);
            }
            writableDatabase.setTransactionSuccessful();
        } finally {
            writableDatabase.endTransaction();
        }
    }

    @Override // com.amazon.rabbit.android.data.dao.EncryptedDatabase
    public final void deleteDatabase() {
        try {
            close();
        } catch (Exception unused) {
        }
        if (this.mContext.deleteDatabase(getDatabaseName())) {
            return;
        }
        RLog.w(TAG, "Failed to delete database: " + getDatabaseName());
    }

    public void enableSecureDelete(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.rawQuery("PRAGMA secure_delete = ON", null);
    }

    public final boolean isDatabaseEmpty(String... strArr) {
        SQLiteDatabase readableDatabase = getReadableDatabase();
        for (String str : strArr) {
            SQLiteStatement sQLiteStatementCompileStatement = readableDatabase.compileStatement("select exists (select 1 from " + str + CrashDetailKeys.CLOSED_PARENTHESIS);
            try {
                if (sQLiteStatementCompileStatement.simpleQueryForLong() != 0) {
                    return false;
                }
                sQLiteStatementCompileStatement.close();
            } finally {
                sQLiteStatementCompileStatement.close();
            }
        }
        return true;
    }

    @Override // com.amazon.rabbit.android.data.dao.EncryptedDatabase
    public final void vacuum() {
        getWritableDatabase().execSQL("VACUUM");
    }
}
