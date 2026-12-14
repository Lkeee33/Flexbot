package com.amazon.rabbit.android.stopdetail.weblab;

import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes11.dex */
public final class DetailDrawerLoadRetryGate$$InjectAdapter extends Binding<DetailDrawerLoadRetryGate> implements Provider<DetailDrawerLoadRetryGate> {
    private Binding<WeblabManager> weblabManager;

    public DetailDrawerLoadRetryGate$$InjectAdapter() {
        super("com.amazon.rabbit.android.stopdetail.weblab.DetailDrawerLoadRetryGate", "members/com.amazon.rabbit.android.stopdetail.weblab.DetailDrawerLoadRetryGate", false, DetailDrawerLoadRetryGate.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.weblabManager = linker.requestBinding("com.amazon.rabbit.android.business.weblabs.WeblabManager", DetailDrawerLoadRetryGate.class, DetailDrawerLoadRetryGate$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public DetailDrawerLoadRetryGate get() {
        return new DetailDrawerLoadRetryGate(this.weblabManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.weblabManager);
    }
}
