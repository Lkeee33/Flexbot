package com.amazon.rabbit.android.presentation.view;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes27.dex */
public final class DestinationDetailsHelper$$InjectAdapter extends Binding<DestinationDetailsHelper> implements Provider<DestinationDetailsHelper> {
    private Binding<Context> context;

    public DestinationDetailsHelper$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.view.DestinationDetailsHelper", "members/com.amazon.rabbit.android.presentation.view.DestinationDetailsHelper", false, DestinationDetailsHelper.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", DestinationDetailsHelper.class, DestinationDetailsHelper$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public DestinationDetailsHelper get() {
        return new DestinationDetailsHelper(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
