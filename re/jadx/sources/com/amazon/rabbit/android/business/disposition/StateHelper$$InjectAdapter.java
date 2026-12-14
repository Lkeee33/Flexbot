package com.amazon.rabbit.android.business.disposition;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class StateHelper$$InjectAdapter extends Binding<StateHelper> implements Provider<StateHelper> {
    public StateHelper$$InjectAdapter() {
        super("com.amazon.rabbit.android.business.disposition.StateHelper", "members/com.amazon.rabbit.android.business.disposition.StateHelper", true, StateHelper.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public StateHelper get() {
        return new StateHelper();
    }
}
