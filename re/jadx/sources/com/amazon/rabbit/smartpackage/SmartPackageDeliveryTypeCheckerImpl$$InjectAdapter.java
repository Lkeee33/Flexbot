package com.amazon.rabbit.smartpackage;

import com.amazon.rabbit.smartpackage.api.AmzlProgramChecker;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes17.dex */
public final class SmartPackageDeliveryTypeCheckerImpl$$InjectAdapter extends Binding<SmartPackageDeliveryTypeCheckerImpl> implements Provider<SmartPackageDeliveryTypeCheckerImpl> {
    private Binding<AmzlProgramChecker> amzlProgramChecker;

    public SmartPackageDeliveryTypeCheckerImpl$$InjectAdapter() {
        super("com.amazon.rabbit.smartpackage.SmartPackageDeliveryTypeCheckerImpl", "members/com.amazon.rabbit.smartpackage.SmartPackageDeliveryTypeCheckerImpl", false, SmartPackageDeliveryTypeCheckerImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.amzlProgramChecker = linker.requestBinding("com.amazon.rabbit.smartpackage.api.AmzlProgramChecker", SmartPackageDeliveryTypeCheckerImpl.class, SmartPackageDeliveryTypeCheckerImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public SmartPackageDeliveryTypeCheckerImpl get() {
        return new SmartPackageDeliveryTypeCheckerImpl(this.amzlProgramChecker.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.amzlProgramChecker);
    }
}
