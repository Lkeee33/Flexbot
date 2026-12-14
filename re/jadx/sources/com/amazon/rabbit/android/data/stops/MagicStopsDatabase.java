package com.amazon.rabbit.android.data.stops;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.amazon.rabbit.android.data.dao.RabbitSQLiteOpenHelper;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes3.dex */
@Singleton
public class MagicStopsDatabase extends RabbitSQLiteOpenHelper {
    private static final String DATABASE_NAME = "DeliveryExecutionDb";
    private static final int DATABASE_VERSION = 36;
    private static final String LOG_TAG = "MagicStopsDatabase";

    @Inject
    public MagicStopsDatabase(Context context) {
        super(context, DATABASE_NAME, null, 36);
    }

    private void createStopsTables(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS addresses(address_col_address_id TEXT PRIMARY KEY, address_col_address BLOB NOT NULL, address_col_address_iv BLOB NOT NULL ) ");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS stops(stops_col_local_stop_key TEXT PRIMARY KEY, stops_col_address_id TEXT NOT NULL, stops_col_stop_type TEXT NOT NULL, stops_col_stop_window_start_time INTEGER NOT NULL, stops_col_stop_window_end_time INTEGER NOT NULL, stops_col_stop_business_hours TEXT, stops_col_stop_execution_status TEXT NOT NULL, stops_col_stop_progress_status TEXT NOT NULL, stops_col_stop_exception_state TEXT NOT NULL, stops_col_stop_category TEXT NOT NULL, stops_col_tr_count INTEGER NOT NULL, stops_col_stop_display_label TEXT, stops_col_stop_sva_customer_info TEXT, stops_col_beacon_config TEXT, stops_col_skip_status INTEGER, stops_col_is_divert INTEGER, stops_col_is_allow_additional_pickup INTEGER, stops_col_route_id TEXT, stops_col_is_blocked INTEGER ) ");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS substops(substops_col_group_id TEXT PRIMARY KEY, substops_col_substop_type TEXT NOT NULL, substops_col_transport_request_id_list TEXT NOT NULL, substops_col_scannable_id_list TEXT NOT NULL, substops_col_last_action_time INTEGER, substops_col_tr_instructions TEXT NOT NULL, substops_col_tr_pickup_instructions TEXT NOT NULL, substops_col_tr_reason_codes TEXT NOT NULL, substops_col_max_min_age INTEGER NOT NULL, substops_col_address_id TEXT NOT NULL, substops_col_exception_state TEXT NOT NULL, substops_col_tr_promisetypes TEXT NOT NULL, substops_col_task_converted_transport_request_id_list TEXT NOT NULL ) ");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS stops_to_substops(stops_col_local_stop_key TEXT NOT NULL, substops_col_group_id TEXT NOT NULL ) ");
    }

    @Override // com.amazon.rabbit.android.data.dao.EncryptedDatabase
    public void deleteAllData() {
        deleteAllData(MagicStopsDaoConstants.TABLE_STOPS, MagicStopsDaoConstants.TABLE_SUBSTOPS, MagicStopsDaoConstants.TABLE_STOPS_TO_SUBSTOPS, MagicStopsDaoConstants.TABLE_STOP_ADDRESSES);
    }

    public void deleteAllStops() {
        deleteAllData();
    }

    @Override // com.amazon.rabbit.android.data.dao.EncryptedDatabase
    public boolean isDatabaseEmpty() {
        return isDatabaseEmpty(MagicStopsDaoConstants.TABLE_STOPS, MagicStopsDaoConstants.TABLE_SUBSTOPS);
    }

    public boolean isStopsDaoEmpty() {
        return isDatabaseEmpty();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onConfigure(SQLiteDatabase sQLiteDatabase) {
        super.onConfigure(sQLiteDatabase);
        sQLiteDatabase.setMaxSqlCacheSize(10);
        sQLiteDatabase.setForeignKeyConstraintsEnabled(true);
        enableSecureDelete(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        createStopsTables(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS stops");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS substops");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS stops_to_substops");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS addresses");
        onCreate(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS stops");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS substops");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS stops_to_substops");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS addresses");
        onCreate(sQLiteDatabase);
    }
}
