package com.amazon.rabbit.android.routingFeedback.utils;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes10.dex */
public final class Constants$$InjectAdapter extends Binding<Constants> implements Provider<Constants> {
    private Binding<Context> context;

    public Constants$$InjectAdapter() {
        super("com.amazon.rabbit.android.routingFeedback.utils.Constants", "members/com.amazon.rabbit.android.routingFeedback.utils.Constants", false, Constants.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", Constants.class, Constants$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public Constants get() {
        return new Constants(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
