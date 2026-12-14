package com.amazon.accesspointdxcore.modules.odin.packagemanager.impl;

import com.amazon.accesspointdxcore.modules.odin.utils.LoggerUtil;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes22.dex */
public final class PackageManagerHelper$$InjectAdapter extends Binding<PackageManagerHelper> implements Provider<PackageManagerHelper> {
    private Binding<LoggerUtil> loggerUtil;

    public PackageManagerHelper$$InjectAdapter() {
        super("com.amazon.accesspointdxcore.modules.odin.packagemanager.impl.PackageManagerHelper", "members/com.amazon.accesspointdxcore.modules.odin.packagemanager.impl.PackageManagerHelper", true, PackageManagerHelper.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.loggerUtil = linker.requestBinding("com.amazon.accesspointdxcore.modules.odin.utils.LoggerUtil", PackageManagerHelper.class, PackageManagerHelper$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public PackageManagerHelper get() {
        return new PackageManagerHelper(this.loggerUtil.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.loggerUtil);
    }
}
