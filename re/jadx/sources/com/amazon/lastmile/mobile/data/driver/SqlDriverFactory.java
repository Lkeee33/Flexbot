package com.amazon.lastmile.mobile.data.driver;

import app.cash.sqldelight.db.QueryResult;
import app.cash.sqldelight.db.SqlDriver;
import app.cash.sqldelight.db.SqlSchema;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: SqlDriverFactory.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J0\u0010\u0006\u001a\u00020\u00032\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/data/driver/SqlDriverFactory;", "", "getSqlDriver", "Lapp/cash/sqldelight/db/SqlDriver;", "name", "", "createSqlDriver", "schema", "Lapp/cash/sqldelight/db/SqlSchema;", "Lapp/cash/sqldelight/db/QueryResult$Value;", "", "encrypt", "", "deleteDatabase", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface SqlDriverFactory {

    /* JADX INFO: compiled from: SqlDriverFactory.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ SqlDriver createSqlDriver$default(SqlDriverFactory sqlDriverFactory, SqlSchema sqlSchema, boolean z2, String str, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createSqlDriver");
        }
        if ((i2 & 2) != 0) {
            z2 = true;
        }
        if ((i2 & 4) != 0) {
            str = SqlDriverFactoryKt.toDatabaseName(sqlSchema);
        }
        return sqlDriverFactory.createSqlDriver(sqlSchema, z2, str);
    }

    @Deprecated
    SqlDriver createSqlDriver(SqlSchema<QueryResult.Value<Unit>> schema, boolean encrypt, String name);

    void deleteDatabase(String name);

    SqlDriver getSqlDriver(String name);
}
