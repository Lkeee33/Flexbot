package com.amazon.rabbit.android.lse;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class LSETimeProviderImpl$$InjectAdapter extends Binding<LSETimeProviderImpl> implements Provider<LSETimeProviderImpl> {
    public LSETimeProviderImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.lse.LSETimeProviderImpl", "members/com.amazon.rabbit.android.lse.LSETimeProviderImpl", false, LSETimeProviderImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public LSETimeProviderImpl get() {
        return new LSETimeProviderImpl();
    }
}
