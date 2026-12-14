package com.amazon.rabbit.android.data.guidance;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class GuidanceDocumentStatusStore$$InjectAdapter extends Binding<GuidanceDocumentStatusStore> implements Provider<GuidanceDocumentStatusStore> {
    private Binding<Context> context;

    public GuidanceDocumentStatusStore$$InjectAdapter() {
        super("com.amazon.rabbit.android.data.guidance.GuidanceDocumentStatusStore", "members/com.amazon.rabbit.android.data.guidance.GuidanceDocumentStatusStore", true, GuidanceDocumentStatusStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", GuidanceDocumentStatusStore.class, GuidanceDocumentStatusStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public GuidanceDocumentStatusStore get() {
        return new GuidanceDocumentStatusStore(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
