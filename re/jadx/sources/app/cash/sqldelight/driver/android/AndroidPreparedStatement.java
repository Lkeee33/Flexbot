package app.cash.sqldelight.driver.android;

import androidx.sqlite.db.SupportSQLiteStatement;
import app.cash.sqldelight.db.QueryResult;
import app.cash.sqldelight.db.SqlCursor;
import java.io.IOException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidSqliteDriver.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class AndroidPreparedStatement implements AndroidStatement {
    public final SupportSQLiteStatement statement;

    public AndroidPreparedStatement(SupportSQLiteStatement statement) {
        Intrinsics.checkNotNullParameter(statement, "statement");
        this.statement = statement;
    }

    @Override // app.cash.sqldelight.db.SqlPreparedStatement
    public final void bindBoolean(int i2, Boolean bool) {
        this.statement.bindLong(i2 + 1, bool.booleanValue() ? 1L : 0L);
    }

    @Override // app.cash.sqldelight.db.SqlPreparedStatement
    public final void bindBytes(byte[] bArr) {
        SupportSQLiteStatement supportSQLiteStatement = this.statement;
        if (bArr == null) {
            supportSQLiteStatement.bindNull(6);
        } else {
            supportSQLiteStatement.bindBlob(6, bArr);
        }
    }

    @Override // app.cash.sqldelight.db.SqlPreparedStatement
    public final void bindLong(int i2, Long l2) {
        SupportSQLiteStatement supportSQLiteStatement = this.statement;
        int i3 = i2 + 1;
        if (l2 == null) {
            supportSQLiteStatement.bindNull(i3);
        } else {
            supportSQLiteStatement.bindLong(i3, l2.longValue());
        }
    }

    @Override // app.cash.sqldelight.db.SqlPreparedStatement
    public final void bindString(int i2, String str) {
        SupportSQLiteStatement supportSQLiteStatement = this.statement;
        int i3 = i2 + 1;
        if (str == null) {
            supportSQLiteStatement.bindNull(i3);
        } else {
            supportSQLiteStatement.bindString(i3, str);
        }
    }

    @Override // app.cash.sqldelight.driver.android.AndroidStatement
    public final void close() throws IOException {
        this.statement.close();
    }

    @Override // app.cash.sqldelight.driver.android.AndroidStatement
    public final long execute() {
        return this.statement.executeUpdateDelete();
    }

    @Override // app.cash.sqldelight.driver.android.AndroidStatement
    public final <R> R executeQuery(Function1<? super SqlCursor, ? extends QueryResult<R>> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        throw new UnsupportedOperationException();
    }
}
