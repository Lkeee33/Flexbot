package com.amazon.rabbit.android.util;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes12.dex */
public final class StopsUtils$$InjectAdapter extends Binding<StopsUtils> implements Provider<StopsUtils> {
    private Binding<Context> context;

    public StopsUtils$$InjectAdapter() {
        super("com.amazon.rabbit.android.util.StopsUtils", "members/com.amazon.rabbit.android.util.StopsUtils", false, StopsUtils.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", StopsUtils.class, StopsUtils$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public StopsUtils get() {
        return new StopsUtils(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
