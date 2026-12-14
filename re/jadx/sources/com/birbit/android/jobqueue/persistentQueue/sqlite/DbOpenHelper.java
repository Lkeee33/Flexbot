package com.birbit.android.jobqueue.persistentQueue.sqlite;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;

/* JADX INFO: loaded from: classes26.dex */
public final class DbOpenHelper extends SQLiteOpenHelper {
    static final int COLUMN_COUNT = 12;
    private static final int DB_VERSION = 12;
    static final String JOB_HOLDER_TABLE_NAME = "job_holder";
    static final String JOB_TAGS_TABLE_NAME = "job_holder_tags";
    static final int TAGS_COLUMN_COUNT = 3;
    static final String TAG_INDEX_NAME = "TAG_NAME_INDEX";
    static final SqlHelper.Property INSERTION_ORDER_COLUMN = new SqlHelper.Property("insertionOrder", "integer", 0);
    static final SqlHelper.Property ID_COLUMN = new SqlHelper.Property("_id", "text", 1, null, true);
    static final SqlHelper.Property PRIORITY_COLUMN = new SqlHelper.Property(ExtendedNewsfeedRow.PRIORITY, "integer", 2);
    static final SqlHelper.Property GROUP_ID_COLUMN = new SqlHelper.Property("group_id", "text", 3);
    static final SqlHelper.Property RUN_COUNT_COLUMN = new SqlHelper.Property("run_count", "integer", 4);
    static final SqlHelper.Property CREATED_NS_COLUMN = new SqlHelper.Property("created_ns", "long", 5);
    static final SqlHelper.Property DELAY_UNTIL_NS_COLUMN = new SqlHelper.Property("delay_until_ns", "long", 6);
    static final SqlHelper.Property RUNNING_SESSION_ID_COLUMN = new SqlHelper.Property("running_session_id", "long", 7);
    static final SqlHelper.Property REQUIRED_NETWORK_TYPE_COLUMN = new SqlHelper.Property("network_type", "integer", 8);
    static final SqlHelper.Property DEADLINE_COLUMN = new SqlHelper.Property("deadline", "integer", 9);
    static final SqlHelper.Property CANCEL_ON_DEADLINE_COLUMN = new SqlHelper.Property("cancel_on_deadline", "integer", 10);
    static final SqlHelper.Property CANCELLED_COLUMN = new SqlHelper.Property("cancelled", "integer", 11);
    static final SqlHelper.Property TAGS_ID_COLUMN = new SqlHelper.Property("_id", "integer", 0);
    static final SqlHelper.Property TAGS_JOB_ID_COLUMN = new SqlHelper.Property("job_id", "text", 1, new SqlHelper.ForeignKey(), false);
    static final SqlHelper.Property TAGS_NAME_COLUMN = new SqlHelper.Property("tag_name", "text", 2);

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(SqlHelper.create(JOB_HOLDER_TABLE_NAME, INSERTION_ORDER_COLUMN, ID_COLUMN, PRIORITY_COLUMN, GROUP_ID_COLUMN, RUN_COUNT_COLUMN, CREATED_NS_COLUMN, DELAY_UNTIL_NS_COLUMN, RUNNING_SESSION_ID_COLUMN, REQUIRED_NETWORK_TYPE_COLUMN, DEADLINE_COLUMN, CANCEL_ON_DEADLINE_COLUMN, CANCELLED_COLUMN));
        SqlHelper.Property property = TAGS_ID_COLUMN;
        SqlHelper.Property property2 = TAGS_JOB_ID_COLUMN;
        SqlHelper.Property property3 = TAGS_NAME_COLUMN;
        sQLiteDatabase.execSQL(SqlHelper.create(JOB_TAGS_TABLE_NAME, property, property2, property3));
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS TAG_NAME_INDEX ON job_holder_tags(" + property3.columnName + CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        onUpgrade(sQLiteDatabase, i2, i3);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        if (i2 != 11) {
            sQLiteDatabase.execSQL(SqlHelper.drop(JOB_HOLDER_TABLE_NAME));
            sQLiteDatabase.execSQL(SqlHelper.drop(JOB_TAGS_TABLE_NAME));
            sQLiteDatabase.execSQL("DROP INDEX IF EXISTS TAG_NAME_INDEX");
            onCreate(sQLiteDatabase);
            return;
        }
        StringBuilder sb = new StringBuilder("ALTER TABLE job_holder ADD COLUMN ");
        SqlHelper.Property property = CANCELLED_COLUMN;
        sb.append(property.columnName);
        sb.append(" ");
        sb.append(property.type);
        sQLiteDatabase.execSQL(sb.toString());
    }
}
