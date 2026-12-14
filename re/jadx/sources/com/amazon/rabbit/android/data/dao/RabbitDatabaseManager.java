package com.amazon.rabbit.android.data.dao;

import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.offlinesupportservice.EncryptionKeyAPI;

/* JADX INFO: loaded from: classes3.dex */
public class RabbitDatabaseManager {
    private static final String TAG = "RabbitDatabaseManager";
    private final EncryptedDatabase[] mDatabases;
    private final EncryptionKeyAPI mEncryptionKeyApi;

    public RabbitDatabaseManager(EncryptionKeyAPI encryptionKeyAPI, EncryptedDatabase... encryptedDatabaseArr) {
        this.mEncryptionKeyApi = encryptionKeyAPI;
        this.mDatabases = encryptedDatabaseArr;
    }

    private boolean hasKey() {
        String key = this.mEncryptionKeyApi.getKey();
        return (key == null || key.isEmpty()) ? false : true;
    }

    public boolean areAllEncryptedDatabasesEmpty() {
        try {
            if (!hasKey()) {
                RLog.e(TAG, "database key is not available");
                return false;
            }
            for (EncryptedDatabase encryptedDatabase : this.mDatabases) {
                if (!encryptedDatabase.isDatabaseEmpty()) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            RLog.e(TAG, "Error when checking isAllDatabasesEmpty.");
            return false;
        }
    }

    public void deleteAllData() {
        if (!hasKey()) {
            RLog.wtf(TAG, "Deleting data without encryption key");
            deleteDatabase();
            return;
        }
        for (EncryptedDatabase encryptedDatabase : this.mDatabases) {
            encryptedDatabase.deleteAllData();
            encryptedDatabase.vacuum();
        }
    }

    public void deleteDatabase() {
        for (EncryptedDatabase encryptedDatabase : this.mDatabases) {
            encryptedDatabase.deleteDatabase();
        }
    }
}
