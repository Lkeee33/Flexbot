package com.birbit.android.jobqueue.persistentQueue.sqlite;

import a.G$$ExternalSyntheticOutline0;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import com.amazon.coral.profiler.ProfilerCategory;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.birbit.android.jobqueue.log.JqLog;

/* JADX INFO: loaded from: classes26.dex */
public final class SqlHelper {
    public final String FIND_BY_ID_QUERY;
    public final String LOAD_ALL_IDS_QUERY;
    public final String LOAD_TAGS_QUERY;
    public final String RE_ENABLE_PENDING_CANCELLATIONS_QUERY;
    public SQLiteStatement countStatement;
    public final SQLiteDatabase db;
    public SQLiteStatement deleteJobTagsStatement;
    public SQLiteStatement deleteStatement;
    public SQLiteStatement insertOrReplaceStatement;
    public SQLiteStatement insertStatement;
    public SQLiteStatement insertTagsStatement;
    public SQLiteStatement markAsCancelledStatement;
    public SQLiteStatement onJobFetchedForRunningStatement;
    public final String primaryKeyColumnName;
    public final StringBuilder reusedStringBuilder = new StringBuilder();

    public static class ForeignKey {
    }

    public static class Order {
        public final Property property;
        public final Type type;

        public enum Type {
            ASC,
            DESC
        }

        public Order(Property property, Type type) {
            this.property = property;
            this.type = type;
        }
    }

    public static class Property {
        public final int columnIndex;
        public final String columnName;
        public final ForeignKey foreignKey;
        public final String type;
        public final boolean unique;

        public Property(String str, String str2, int i2) {
            this(str, str2, i2, null, false);
        }

        public Property(String str, String str2, int i2, ForeignKey foreignKey, boolean z2) {
            this.columnName = str;
            this.type = str2;
            this.columnIndex = i2;
            this.foreignKey = foreignKey;
            this.unique = z2;
        }
    }

    public SqlHelper(SQLiteDatabase sQLiteDatabase, String str) {
        this.db = sQLiteDatabase;
        this.primaryKeyColumnName = str;
        StringBuilder sb = new StringBuilder("SELECT * FROM job_holder WHERE ");
        Property property = DbOpenHelper.ID_COLUMN;
        this.FIND_BY_ID_QUERY = G$$ExternalSyntheticOutline0.m(sb, property.columnName, " = ?");
        Property property2 = DbOpenHelper.TAGS_JOB_ID_COLUMN;
        String str2 = property2.columnName;
        Property property3 = DbOpenHelper.TAGS_NAME_COLUMN;
        String str3 = property3.columnName;
        this.LOAD_ALL_IDS_QUERY = G$$ExternalSyntheticOutline0.m(new StringBuilder("SELECT "), property.columnName, " FROM job_holder");
        StringBuilder sb2 = new StringBuilder("SELECT ");
        sb2.append(property3.columnName);
        sb2.append(" FROM job_holder_tags WHERE ");
        this.LOAD_TAGS_QUERY = G$$ExternalSyntheticOutline0.m(sb2, property2.columnName, " = ?");
        this.RE_ENABLE_PENDING_CANCELLATIONS_QUERY = G$$ExternalSyntheticOutline0.m(new StringBuilder("UPDATE job_holder SET "), DbOpenHelper.CANCELLED_COLUMN.columnName, " = 0");
    }

    public static void addPlaceholdersInto(StringBuilder sb, int i2) {
        if (i2 == 0) {
            throw new IllegalArgumentException("cannot create placeholders for 0 items");
        }
        sb.append(ProfilerCategory.UNKNOWN);
        for (int i3 = 1; i3 < i2; i3++) {
            sb.append(",?");
        }
    }

    public static String create(String str, Property property, Property... propertyArr) {
        StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("CREATE TABLE IF NOT EXISTS ", str, " (");
        sbM.append(property.columnName);
        sbM.append(" ");
        sbM.append(property.type);
        sbM.append("  primary key ");
        for (Property property2 : propertyArr) {
            sbM.append(", `");
            sbM.append(property2.columnName);
            sbM.append("` ");
            sbM.append(property2.type);
            if (property2.unique) {
                sbM.append(" UNIQUE");
            }
        }
        for (Property property3 : propertyArr) {
            if (property3.foreignKey != null) {
                sbM.append(", FOREIGN KEY(`");
                sbM.append(property3.columnName);
                sbM.append("`) REFERENCES job_holder(`_id`) ON DELETE CASCADE");
            }
        }
        sbM.append(" );");
        JqLog.d(sbM.toString(), new Object[0]);
        return sbM.toString();
    }

    public static String drop(String str) {
        return TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("DROP TABLE IF EXISTS ", str);
    }

    public final String createSelect(String str, Integer num, Order... orderArr) {
        StringBuilder sb = this.reusedStringBuilder;
        sb.setLength(0);
        sb.append("SELECT * FROM ");
        sb.append("job_holder");
        if (str != null) {
            sb.append(" WHERE ");
            sb.append(str);
        }
        int length = orderArr.length;
        boolean z2 = true;
        int i2 = 0;
        while (i2 < length) {
            Order order = orderArr[i2];
            if (z2) {
                sb.append(" ORDER BY ");
            } else {
                sb.append(",");
            }
            sb.append(order.property.columnName);
            sb.append(" ");
            sb.append(order.type);
            i2++;
            z2 = false;
        }
        if (num != null) {
            sb.append(" LIMIT ");
            sb.append(num);
        }
        return sb.toString();
    }

    public final String createSelectOneField(String str, String str2, Order... orderArr) {
        StringBuilder sb = this.reusedStringBuilder;
        sb.setLength(0);
        sb.append("SELECT ");
        sb.append(str);
        sb.append(" FROM ");
        sb.append("job_holder");
        if (str2 != null) {
            sb.append(" WHERE ");
            sb.append(str2);
        }
        int length = orderArr.length;
        boolean z2 = true;
        int i2 = 0;
        while (i2 < length) {
            Order order = orderArr[i2];
            if (z2) {
                sb.append(" ORDER BY ");
            } else {
                sb.append(",");
            }
            sb.append(order.property.columnName);
            sb.append(" ");
            sb.append(order.type);
            i2++;
            z2 = false;
        }
        return sb.toString();
    }

    public final SQLiteStatement getInsertStatement() {
        if (this.insertStatement == null) {
            StringBuilder sb = this.reusedStringBuilder;
            sb.setLength(0);
            sb.append("INSERT INTO ");
            sb.append("job_holder");
            sb.append(" VALUES (");
            for (int i2 = 0; i2 < 12; i2++) {
                if (i2 != 0) {
                    sb.append(",");
                }
                sb.append(ProfilerCategory.UNKNOWN);
            }
            sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            this.insertStatement = this.db.compileStatement(sb.toString());
        }
        return this.insertStatement;
    }
}
