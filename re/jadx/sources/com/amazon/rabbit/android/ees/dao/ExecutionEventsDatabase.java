package com.amazon.rabbit.android.ees.dao;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.amazon.rabbit.android.data.dao.DaoEncryptionManager;
import com.amazon.rabbit.android.data.dao.EncryptedDatabase;
import com.amazon.rabbit.android.data.database.RabbitDatabaseOpener;
import com.amazon.rabbit.android.data.database.RabbitEncryptedDatabaseOpener;
import com.google.common.base.Preconditions;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import net.zetetic.database.sqlcipher.SQLiteDatabase;

/* JADX INFO: loaded from: classes4.dex */
public class ExecutionEventsDatabase implements RabbitDatabaseOpener.RabbitDatabaseCallbacks, EncryptedDatabase {
    private static final String DATABASE_NAME = "rabbit_execution_events_db";
    private static final int DATABASE_VERSION = 13;
    private static final String LOG_TAG = "ExecutionEventsDatabase";
    private static final List<ExecutionEventColumn> TABLE_COLUMNS = new ArrayList<ExecutionEventColumn>() { // from class: com.amazon.rabbit.android.ees.dao.ExecutionEventsDatabase.1
        {
            add(new ExecutionEventColumn(ExecutionEventDaoConstants.COLUMN_EVENT_TYPE, "TEXT"));
            add(new ExecutionEventColumn(ExecutionEventDaoConstants.COLUMN_EVENT_ID, "TEXT"));
            add(new ExecutionEventColumn("transporterId", "TEXT", true));
            add(new ExecutionEventColumn(ExecutionEventDaoConstants.COLUMN_EVENT_NAME, "TEXT"));
            add(new ExecutionEventColumn(ExecutionEventDaoConstants.COLUMN_EVENT_DATE, "INTEGER"));
            add(new ExecutionEventColumn(ExecutionEventDaoConstants.COLUMN_DEVICE_SERIAL, "TEXT", true));
            add(new ExecutionEventColumn("latitude", "REAL", true));
            add(new ExecutionEventColumn("longitude", "REAL", true));
            add(new ExecutionEventColumn("altitude", "REAL", true));
            add(new ExecutionEventColumn("locationAccuracy", "REAL", true));
            add(new ExecutionEventColumn(ExecutionEventDaoConstants.COLUMN_LOCATION_PROVIDER, "TEXT", true));
            add(new ExecutionEventColumn(ExecutionEventDaoConstants.COLUMN_LOCATION_TIME, "INTEGER", true));
            add(new ExecutionEventColumn("addressId", "TEXT", true));
            add(new ExecutionEventColumn(ExecutionEventDaoConstants.COLUMN_RELEVANT_TR_IDS, "TEXT", true));
            add(new ExecutionEventColumn(ExecutionEventDaoConstants.COLUMN_RELEVANT_SCANNABLE_IDS, "TEXT", true));
            add(new ExecutionEventColumn(ExecutionEventDaoConstants.COLUMN_CLIENT_ACCOUNT_ID, "TEXT", true));
            add(new ExecutionEventColumn(ExecutionEventDaoConstants.COLUMN_REQUESTED_AMOUNT, "TEXT", true));
            add(new ExecutionEventColumn(ExecutionEventDaoConstants.COLUMN_COLLECTED_AMOUNT, "TEXT", true));
            add(new ExecutionEventColumn("paymentMethod", "TEXT", true));
            add(new ExecutionEventColumn(ExecutionEventDaoConstants.COLUMN_ACTIVITY_ID, "TEXT", true));
            add(new ExecutionEventColumn(ExecutionEventDaoConstants.COLUMN_MILEAGE, "TEXT", true));
            add(new ExecutionEventColumn(ExecutionEventDaoConstants.COLUMN_SEQUENCE_ID, "TEXT", true));
            add(new ExecutionEventColumn(ExecutionEventDaoConstants.COLUMN_NAVIGATION_TYPE, "TEXT", true));
            add(new ExecutionEventColumn(ExecutionEventDaoConstants.COLUMN_GEOFENCES, "TEXT", true));
            add(new ExecutionEventColumn("trId", "TEXT", true));
            add(new ExecutionEventColumn("scannableId", "TEXT", true));
            add(new ExecutionEventColumn(ExecutionEventDaoConstants.COLUMN_LOCATION_OVERRIDE_USED, "BOOLEAN", true));
            add(new ExecutionEventColumn(ExecutionEventDaoConstants.COLUMN_IS_ONLINE, "BOOLEAN", true));
            add(new ExecutionEventColumn("reason", "TEXT", true));
            add(new ExecutionEventColumn("type", "TEXT", true));
            add(new ExecutionEventColumn(ExecutionEventDaoConstants.COLUMN_FALLBACK_TYPE, "TEXT", true));
            add(new ExecutionEventColumn(ExecutionEventDaoConstants.COLUMN_SVA_REFERENCE_ID, "TEXT", true));
            add(new ExecutionEventColumn(ExecutionEventDaoConstants.COLUMN_CUSTOMER_DIRECTED_ID, "TEXT", true));
            add(new ExecutionEventColumn(ExecutionEventDaoConstants.COLUMN_LOAD_AMOUNT, "TEXT", true));
            add(new ExecutionEventColumn(ExecutionEventDaoConstants.COLUMN_LOAD_HISTORY, "TEXT", true));
            add(new ExecutionEventColumn(ExecutionEventDaoConstants.COLUMN_SESSION_ID, "TEXT", true));
        }
    };
    private final Context mContext;
    private final RabbitEncryptedDatabaseOpener mDatabaseOpener;

    public static class ExecutionEventColumn {
        public final String mDataType;
        public boolean mIsNullable;
        public final String mName;

        public ExecutionEventColumn(String str, String str2) {
            this(str, str2, false);
        }

        public ExecutionEventColumn(String str, String str2, boolean z2) {
            Preconditions.checkArgument(!TextUtils.isEmpty(str), "Column name must be specified");
            this.mName = str;
            Preconditions.checkNotNull(str2, "DataType for the column can't be null");
            this.mDataType = str2;
            this.mIsNullable = z2;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.mName);
            sb.append(" ");
            sb.append(this.mDataType);
            if (!this.mIsNullable) {
                sb.append(" NOT NULL");
            }
            return sb.toString();
        }
    }

    @Inject
    public ExecutionEventsDatabase(Context context, DaoEncryptionManager daoEncryptionManager) {
        RabbitEncryptedDatabaseOpener rabbitEncryptedDatabaseOpener = new RabbitEncryptedDatabaseOpener(context, 13, DATABASE_NAME, daoEncryptionManager, null);
        this.mDatabaseOpener = rabbitEncryptedDatabaseOpener;
        rabbitEncryptedDatabaseOpener.registerDatabaseLifecycleListener(this);
        this.mContext = context;
    }

    private void dropTable(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.executeSql("DROP TABLE IF EXISTS TABLE_EXECUTION_EVENTS", null);
    }

    private String getIndexCreationQuery() {
        return "CREATE INDEX eventTypeIndex ON TABLE_EXECUTION_EVENTS ( eventType )";
    }

    private String getTableCreationQuery() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(TABLE_COLUMNS);
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("CREATE TABLE IF NOT EXISTS TABLE_EXECUTION_EVENTS ( ", TextUtils.join(",", arrayList), " )");
    }

    public void close() {
        this.mDatabaseOpener.close();
    }

    @Override // com.amazon.rabbit.android.data.dao.EncryptedDatabase
    public void deleteAllData() {
        getWritableDatabase().delete(ExecutionEventDaoConstants.TABLE_EXECUTION_EVENTS, (String) null, (String[]) null);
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

    @Override // com.amazon.rabbit.android.data.dao.EncryptedDatabase
    public boolean isDatabaseEmpty() {
        Cursor cursorQuery = getReadableDatabase().query(ExecutionEventDaoConstants.TABLE_EXECUTION_EVENTS, null, null, null, null, String.valueOf(1));
        try {
            return cursorQuery.getCount() <= 0;
        } finally {
            cursorQuery.close();
        }
    }

    @Override // com.amazon.rabbit.android.data.database.RabbitDatabaseOpener.RabbitDatabaseCallbacks
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.executeSql(getTableCreationQuery(), null);
        sQLiteDatabase.executeSql(getIndexCreationQuery(), null);
    }

    @Override // com.amazon.rabbit.android.data.database.RabbitDatabaseOpener.RabbitDatabaseCallbacks
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        dropTable(sQLiteDatabase);
        onCreate(sQLiteDatabase);
    }

    @Override // com.amazon.rabbit.android.data.database.RabbitDatabaseOpener.RabbitDatabaseCallbacks
    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        this.mDatabaseOpener.enableSecureDelete(sQLiteDatabase);
        this.mDatabaseOpener.enableAutoVacuum(sQLiteDatabase);
        sQLiteDatabase.executeSql(getTableCreationQuery(), null);
    }

    @Override // com.amazon.rabbit.android.data.database.RabbitDatabaseOpener.RabbitDatabaseCallbacks
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        dropTable(sQLiteDatabase);
        onCreate(sQLiteDatabase);
    }

    @Override // com.amazon.rabbit.android.data.dao.EncryptedDatabase
    public void vacuum() {
        getWritableDatabase().executeSql("VACUUM", null);
    }
}
