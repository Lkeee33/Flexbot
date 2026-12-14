package com.amazon.rabbit.android.machinelearning;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class ModelConfigLoader$$InjectAdapter extends Binding<ModelConfigLoader> implements Provider<ModelConfigLoader> {
    private Binding<Context> context;

    public ModelConfigLoader$$InjectAdapter() {
        super("com.amazon.rabbit.android.machinelearning.ModelConfigLoader", "members/com.amazon.rabbit.android.machinelearning.ModelConfigLoader", false, ModelConfigLoader.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", ModelConfigLoader.class, ModelConfigLoader$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ModelConfigLoader get() {
        return new ModelConfigLoader(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
