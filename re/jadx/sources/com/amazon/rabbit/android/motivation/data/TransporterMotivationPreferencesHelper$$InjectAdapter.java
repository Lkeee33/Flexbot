package com.amazon.rabbit.android.motivation.data;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class TransporterMotivationPreferencesHelper$$InjectAdapter extends Binding<TransporterMotivationPreferencesHelper> implements Provider<TransporterMotivationPreferencesHelper> {
    private Binding<Context> context;

    public TransporterMotivationPreferencesHelper$$InjectAdapter() {
        super("com.amazon.rabbit.android.motivation.data.TransporterMotivationPreferencesHelper", "members/com.amazon.rabbit.android.motivation.data.TransporterMotivationPreferencesHelper", false, TransporterMotivationPreferencesHelper.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", TransporterMotivationPreferencesHelper.class, TransporterMotivationPreferencesHelper$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public TransporterMotivationPreferencesHelper get() {
        return new TransporterMotivationPreferencesHelper(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
