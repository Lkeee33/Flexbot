package com.amazon.rabbit.android.business.tasks.uploadPhoneNumber;

import javax.inject.Inject;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class UploadPhoneNumberRunnableFactory {
    private final Provider<UploadPhoneNumberRequestExecutor> uploadPhoneNumberRequestExecutorProvider;

    @Inject
    public UploadPhoneNumberRunnableFactory(Provider<UploadPhoneNumberRequestExecutor> provider) {
        this.uploadPhoneNumberRequestExecutorProvider = provider;
    }

    public UploadPhoneNumberRunnable create(String str, UploadPhoneNumberRequestCallback uploadPhoneNumberRequestCallback) {
        return new UploadPhoneNumberRunnable(this.uploadPhoneNumberRequestExecutorProvider.get(), str, uploadPhoneNumberRequestCallback);
    }
}
