package com.amazon.flex.rabbit.sentinel;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes23.dex */
public final class BitmapUtils$$InjectAdapter extends Binding<BitmapUtils> implements Provider<BitmapUtils> {
    private Binding<Context> context;

    public BitmapUtils$$InjectAdapter() {
        super("com.amazon.flex.rabbit.sentinel.BitmapUtils", "members/com.amazon.flex.rabbit.sentinel.BitmapUtils", true, BitmapUtils.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", BitmapUtils.class, BitmapUtils$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public BitmapUtils get() {
        return new BitmapUtils(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
