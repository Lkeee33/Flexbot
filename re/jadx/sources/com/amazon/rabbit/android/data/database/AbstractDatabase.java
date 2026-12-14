package com.amazon.rabbit.android.data.database;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import com.amazon.rabbit.android.data.dao.EncryptedDatabase;
import com.amazon.rabbit.android.util.SqlUtils;
import com.google.common.base.Preconditions;
import com.google.common.io.Closeables;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import net.zetetic.database.sqlcipher.SQLiteDatabase;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractDatabase implements RabbitDatabaseOpener.RabbitDatabaseCallbacks, EncryptedDatabase {
    protected final Context mContext;
    protected final RabbitDatabaseOpener mDatabaseOpener;
    protected final String mDbSchemaFileName;
    protected boolean mHasDbStats;

    @VisibleForTesting
    protected boolean mLoadSchemaFromResources;

    public AbstractDatabase(Context context, String str, int i2, String str2) {
        this(context, str, new RabbitDatabaseOpener(context, str2, null, i2));
    }

    public AbstractDatabase(Context context, String str, RabbitDatabaseOpener rabbitDatabaseOpener) {
        this.mLoadSchemaFromResources = false;
        this.mDbSchemaFileName = (String) Preconditions.checkNotNull(str, "dbSchemaFileName");
        this.mContext = (Context) Preconditions.checkNotNull(context, "context");
        this.mHasDbStats = true;
        this.mDatabaseOpener = rabbitDatabaseOpener;
        rabbitDatabaseOpener.registerDatabaseLifecycleListener(this);
    }

    public void analyze() {
        if (this.mHasDbStats || isDatabaseEmpty()) {
            return;
        }
        getWritableDatabase().executeSql("ANALYZE", null);
        this.mHasDbStats = true;
    }

    public void close() {
        this.mDatabaseOpener.close();
    }

    public void createSchema(SQLiteDatabase sQLiteDatabase) throws Throwable {
        if (TextUtils.isEmpty(this.mDbSchemaFileName)) {
            throw new IllegalArgumentException("the Db schemaFileName could not be null or empty, either define the file or override this method");
        }
        InputStream inputStream = null;
        try {
            try {
                InputStream resourceAsStream = this.mLoadSchemaFromResources ? getClass().getResourceAsStream(this.mDbSchemaFileName) : null;
                if (resourceAsStream == null) {
                    try {
                        resourceAsStream = this.mContext.getAssets().open(this.mDbSchemaFileName);
                    } catch (IOException e2) {
                        e = e2;
                        inputStream = resourceAsStream;
                        throw new IllegalStateException("Unable to load schema", e);
                    } catch (Throwable th) {
                        th = th;
                        inputStream = resourceAsStream;
                        Closeables.closeQuietly(inputStream);
                        throw th;
                    }
                }
                Iterator<String> it = SqlUtils.getSchemaFromStream(resourceAsStream).iterator();
                while (it.hasNext()) {
                    sQLiteDatabase.executeSql(it.next(), null);
                }
                Closeables.closeQuietly(resourceAsStream);
            } catch (IOException e3) {
                e = e3;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // com.amazon.rabbit.android.data.dao.EncryptedDatabase
    public void deleteAllData() {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.beginTransaction();
        Cursor cursorRawQueryWithFactory = writableDatabase.rawQueryWithFactory("SELECT name FROM sqlite_master WHERE type='table'", null, null);
        int columnIndexOrThrow = cursorRawQueryWithFactory.getColumnIndexOrThrow("name");
        try {
            cursorRawQueryWithFactory.moveToFirst();
            while (!cursorRawQueryWithFactory.isAfterLast()) {
                writableDatabase.delete(cursorRawQueryWithFactory.getString(columnIndexOrThrow), (String) null, (String[]) null);
                cursorRawQueryWithFactory.moveToNext();
            }
            writableDatabase.setTransactionSuccessful();
        } finally {
            cursorRawQueryWithFactory.close();
            writableDatabase.endTransaction();
        }
    }

    @Override // com.amazon.rabbit.android.data.dao.EncryptedDatabase
    public void deleteDatabase() {
        this.mDatabaseOpener.deleteDatabase();
    }

    public SQLiteDatabase getReadableDatabase() {
        return this.mDatabaseOpener.getReadableDatabase();
    }

    public SQLiteDatabase getWritableDatabase() {
        return this.mDatabaseOpener.getWritableDatabase();
    }

    public abstract boolean isDatabaseEmpty();

    @Override // com.amazon.rabbit.android.data.database.RabbitDatabaseOpener.RabbitDatabaseCallbacks
    public void onCreate(SQLiteDatabase sQLiteDatabase) throws Throwable {
        createSchema(sQLiteDatabase);
        this.mHasDbStats = false;
    }

    @Override // com.amazon.rabbit.android.data.database.RabbitDatabaseOpener.RabbitDatabaseCallbacks
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) throws Throwable {
        createSchema(sQLiteDatabase);
        this.mHasDbStats = false;
    }

    @Override // com.amazon.rabbit.android.data.database.RabbitDatabaseOpener.RabbitDatabaseCallbacks
    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        this.mDatabaseOpener.enableForeignKeyConstraints(sQLiteDatabase);
        this.mDatabaseOpener.enableSecureDelete(sQLiteDatabase);
        this.mDatabaseOpener.enableAutoVacuum(sQLiteDatabase);
        this.mDatabaseOpener.setWriteAheadLoggingEnabled(sQLiteDatabase);
    }

    @Override // com.amazon.rabbit.android.data.database.RabbitDatabaseOpener.RabbitDatabaseCallbacks
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) throws Throwable {
        createSchema(sQLiteDatabase);
        this.mHasDbStats = false;
    }

    @Override // com.amazon.rabbit.android.data.dao.EncryptedDatabase
    public void vacuum() {
        getWritableDatabase().executeSql("VACUUM", null);
    }
}
