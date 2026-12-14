package com.amazon.rabbit.unifiedpickups;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes17.dex */
public final class GenericLabelDataStore$$InjectAdapter extends Binding<GenericLabelDataStore> implements Provider<GenericLabelDataStore> {
    private Binding<Context> context;

    public GenericLabelDataStore$$InjectAdapter() {
        super("com.amazon.rabbit.unifiedpickups.GenericLabelDataStore", "members/com.amazon.rabbit.unifiedpickups.GenericLabelDataStore", false, GenericLabelDataStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", GenericLabelDataStore.class, GenericLabelDataStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public GenericLabelDataStore get() {
        return new GenericLabelDataStore(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
