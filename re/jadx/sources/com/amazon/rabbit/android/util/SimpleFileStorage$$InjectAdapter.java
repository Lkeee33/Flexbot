package com.amazon.rabbit.android.util;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes12.dex */
public final class SimpleFileStorage$$InjectAdapter extends Binding<SimpleFileStorage> implements Provider<SimpleFileStorage> {
    private Binding<Context> mContext;

    public SimpleFileStorage$$InjectAdapter() {
        super("com.amazon.rabbit.android.util.SimpleFileStorage", "members/com.amazon.rabbit.android.util.SimpleFileStorage", true, SimpleFileStorage.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.mContext = linker.requestBinding("android.content.Context", SimpleFileStorage.class, SimpleFileStorage$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public SimpleFileStorage get() {
        return new SimpleFileStorage(this.mContext.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.mContext);
    }
}
