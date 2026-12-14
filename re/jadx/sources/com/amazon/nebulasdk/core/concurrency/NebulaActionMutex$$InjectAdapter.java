package com.amazon.nebulasdk.core.concurrency;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes26.dex */
public final class NebulaActionMutex$$InjectAdapter extends Binding<NebulaActionMutex> implements Provider<NebulaActionMutex> {
    public NebulaActionMutex$$InjectAdapter() {
        super("com.amazon.nebulasdk.core.concurrency.NebulaActionMutex", "members/com.amazon.nebulasdk.core.concurrency.NebulaActionMutex", true, NebulaActionMutex.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public NebulaActionMutex get() {
        return new NebulaActionMutex();
    }
}
