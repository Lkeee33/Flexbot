package app.cash.sqldelight.db;

/* JADX INFO: compiled from: SqlCursor.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface SqlCursor {
    Boolean getBoolean(int i2);

    byte[] getBytes();

    Long getLong(int i2);

    String getString(int i2);

    QueryResult.Value next();
}
