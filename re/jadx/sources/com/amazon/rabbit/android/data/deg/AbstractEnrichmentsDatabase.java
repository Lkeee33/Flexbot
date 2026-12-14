package com.amazon.rabbit.android.data.deg;

import android.content.Context;
import com.amazon.rabbit.android.data.dao.DaoEncryptionManager;
import com.amazon.rabbit.android.data.database.AbstractEncryptedDatabase;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AbstractEnrichmentsDatabase.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/data/deg/AbstractEnrichmentsDatabase;", "Lcom/amazon/rabbit/android/data/database/AbstractEncryptedDatabase;", "context", "Landroid/content/Context;", "schemaAsset", "", "version", "", "databaseName", "daoEncryptionManager", "Lcom/amazon/rabbit/android/data/dao/DaoEncryptionManager;", "<init>", "(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;Lcom/amazon/rabbit/android/data/dao/DaoEncryptionManager;)V", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AbstractEnrichmentsDatabase extends AbstractEncryptedDatabase {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractEnrichmentsDatabase(Context context, String schemaAsset, int i2, String databaseName, DaoEncryptionManager daoEncryptionManager) {
        super(context, schemaAsset, i2, databaseName, daoEncryptionManager);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schemaAsset, "schemaAsset");
        Intrinsics.checkNotNullParameter(databaseName, "databaseName");
        Intrinsics.checkNotNullParameter(daoEncryptionManager, "daoEncryptionManager");
    }
}
