package com.amazon.accesspointdxcore.modules.odin.slotmanager.impl;

import com.amazon.accesspointdxcore.modules.odin.utils.LoggerUtil;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes22.dex */
public final class SlotManagerHelper$$InjectAdapter extends Binding<SlotManagerHelper> implements Provider<SlotManagerHelper> {
    private Binding<LoggerUtil> log;

    public SlotManagerHelper$$InjectAdapter() {
        super("com.amazon.accesspointdxcore.modules.odin.slotmanager.impl.SlotManagerHelper", "members/com.amazon.accesspointdxcore.modules.odin.slotmanager.impl.SlotManagerHelper", true, SlotManagerHelper.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.log = linker.requestBinding("com.amazon.accesspointdxcore.modules.odin.utils.LoggerUtil", SlotManagerHelper.class, SlotManagerHelper$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public SlotManagerHelper get() {
        return new SlotManagerHelper(this.log.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.log);
    }
}
