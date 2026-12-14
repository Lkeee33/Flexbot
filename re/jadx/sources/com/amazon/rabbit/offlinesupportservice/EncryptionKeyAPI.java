package com.amazon.rabbit.offlinesupportservice;

import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;

/* JADX INFO: loaded from: classes16.dex */
public interface EncryptionKeyAPI extends RabbitPreferences {

    public enum RetrievalStrategy {
        ANDROID_KEYSTORE
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    default void clear() {
        reset();
    }

    String getKey();

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    default Scope getScope() {
        return Scope.TRANSPORTER;
    }

    RetrievalStrategy getStrategy();

    void initialize();

    boolean isBackupStorageKeyValid(String str);

    boolean isKeyAvailable();

    boolean refreshKey();

    void reset();

    boolean updateBackupStorageKey(String str);
}
