package com.amazon.rabbit.android.data.database;

import android.content.Context;
import com.amazon.rabbit.android.data.dao.DaoEncryptionManager;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractEncryptedDatabase extends AbstractDatabase {
    @Deprecated
    public AbstractEncryptedDatabase(Context context, int i2, String str, DaoEncryptionManager daoEncryptionManager) {
        this(context, "", i2, str, daoEncryptionManager);
    }

    public AbstractEncryptedDatabase(Context context, String str, int i2, String str2, DaoEncryptionManager daoEncryptionManager) {
        super(context, str, new RabbitEncryptedDatabaseOpener(context, i2, str2, daoEncryptionManager, null));
    }
}
