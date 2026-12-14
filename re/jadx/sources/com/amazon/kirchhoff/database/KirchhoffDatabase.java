package com.amazon.kirchhoff.database;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KirchhoffDatabase.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0014\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\nH&J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/amazon/kirchhoff/database/KirchhoffDatabase;", "", "isTableEmpty", "", "tableName", "", "clearTable", "", "performMaintenance", "getTableSizeBytes", "", "setTableSizeLimit", "maxSizeBytes", "getTableSizeLimit", "getDatabaseEncryptionKey", "", "context", "Landroid/content/Context;", "Kirchhoff-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface KirchhoffDatabase {

    /* JADX INFO: compiled from: KirchhoffDatabase.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static byte[] getDatabaseEncryptionKey(KirchhoffDatabase kirchhoffDatabase, Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return KirchhoffDatabase.super.getDatabaseEncryptionKey(context);
        }
    }

    static /* synthetic */ void performMaintenance$default(KirchhoffDatabase kirchhoffDatabase, String str, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: performMaintenance");
        }
        if ((i2 & 1) != 0) {
            str = null;
        }
        kirchhoffDatabase.performMaintenance(str);
    }

    void clearTable(String tableName);

    default byte[] getDatabaseEncryptionKey(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return DatabaseKeyManager.INSTANCE.getDatabaseEncryptionKey(context);
    }

    long getTableSizeBytes(String tableName);

    long getTableSizeLimit(String tableName);

    boolean isTableEmpty(String tableName);

    void performMaintenance(String tableName);

    void setTableSizeLimit(String tableName, long maxSizeBytes);
}
