package com.amazon.rabbit.android.business.stopdetail;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class AccessPointDetailHelper$$InjectAdapter extends Binding<AccessPointDetailHelper> implements Provider<AccessPointDetailHelper> {
    private Binding<Context> context;

    public AccessPointDetailHelper$$InjectAdapter() {
        super("com.amazon.rabbit.android.business.stopdetail.AccessPointDetailHelper", "members/com.amazon.rabbit.android.business.stopdetail.AccessPointDetailHelper", false, AccessPointDetailHelper.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", AccessPointDetailHelper.class, AccessPointDetailHelper$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public AccessPointDetailHelper get() {
        return new AccessPointDetailHelper(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
