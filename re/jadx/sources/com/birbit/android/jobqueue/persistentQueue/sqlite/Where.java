package com.birbit.android.jobqueue.persistentQueue.sqlite;

import a.C0742g$$ExternalSyntheticOutline0;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;

/* JADX INFO: loaded from: classes26.dex */
public final class Where {
    public final String[] args;
    public SQLiteStatement countReadyStmt;
    public String findJobsQuery;
    public SQLiteStatement nextJobDelayUntilStmt;
    public String nextJobQuery;
    public final String query;
    static final String NEVER = Long.toString(Long.MIN_VALUE);
    static final String FOREVER = Long.toString(Long.MAX_VALUE);

    public Where(String str, String[] strArr) {
        this.query = str;
        this.args = strArr;
    }

    public final SQLiteStatement nextJobDelayUntil(SQLiteDatabase sQLiteDatabase, SqlHelper sqlHelper) {
        SQLiteStatement sQLiteStatement = this.nextJobDelayUntilStmt;
        if (sQLiteStatement == null) {
            String str = this.query;
            String strCreateSelectOneField = sqlHelper.createSelectOneField(DbOpenHelper.DEADLINE_COLUMN.columnName, str, new SqlHelper.Order[0]);
            String strCreateSelectOneField2 = sqlHelper.createSelectOneField(DbOpenHelper.DELAY_UNTIL_NS_COLUMN.columnName, str, new SqlHelper.Order[0]);
            StringBuilder sb = sqlHelper.reusedStringBuilder;
            sb.setLength(0);
            sb.append("SELECT * FROM (");
            sb.append(strCreateSelectOneField);
            sb.append(" ORDER BY 1 ASC LIMIT 1");
            this.nextJobDelayUntilStmt = sQLiteDatabase.compileStatement(C0742g$$ExternalSyntheticOutline0.m(sb, ") UNION SELECT * FROM (", strCreateSelectOneField2, " ORDER BY 1 ASC LIMIT 1", ") ORDER BY 1 ASC LIMIT 1"));
        } else {
            sQLiteStatement.clearBindings();
        }
        int i2 = 1;
        while (true) {
            String[] strArr = this.args;
            if (i2 > strArr.length) {
                this.nextJobDelayUntilStmt.bindString(1, FOREVER);
                this.nextJobDelayUntilStmt.bindString(strArr.length + 1, NEVER);
                return this.nextJobDelayUntilStmt;
            }
            int i3 = i2 - 1;
            this.nextJobDelayUntilStmt.bindString(i2, strArr[i3]);
            this.nextJobDelayUntilStmt.bindString(strArr.length + i2, strArr[i3]);
            i2++;
        }
    }
}
