package com.amazon.rabbit.android.business.tasks.uploadPhoneNumber;

import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class UploadPhoneNumberRunnableFactory$$InjectAdapter extends Binding<UploadPhoneNumberRunnableFactory> implements Provider<UploadPhoneNumberRunnableFactory> {
    private Binding<Provider<UploadPhoneNumberRequestExecutor>> uploadPhoneNumberRequestExecutorProvider;

    public UploadPhoneNumberRunnableFactory$$InjectAdapter() {
        super("com.amazon.rabbit.android.business.tasks.uploadPhoneNumber.UploadPhoneNumberRunnableFactory", "members/com.amazon.rabbit.android.business.tasks.uploadPhoneNumber.UploadPhoneNumberRunnableFactory", false, UploadPhoneNumberRunnableFactory.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.uploadPhoneNumberRequestExecutorProvider = linker.requestBinding("javax.inject.Provider<com.amazon.rabbit.android.business.tasks.uploadPhoneNumber.UploadPhoneNumberRequestExecutor>", UploadPhoneNumberRunnableFactory.class, UploadPhoneNumberRunnableFactory$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public UploadPhoneNumberRunnableFactory get() {
        return new UploadPhoneNumberRunnableFactory(this.uploadPhoneNumberRequestExecutorProvider.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.uploadPhoneNumberRequestExecutorProvider);
    }
}
