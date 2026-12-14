package com.amazon.rabbit.android.presentation.unabletodeliver;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes27.dex */
public final class UnableToDeliverFlowLauncherImpl$$InjectAdapter extends Binding<UnableToDeliverFlowLauncherImpl> implements Provider<UnableToDeliverFlowLauncherImpl> {
    public UnableToDeliverFlowLauncherImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.unabletodeliver.UnableToDeliverFlowLauncherImpl", "members/com.amazon.rabbit.android.presentation.unabletodeliver.UnableToDeliverFlowLauncherImpl", false, UnableToDeliverFlowLauncherImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public UnableToDeliverFlowLauncherImpl get() {
        return new UnableToDeliverFlowLauncherImpl();
    }
}
