package com.amazon.rabbit.android.texttranslation.gating;

import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes12.dex */
public final class TranslationHintsMetricsGate$$InjectAdapter extends Binding<TranslationHintsMetricsGate> implements Provider<TranslationHintsMetricsGate> {
    private Binding<WeblabManager> weblabManager;

    public TranslationHintsMetricsGate$$InjectAdapter() {
        super("com.amazon.rabbit.android.texttranslation.gating.TranslationHintsMetricsGate", "members/com.amazon.rabbit.android.texttranslation.gating.TranslationHintsMetricsGate", false, TranslationHintsMetricsGate.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.weblabManager = linker.requestBinding("com.amazon.rabbit.android.business.weblabs.WeblabManager", TranslationHintsMetricsGate.class, TranslationHintsMetricsGate$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public TranslationHintsMetricsGate get() {
        return new TranslationHintsMetricsGate(this.weblabManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.weblabManager);
    }
}
