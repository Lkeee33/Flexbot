package com.amazon.rabbit.android.data.feedback;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class BusinessHoursStore$$InjectAdapter extends Binding<BusinessHoursStore> implements Provider<BusinessHoursStore> {
    private Binding<Context> context;

    public BusinessHoursStore$$InjectAdapter() {
        super("com.amazon.rabbit.android.data.feedback.BusinessHoursStore", "members/com.amazon.rabbit.android.data.feedback.BusinessHoursStore", true, BusinessHoursStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", BusinessHoursStore.class, BusinessHoursStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public BusinessHoursStore get() {
        return new BusinessHoursStore(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
