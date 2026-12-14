package com.reactnativecommunity.asyncstorage;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: loaded from: classes17.dex */
public final class ReactDatabaseSupplier extends SQLiteOpenHelper {
    public static final String DATABASE_NAME = "RKStorage";
    private static final int DATABASE_VERSION = 1;
    static final String KEY_COLUMN = "key";
    private static final int SLEEP_TIME_MS = 30;
    static final String TABLE_CATALYST = "catalystLocalStorage";
    static final String VALUE_COLUMN = "value";
    static final String VERSION_TABLE_CREATE = "CREATE TABLE catalystLocalStorage (key TEXT PRIMARY KEY, value TEXT NOT NULL)";
    private static ReactDatabaseSupplier sReactDatabaseSupplierInstance;
    public Context mContext;
    public SQLiteDatabase mDb;
    public long mMaximumDatabaseSize;

    public static void deleteInstance() {
        sReactDatabaseSupplierInstance = null;
    }

    public static ReactDatabaseSupplier getInstance(Context context) {
        if (sReactDatabaseSupplierInstance == null) {
            Context applicationContext = context.getApplicationContext();
            ReactDatabaseSupplier reactDatabaseSupplier = new ReactDatabaseSupplier(applicationContext, DATABASE_NAME, null, 1);
            reactDatabaseSupplier.mMaximumDatabaseSize = BuildConfig.AsyncStorage_db_size.longValue() * 1048576;
            reactDatabaseSupplier.mContext = applicationContext;
            sReactDatabaseSupplierInstance = reactDatabaseSupplier;
        }
        return sReactDatabaseSupplierInstance;
    }

    public final synchronized void closeDatabase() {
        SQLiteDatabase sQLiteDatabase = this.mDb;
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
            this.mDb.close();
            this.mDb = null;
        }
    }

    public final synchronized void ensureDatabase() {
        SQLiteDatabase sQLiteDatabase = this.mDb;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
            SQLiteException e2 = null;
            for (int i2 = 0; i2 < 2; i2++) {
                if (i2 > 0) {
                    try {
                        synchronized (this) {
                            closeDatabase();
                            this.mContext.deleteDatabase(DATABASE_NAME);
                        }
                    } catch (SQLiteException e3) {
                        e2 = e3;
                        try {
                            Thread.sleep(30L);
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                        }
                    }
                }
                this.mDb = getWritableDatabase();
            }
            SQLiteDatabase sQLiteDatabase2 = this.mDb;
            if (sQLiteDatabase2 == null) {
                throw e2;
            }
            sQLiteDatabase2.setMaximumSize(this.mMaximumDatabaseSize);
        }
    }

    public final synchronized SQLiteDatabase get() {
        ensureDatabase();
        return this.mDb;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(VERSION_TABLE_CREATE);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        if (i2 != i3) {
            synchronized (this) {
                closeDatabase();
                this.mContext.deleteDatabase(DATABASE_NAME);
            }
            onCreate(sQLiteDatabase);
        }
    }
}
