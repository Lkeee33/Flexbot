package com.amazon.rabbit.offlinesupportservice.storage;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes16.dex */
public final class InMemoryKeyProvider$$InjectAdapter extends Binding<InMemoryKeyProvider> implements Provider<InMemoryKeyProvider> {
    public InMemoryKeyProvider$$InjectAdapter() {
        super("com.amazon.rabbit.offlinesupportservice.storage.InMemoryKeyProvider", "members/com.amazon.rabbit.offlinesupportservice.storage.InMemoryKeyProvider", false, InMemoryKeyProvider.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public InMemoryKeyProvider get() {
        return new InMemoryKeyProvider();
    }
}
