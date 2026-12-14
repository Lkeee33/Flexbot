package com.amazon.kirchhoff.database;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import androidx.security.crypto.EncryptedSharedPreferences;
import androidx.security.crypto.MasterKeys;
import com.amazon.rabbit.android.auth.MAPAuthenticator$3$$ExternalSyntheticOutline0;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DatabaseKeyManager.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/kirchhoff/database/DatabaseKeyManager;", "", "<init>", "()V", "PREFS_FILE_NAME", "", "DB_KEY_ALIAS", "KEY_SIZE_BYTES", "", "getDatabaseEncryptionKey", "", "context", "Landroid/content/Context;", "Kirchhoff-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DatabaseKeyManager {
    private static final String DB_KEY_ALIAS = "database_encryption_key";
    public static final DatabaseKeyManager INSTANCE = new DatabaseKeyManager();
    private static final int KEY_SIZE_BYTES = 32;
    private static final String PREFS_FILE_NAME = "kirchhoff_secure_prefs";

    private DatabaseKeyManager() {
    }

    public final byte[] getDatabaseEncryptionKey(Context context) throws GeneralSecurityException, IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        String orCreate = MasterKeys.getOrCreate(MasterKeys.AES256_GCM_SPEC);
        Intrinsics.checkNotNullExpressionValue(orCreate, "getOrCreate(...)");
        SharedPreferences sharedPreferencesCreate = EncryptedSharedPreferences.create(PREFS_FILE_NAME, orCreate, context, EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV, EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM);
        Intrinsics.checkNotNullExpressionValue(sharedPreferencesCreate, "create(...)");
        String string = sharedPreferencesCreate.getString(DB_KEY_ALIAS, null);
        if (string != null) {
            byte[] bArrDecode = Base64.decode(string, 0);
            Intrinsics.checkNotNull(bArrDecode);
            return bArrDecode;
        }
        byte[] bArr = new byte[32];
        new SecureRandom().nextBytes(bArr);
        MAPAuthenticator$3$$ExternalSyntheticOutline0.m(sharedPreferencesCreate, DB_KEY_ALIAS, Base64.encodeToString(bArr, 0));
        return bArr;
    }
}
