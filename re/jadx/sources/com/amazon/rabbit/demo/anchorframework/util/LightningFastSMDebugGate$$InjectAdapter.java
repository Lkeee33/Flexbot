package com.amazon.rabbit.demo.anchorframework.util;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes26.dex */
public final class LightningFastSMDebugGate$$InjectAdapter extends Binding<LightningFastSMDebugGate> implements Provider<LightningFastSMDebugGate> {
    public LightningFastSMDebugGate$$InjectAdapter() {
        super("com.amazon.rabbit.demo.anchorframework.util.LightningFastSMDebugGate", "members/com.amazon.rabbit.demo.anchorframework.util.LightningFastSMDebugGate", true, LightningFastSMDebugGate.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public LightningFastSMDebugGate get() {
        return new LightningFastSMDebugGate();
    }
}
