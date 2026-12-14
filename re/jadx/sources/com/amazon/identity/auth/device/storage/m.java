package com.amazon.identity.auth.device.storage;

import android.annotation.TargetApi;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import com.amazon.identity.auth.device.da;
import com.amazon.identity.auth.device.o7;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class m {
    @TargetApi(26)
    public static Context a(Context context) {
        return new da(context).u() ? context.createDeviceProtectedStorageContext() : context;
    }

    @TargetApi(11)
    public static synchronized SQLiteDatabase a(SQLiteOpenHelper sQLiteOpenHelper) {
        SQLiteDatabase writableDatabase;
        try {
            writableDatabase = sQLiteOpenHelper.getWritableDatabase();
            o7.b("LocalDataStorageUtils");
        } catch (SQLiteException e2) {
            o7.a("LocalDataStorageUtils", "Failed to open MAP writable db", e2);
            if (!(e2 instanceof SQLiteDatabaseLockedException)) {
                throw e2;
            }
            sQLiteOpenHelper.close();
            try {
                SQLiteDatabase writableDatabase2 = sQLiteOpenHelper.getWritableDatabase();
                o7.b("LocalDataStorageUtils", "Successfully open MAP writable db after closing it and retry", "OpenMAPDBOnRetrySuccess");
                return writableDatabase2;
            } catch (SQLiteDatabaseLockedException e3) {
                o7.a("LocalDataStorageUtils", "Failed open MAP writable db after closing it and retry", e2, "OpenMAPDBOnRetryFailed");
                throw e3;
            }
        }
        return writableDatabase;
    }
}
