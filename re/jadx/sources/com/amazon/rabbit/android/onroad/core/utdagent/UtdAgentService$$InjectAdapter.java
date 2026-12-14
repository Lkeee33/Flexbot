package com.amazon.rabbit.android.onroad.core.utdagent;

import com.amazon.rabbit.android.business.gating.OlsenUtdGate;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class UtdAgentService$$InjectAdapter extends Binding<UtdAgentService> implements Provider<UtdAgentService> {
    private Binding<OlsenUtdGate> gate;
    private Binding<UTDAgentRecordDao> recordDao;

    public UtdAgentService$$InjectAdapter() {
        super("com.amazon.rabbit.android.onroad.core.utdagent.UtdAgentService", "members/com.amazon.rabbit.android.onroad.core.utdagent.UtdAgentService", true, UtdAgentService.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.recordDao = linker.requestBinding("com.amazon.rabbit.android.onroad.core.utdagent.UTDAgentRecordDao", UtdAgentService.class, UtdAgentService$$InjectAdapter.class.getClassLoader());
        this.gate = linker.requestBinding("com.amazon.rabbit.android.business.gating.OlsenUtdGate", UtdAgentService.class, UtdAgentService$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public UtdAgentService get() {
        return new UtdAgentService(this.recordDao.get(), this.gate.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.recordDao);
        set.add(this.gate);
    }
}
