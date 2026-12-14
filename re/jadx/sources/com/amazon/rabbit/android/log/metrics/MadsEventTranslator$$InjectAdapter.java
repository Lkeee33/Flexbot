package com.amazon.rabbit.android.log.metrics;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class MadsEventTranslator$$InjectAdapter extends Binding<MadsEventTranslator> implements Provider<MadsEventTranslator> {
    public MadsEventTranslator$$InjectAdapter() {
        super("com.amazon.rabbit.android.log.metrics.MadsEventTranslator", "members/com.amazon.rabbit.android.log.metrics.MadsEventTranslator", true, MadsEventTranslator.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public MadsEventTranslator get() {
        return new MadsEventTranslator();
    }
}
