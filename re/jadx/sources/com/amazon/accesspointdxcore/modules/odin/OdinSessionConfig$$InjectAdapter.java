package com.amazon.accesspointdxcore.modules.odin;

import com.amazon.accesspointdxcore.modules.odin.utils.LoggerUtil;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes22.dex */
public final class OdinSessionConfig$$InjectAdapter extends Binding<OdinSessionConfig> implements Provider<OdinSessionConfig> {
    private Binding<LoggerUtil> loggerUtil;

    public OdinSessionConfig$$InjectAdapter() {
        super("com.amazon.accesspointdxcore.modules.odin.OdinSessionConfig", "members/com.amazon.accesspointdxcore.modules.odin.OdinSessionConfig", true, OdinSessionConfig.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.loggerUtil = linker.requestBinding("com.amazon.accesspointdxcore.modules.odin.utils.LoggerUtil", OdinSessionConfig.class, OdinSessionConfig$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public OdinSessionConfig get() {
        return new OdinSessionConfig(this.loggerUtil.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.loggerUtil);
    }
}
