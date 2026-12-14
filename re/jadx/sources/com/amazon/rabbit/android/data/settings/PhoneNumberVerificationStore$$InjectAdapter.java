package com.amazon.rabbit.android.data.settings;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PhoneNumberVerificationStore$$InjectAdapter extends Binding<PhoneNumberVerificationStore> implements Provider<PhoneNumberVerificationStore> {
    private Binding<Context> context;

    public PhoneNumberVerificationStore$$InjectAdapter() {
        super("com.amazon.rabbit.android.data.settings.PhoneNumberVerificationStore", "members/com.amazon.rabbit.android.data.settings.PhoneNumberVerificationStore", true, PhoneNumberVerificationStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", PhoneNumberVerificationStore.class, PhoneNumberVerificationStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public PhoneNumberVerificationStore get() {
        return new PhoneNumberVerificationStore(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
