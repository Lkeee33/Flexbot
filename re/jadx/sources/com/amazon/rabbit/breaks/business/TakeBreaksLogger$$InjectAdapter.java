package com.amazon.rabbit.breaks.business;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes26.dex */
public final class TakeBreaksLogger$$InjectAdapter extends Binding<TakeBreaksLogger> implements Provider<TakeBreaksLogger> {
    public TakeBreaksLogger$$InjectAdapter() {
        super("com.amazon.rabbit.breaks.business.TakeBreaksLogger", "members/com.amazon.rabbit.breaks.business.TakeBreaksLogger", false, TakeBreaksLogger.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public TakeBreaksLogger get() {
        return new TakeBreaksLogger();
    }
}
