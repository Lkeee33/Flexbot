package com.amazon.rabbit.android.dvic.util;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class FirstTimeDialogStore$$InjectAdapter extends Binding<FirstTimeDialogStore> implements Provider<FirstTimeDialogStore> {
    private Binding<Context> context;

    public FirstTimeDialogStore$$InjectAdapter() {
        super("com.amazon.rabbit.android.dvic.util.FirstTimeDialogStore", "members/com.amazon.rabbit.android.dvic.util.FirstTimeDialogStore", true, FirstTimeDialogStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", FirstTimeDialogStore.class, FirstTimeDialogStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public FirstTimeDialogStore get() {
        return new FirstTimeDialogStore(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
