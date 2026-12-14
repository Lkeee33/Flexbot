package app.cash.sqldelight.driver.android;

import android.database.Cursor;
import app.cash.sqldelight.db.QueryResult;
import app.cash.sqldelight.db.SqlCursor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidSqliteDriver.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class AndroidCursor implements SqlCursor {
    public final Cursor cursor;

    public AndroidCursor(Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        this.cursor = cursor;
    }

    @Override // app.cash.sqldelight.db.SqlCursor
    public final Boolean getBoolean(int i2) {
        Cursor cursor = this.cursor;
        if (cursor.isNull(i2)) {
            return null;
        }
        return Boolean.valueOf(cursor.getLong(i2) == 1);
    }

    @Override // app.cash.sqldelight.db.SqlCursor
    public final byte[] getBytes() {
        Cursor cursor = this.cursor;
        if (cursor.isNull(5)) {
            return null;
        }
        return cursor.getBlob(5);
    }

    @Override // app.cash.sqldelight.db.SqlCursor
    public final Long getLong(int i2) {
        Cursor cursor = this.cursor;
        if (cursor.isNull(i2)) {
            return null;
        }
        return Long.valueOf(cursor.getLong(i2));
    }

    @Override // app.cash.sqldelight.db.SqlCursor
    public final String getString(int i2) {
        Cursor cursor = this.cursor;
        if (cursor.isNull(i2)) {
            return null;
        }
        return cursor.getString(i2);
    }

    @Override // app.cash.sqldelight.db.SqlCursor
    public final QueryResult.Value next() {
        return QueryResult.Value.m10380boximpl(QueryResult.Value.m10381constructorimpl(Boolean.valueOf(this.cursor.moveToNext())));
    }
}
