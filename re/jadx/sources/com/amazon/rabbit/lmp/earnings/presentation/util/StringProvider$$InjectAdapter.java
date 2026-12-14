package com.amazon.rabbit.lmp.earnings.presentation.util;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes16.dex */
public final class StringProvider$$InjectAdapter extends Binding<StringProvider> implements Provider<StringProvider> {
    private Binding<Context> applicationContext;

    public StringProvider$$InjectAdapter() {
        super("com.amazon.rabbit.lmp.earnings.presentation.util.StringProvider", "members/com.amazon.rabbit.lmp.earnings.presentation.util.StringProvider", true, StringProvider.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.applicationContext = linker.requestBinding("android.content.Context", StringProvider.class, StringProvider$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public StringProvider get() {
        return new StringProvider(this.applicationContext.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.applicationContext);
    }
}
