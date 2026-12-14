package com.amazon.rabbit.android.onroad.core.notes;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class DeliveryHintTranslationStore$$InjectAdapter extends Binding<DeliveryHintTranslationStore> implements Provider<DeliveryHintTranslationStore> {
    private Binding<Context> context;

    public DeliveryHintTranslationStore$$InjectAdapter() {
        super("com.amazon.rabbit.android.onroad.core.notes.DeliveryHintTranslationStore", "members/com.amazon.rabbit.android.onroad.core.notes.DeliveryHintTranslationStore", true, DeliveryHintTranslationStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", DeliveryHintTranslationStore.class, DeliveryHintTranslationStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public DeliveryHintTranslationStore get() {
        return new DeliveryHintTranslationStore(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
