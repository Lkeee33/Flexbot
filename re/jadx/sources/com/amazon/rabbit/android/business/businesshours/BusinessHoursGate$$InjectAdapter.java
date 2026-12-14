package com.amazon.rabbit.android.business.businesshours;

import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class BusinessHoursGate$$InjectAdapter extends Binding<BusinessHoursGate> implements Provider<BusinessHoursGate> {
    private Binding<WeblabManager> weblabManager;

    public BusinessHoursGate$$InjectAdapter() {
        super("com.amazon.rabbit.android.business.businesshours.BusinessHoursGate", "members/com.amazon.rabbit.android.business.businesshours.BusinessHoursGate", false, BusinessHoursGate.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.weblabManager = linker.requestBinding("com.amazon.rabbit.android.business.weblabs.WeblabManager", BusinessHoursGate.class, BusinessHoursGate$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public BusinessHoursGate get() {
        return new BusinessHoursGate(this.weblabManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.weblabManager);
    }
}
