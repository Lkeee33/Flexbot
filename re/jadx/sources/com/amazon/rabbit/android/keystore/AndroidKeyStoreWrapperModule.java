package com.amazon.rabbit.android.keystore;

import com.amazon.rabbit.android.security.EncryptionKeyProvider;
import com.amazon.rabbit.offlinesupportservice.EncryptionKeyAPI;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes7.dex */
@Module(complete = false, library = true)
public class AndroidKeyStoreWrapperModule {
    @Provides
    @Singleton
    public EncryptionKeyAPI provideEncryptionKeyAPI(AndroidKeyStoreKeyProvider androidKeyStoreKeyProvider) {
        return androidKeyStoreKeyProvider;
    }

    @Provides
    @Singleton
    public EncryptionKeyProvider provideEncryptionKeyProvider(SecretKeyProviderV23 secretKeyProviderV23) {
        return secretKeyProviderV23;
    }

    @Provides
    @Singleton
    public SecretKeyProvider provideSecretKeyProvider(SecretKeyProviderV23 secretKeyProviderV23) {
        return secretKeyProviderV23;
    }
}
