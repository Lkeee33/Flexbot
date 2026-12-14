package com.amazon.rabbit.android.securedelivery.utils;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes11.dex */
public final class SecureDeliverySharedPreferences$$InjectAdapter extends Binding<SecureDeliverySharedPreferences> implements Provider<SecureDeliverySharedPreferences> {
    private Binding<Context> context;

    public SecureDeliverySharedPreferences$$InjectAdapter() {
        super("com.amazon.rabbit.android.securedelivery.utils.SecureDeliverySharedPreferences", "members/com.amazon.rabbit.android.securedelivery.utils.SecureDeliverySharedPreferences", false, SecureDeliverySharedPreferences.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", SecureDeliverySharedPreferences.class, SecureDeliverySharedPreferences$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public SecureDeliverySharedPreferences get() {
        return new SecureDeliverySharedPreferences(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
