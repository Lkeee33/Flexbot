package app.cash.sqldelight.db;

/* JADX INFO: compiled from: SqlPreparedStatement.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface SqlPreparedStatement {
    void bindBoolean(int i2, Boolean bool);

    void bindBytes(byte[] bArr);

    void bindLong(int i2, Long l2);

    void bindString(int i2, String str);
}
