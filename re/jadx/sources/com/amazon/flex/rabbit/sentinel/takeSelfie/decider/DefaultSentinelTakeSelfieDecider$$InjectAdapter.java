package com.amazon.flex.rabbit.sentinel.takeSelfie.decider;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes23.dex */
public final class DefaultSentinelTakeSelfieDecider$$InjectAdapter extends Binding<DefaultSentinelTakeSelfieDecider> implements Provider<DefaultSentinelTakeSelfieDecider> {
    public DefaultSentinelTakeSelfieDecider$$InjectAdapter() {
        super("com.amazon.flex.rabbit.sentinel.takeSelfie.decider.DefaultSentinelTakeSelfieDecider", "members/com.amazon.flex.rabbit.sentinel.takeSelfie.decider.DefaultSentinelTakeSelfieDecider", true, DefaultSentinelTakeSelfieDecider.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public DefaultSentinelTakeSelfieDecider get() {
        return new DefaultSentinelTakeSelfieDecider();
    }
}
