package com.amazon.identity.auth.device.storage;

import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import com.amazon.identity.auth.device.hc;
import com.amazon.identity.auth.device.l5;
import com.amazon.identity.auth.device.o7;
import com.amazon.identity.auth.device.u6;
import com.amazon.identity.auth.device.y6;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class p implements u6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private y6 f2556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private l5 f2557b;

    public p(y6 y6Var, l5 l5Var) {
        this.f2556a = y6Var;
        this.f2557b = l5Var;
    }

    @Override // com.amazon.identity.auth.device.u6
    public final void a(SQLiteDatabase sQLiteDatabase) {
        String strD = this.f2556a.d("com.amazon.identity.auth.device.storage.LocalOnlySQLDB.encrypt.key");
        if (strD == null) {
            o7.c("LocalDataStorageV2DatabaseV2ToV3UpgradeHelper", "Cannot get the encryption key from SP. Retrieving key from DB", "LocalDataStorageV2DBV2ToV3Upgrade:EncryptionKeyNotInSP");
            strD = n.b(sQLiteDatabase);
            if (strD == null) {
                o7.a("LocalDataStorageV2DatabaseV2ToV3UpgradeHelper", "Cannot get the encryption key from DB or SP", "LocalDataStorageV2DBV2ToV3Upgrade:EncryptionKeyUnavailable");
                throw new IllegalStateException("Cannot get the encryption key from DB or SP");
            }
        }
        this.f2556a.e("com.amazon.identity.auth.device.storage.LocalOnlySQLDB.encrypt.key");
        try {
            if (n.b(sQLiteDatabase, this.f2557b.b(hc.b(strD)))) {
                o7.b("LocalDataStorageV2DatabaseV2ToV3UpgradeHelper", "Successfully added encrypted encryption key into DB", "LocalDataStorageV2DBV2ToV3Upgrade:SuccessfulUpgrade");
            } else {
                o7.a("LocalDataStorageV2DatabaseV2ToV3UpgradeHelper", "Unable to set the encryption key in DB during upgrade", "LocalDataStorageV2DBV2ToV3Upgrade:UpgradeFailure:UnableToSetEncryptionKeyInDB");
            }
        } catch (Exception unused) {
            o7.a("LocalDataStorageV2DatabaseV2ToV3UpgradeHelper", "Unable to encrypt the encryption key during DB upgrade", String.format("%s:%s:%d", "LocalDataStorageV2DBV2ToV3Upgrade", "UnableToEncryptEncryptionKey", Integer.valueOf(Build.VERSION.SDK_INT)));
        }
    }
}
