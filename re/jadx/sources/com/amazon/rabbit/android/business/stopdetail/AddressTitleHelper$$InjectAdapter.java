package com.amazon.rabbit.android.business.stopdetail;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class AddressTitleHelper$$InjectAdapter extends Binding<AddressTitleHelper> implements Provider<AddressTitleHelper> {
    private Binding<Context> context;

    public AddressTitleHelper$$InjectAdapter() {
        super("com.amazon.rabbit.android.business.stopdetail.AddressTitleHelper", "members/com.amazon.rabbit.android.business.stopdetail.AddressTitleHelper", false, AddressTitleHelper.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", AddressTitleHelper.class, AddressTitleHelper$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public AddressTitleHelper get() {
        return new AddressTitleHelper(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
