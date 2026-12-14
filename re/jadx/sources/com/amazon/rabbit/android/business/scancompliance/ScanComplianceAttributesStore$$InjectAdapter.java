package com.amazon.rabbit.android.business.scancompliance;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class ScanComplianceAttributesStore$$InjectAdapter extends Binding<ScanComplianceAttributesStore> implements Provider<ScanComplianceAttributesStore> {
    private Binding<Context> context;

    public ScanComplianceAttributesStore$$InjectAdapter() {
        super("com.amazon.rabbit.android.business.scancompliance.ScanComplianceAttributesStore", "members/com.amazon.rabbit.android.business.scancompliance.ScanComplianceAttributesStore", true, ScanComplianceAttributesStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", ScanComplianceAttributesStore.class, ScanComplianceAttributesStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ScanComplianceAttributesStore get() {
        return new ScanComplianceAttributesStore(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
