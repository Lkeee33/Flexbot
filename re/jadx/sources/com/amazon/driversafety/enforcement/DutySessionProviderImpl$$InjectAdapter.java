package com.amazon.driversafety.enforcement;

import com.amazon.rabbit.android.data.manager.ReactiveSessionRepository;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes23.dex */
public final class DutySessionProviderImpl$$InjectAdapter extends Binding<DutySessionProviderImpl> implements Provider<DutySessionProviderImpl> {
    private Binding<ReactiveSessionRepository> sessionRepository;

    public DutySessionProviderImpl$$InjectAdapter() {
        super("com.amazon.driversafety.enforcement.DutySessionProviderImpl", "members/com.amazon.driversafety.enforcement.DutySessionProviderImpl", true, DutySessionProviderImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.sessionRepository = linker.requestBinding("com.amazon.rabbit.android.data.manager.ReactiveSessionRepository", DutySessionProviderImpl.class, DutySessionProviderImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public DutySessionProviderImpl get() {
        return new DutySessionProviderImpl(this.sessionRepository.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.sessionRepository);
    }
}
