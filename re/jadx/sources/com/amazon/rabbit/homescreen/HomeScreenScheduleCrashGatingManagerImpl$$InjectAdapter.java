package com.amazon.rabbit.homescreen;

import com.amazon.rabbit.gating.WeblabMinimumTreatmentValidator;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes15.dex */
public final class HomeScreenScheduleCrashGatingManagerImpl$$InjectAdapter extends Binding<HomeScreenScheduleCrashGatingManagerImpl> implements Provider<HomeScreenScheduleCrashGatingManagerImpl> {
    private Binding<WeblabMinimumTreatmentValidator> mWeblabMinimumTreatmentValidator;

    public HomeScreenScheduleCrashGatingManagerImpl$$InjectAdapter() {
        super("com.amazon.rabbit.homescreen.HomeScreenScheduleCrashGatingManagerImpl", "members/com.amazon.rabbit.homescreen.HomeScreenScheduleCrashGatingManagerImpl", false, HomeScreenScheduleCrashGatingManagerImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.mWeblabMinimumTreatmentValidator = linker.requestBinding("com.amazon.rabbit.gating.WeblabMinimumTreatmentValidator", HomeScreenScheduleCrashGatingManagerImpl.class, HomeScreenScheduleCrashGatingManagerImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public HomeScreenScheduleCrashGatingManagerImpl get() {
        return new HomeScreenScheduleCrashGatingManagerImpl(this.mWeblabMinimumTreatmentValidator.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.mWeblabMinimumTreatmentValidator);
    }
}
