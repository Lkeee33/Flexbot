package com.amazon.rabbit.android.minerva;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class JourneyMinervaConfig$$InjectAdapter extends Binding<JourneyMinervaConfig> implements Provider<JourneyMinervaConfig> {
    public JourneyMinervaConfig$$InjectAdapter() {
        super("com.amazon.rabbit.android.minerva.JourneyMinervaConfig", "members/com.amazon.rabbit.android.minerva.JourneyMinervaConfig", true, JourneyMinervaConfig.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public JourneyMinervaConfig get() {
        return new JourneyMinervaConfig();
    }
}
