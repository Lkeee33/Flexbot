package app.cash.sqldelight.db;

import app.cash.sqldelight.db.QueryResult;
import kotlin.Unit;

/* JADX INFO: compiled from: SqlSchema.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface SqlSchema<T extends QueryResult<Unit>> {
    T create(SqlDriver sqlDriver);

    long getVersion();

    T migrate(SqlDriver sqlDriver, long j2, long j3, AfterVersion... afterVersionArr);
}
