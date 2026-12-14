package com.amazon.rabbit.android.payments.crypto;

import dagger.MembersInjector;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class HashValidatorFactory$$InjectAdapter extends Binding<HashValidatorFactory> implements Provider<HashValidatorFactory>, MembersInjector<HashValidatorFactory> {
    private Binding<BCryptHashValidator> bCryptValidator;

    public HashValidatorFactory$$InjectAdapter() {
        super("com.amazon.rabbit.android.payments.crypto.HashValidatorFactory", "members/com.amazon.rabbit.android.payments.crypto.HashValidatorFactory", true, HashValidatorFactory.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.bCryptValidator = linker.requestBinding("com.amazon.rabbit.android.payments.crypto.BCryptHashValidator", HashValidatorFactory.class, HashValidatorFactory$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public HashValidatorFactory get() {
        HashValidatorFactory hashValidatorFactory = new HashValidatorFactory();
        injectMembers(hashValidatorFactory);
        return hashValidatorFactory;
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set2.add(this.bCryptValidator);
    }

    @Override // dagger.internal.Binding, dagger.MembersInjector
    public void injectMembers(HashValidatorFactory hashValidatorFactory) {
        hashValidatorFactory.bCryptValidator = this.bCryptValidator.get();
    }
}
