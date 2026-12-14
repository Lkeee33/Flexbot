package com.amazon.rabbit.doorstepservices.business.exchange;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes15.dex */
public final class ExchangeVerificationStatusStore$$InjectAdapter extends Binding<ExchangeVerificationStatusStore> implements Provider<ExchangeVerificationStatusStore> {
    private Binding<Context> context;

    public ExchangeVerificationStatusStore$$InjectAdapter() {
        super("com.amazon.rabbit.doorstepservices.business.exchange.ExchangeVerificationStatusStore", "members/com.amazon.rabbit.doorstepservices.business.exchange.ExchangeVerificationStatusStore", true, ExchangeVerificationStatusStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", ExchangeVerificationStatusStore.class, ExchangeVerificationStatusStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ExchangeVerificationStatusStore get() {
        return new ExchangeVerificationStatusStore(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
