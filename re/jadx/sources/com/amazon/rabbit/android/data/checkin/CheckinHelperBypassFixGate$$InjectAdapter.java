package com.amazon.rabbit.android.data.checkin;

import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class CheckinHelperBypassFixGate$$InjectAdapter extends Binding<CheckinHelperBypassFixGate> implements Provider<CheckinHelperBypassFixGate> {
    private Binding<WeblabManager> weblabManager;

    public CheckinHelperBypassFixGate$$InjectAdapter() {
        super("com.amazon.rabbit.android.data.checkin.CheckinHelperBypassFixGate", "members/com.amazon.rabbit.android.data.checkin.CheckinHelperBypassFixGate", false, CheckinHelperBypassFixGate.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.weblabManager = linker.requestBinding("com.amazon.rabbit.android.business.weblabs.WeblabManager", CheckinHelperBypassFixGate.class, CheckinHelperBypassFixGate$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public CheckinHelperBypassFixGate get() {
        return new CheckinHelperBypassFixGate(this.weblabManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.weblabManager);
    }
}
