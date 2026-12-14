package com.amazon.rabbit.android.accessinformation.oneclickexit;

import com.amazon.rabbit.android.accessinformation.api.oneclickexit.AccessOneClickExitTimerStore;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes27.dex */
public final class GetOneClickExitInfoForStopSummaryUseCaseImpl$$InjectAdapter extends Binding<GetOneClickExitInfoForStopSummaryUseCaseImpl> implements Provider<GetOneClickExitInfoForStopSummaryUseCaseImpl> {
    private Binding<AccessOneClickExitTimerStore> accessOneClickExitTimerStore;

    public GetOneClickExitInfoForStopSummaryUseCaseImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.accessinformation.oneclickexit.GetOneClickExitInfoForStopSummaryUseCaseImpl", "members/com.amazon.rabbit.android.accessinformation.oneclickexit.GetOneClickExitInfoForStopSummaryUseCaseImpl", false, GetOneClickExitInfoForStopSummaryUseCaseImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.accessOneClickExitTimerStore = linker.requestBinding("com.amazon.rabbit.android.accessinformation.api.oneclickexit.AccessOneClickExitTimerStore", GetOneClickExitInfoForStopSummaryUseCaseImpl.class, GetOneClickExitInfoForStopSummaryUseCaseImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public GetOneClickExitInfoForStopSummaryUseCaseImpl get() {
        return new GetOneClickExitInfoForStopSummaryUseCaseImpl(this.accessOneClickExitTimerStore.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.accessOneClickExitTimerStore);
    }
}
