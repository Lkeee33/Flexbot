package com.amazon.rabbit.android.business.stopdetail;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class RecipientDetailHelper$$InjectAdapter extends Binding<RecipientDetailHelper> implements Provider<RecipientDetailHelper> {
    private Binding<Context> context;

    public RecipientDetailHelper$$InjectAdapter() {
        super("com.amazon.rabbit.android.business.stopdetail.RecipientDetailHelper", "members/com.amazon.rabbit.android.business.stopdetail.RecipientDetailHelper", false, RecipientDetailHelper.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", RecipientDetailHelper.class, RecipientDetailHelper$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public RecipientDetailHelper get() {
        return new RecipientDetailHelper(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
