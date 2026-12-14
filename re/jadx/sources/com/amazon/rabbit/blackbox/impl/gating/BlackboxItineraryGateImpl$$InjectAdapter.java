package com.amazon.rabbit.blackbox.impl.gating;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes14.dex */
public final class BlackboxItineraryGateImpl$$InjectAdapter extends Binding<BlackboxItineraryGateImpl> implements Provider<BlackboxItineraryGateImpl> {
    public BlackboxItineraryGateImpl$$InjectAdapter() {
        super("com.amazon.rabbit.blackbox.impl.gating.BlackboxItineraryGateImpl", "members/com.amazon.rabbit.blackbox.impl.gating.BlackboxItineraryGateImpl", true, BlackboxItineraryGateImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public BlackboxItineraryGateImpl get() {
        return new BlackboxItineraryGateImpl();
    }
}
