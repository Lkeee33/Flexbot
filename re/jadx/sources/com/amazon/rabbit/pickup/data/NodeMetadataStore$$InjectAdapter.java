package com.amazon.rabbit.pickup.data;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes16.dex */
public final class NodeMetadataStore$$InjectAdapter extends Binding<NodeMetadataStore> implements Provider<NodeMetadataStore> {
    private Binding<Context> context;

    public NodeMetadataStore$$InjectAdapter() {
        super("com.amazon.rabbit.pickup.data.NodeMetadataStore", "members/com.amazon.rabbit.pickup.data.NodeMetadataStore", true, NodeMetadataStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", NodeMetadataStore.class, NodeMetadataStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public NodeMetadataStore get() {
        return new NodeMetadataStore(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
