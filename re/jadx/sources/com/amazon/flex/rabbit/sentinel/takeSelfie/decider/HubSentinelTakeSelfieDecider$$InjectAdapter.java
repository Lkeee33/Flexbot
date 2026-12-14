package com.amazon.flex.rabbit.sentinel.takeSelfie.decider;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes23.dex */
public final class HubSentinelTakeSelfieDecider$$InjectAdapter extends Binding<HubSentinelTakeSelfieDecider> implements Provider<HubSentinelTakeSelfieDecider> {
    public HubSentinelTakeSelfieDecider$$InjectAdapter() {
        super("com.amazon.flex.rabbit.sentinel.takeSelfie.decider.HubSentinelTakeSelfieDecider", "members/com.amazon.flex.rabbit.sentinel.takeSelfie.decider.HubSentinelTakeSelfieDecider", true, HubSentinelTakeSelfieDecider.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public HubSentinelTakeSelfieDecider get() {
        return new HubSentinelTakeSelfieDecider();
    }
}
