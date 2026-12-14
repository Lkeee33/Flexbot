package com.amazon.rabbit.android.data.spoo;

import android.content.Context;
import com.amazon.rabbit.android.business.spoo.SpooIdVerificationHelper;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class SpooIdVerificationStore$$InjectAdapter extends Binding<SpooIdVerificationStore> implements Provider<SpooIdVerificationStore> {
    private Binding<Context> context;
    private Binding<SpooIdVerificationHelper> spooIdVerificationHelper;

    public SpooIdVerificationStore$$InjectAdapter() {
        super("com.amazon.rabbit.android.data.spoo.SpooIdVerificationStore", "members/com.amazon.rabbit.android.data.spoo.SpooIdVerificationStore", true, SpooIdVerificationStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", SpooIdVerificationStore.class, SpooIdVerificationStore$$InjectAdapter.class.getClassLoader());
        this.spooIdVerificationHelper = linker.requestBinding("com.amazon.rabbit.android.business.spoo.SpooIdVerificationHelper", SpooIdVerificationStore.class, SpooIdVerificationStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public SpooIdVerificationStore get() {
        return new SpooIdVerificationStore(this.context.get(), this.spooIdVerificationHelper.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
        set.add(this.spooIdVerificationHelper);
    }
}
