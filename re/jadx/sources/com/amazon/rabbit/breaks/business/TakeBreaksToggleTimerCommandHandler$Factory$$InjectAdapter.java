package com.amazon.rabbit.breaks.business;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes26.dex */
public final class TakeBreaksToggleTimerCommandHandler$Factory$$InjectAdapter extends Binding<TakeBreaksToggleTimerCommandHandler.Factory> implements Provider<TakeBreaksToggleTimerCommandHandler.Factory> {
    public TakeBreaksToggleTimerCommandHandler$Factory$$InjectAdapter() {
        super("com.amazon.rabbit.breaks.business.TakeBreaksToggleTimerCommandHandler$Factory", "members/com.amazon.rabbit.breaks.business.TakeBreaksToggleTimerCommandHandler$Factory", false, TakeBreaksToggleTimerCommandHandler.Factory.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public TakeBreaksToggleTimerCommandHandler.Factory get() {
        return new TakeBreaksToggleTimerCommandHandler.Factory();
    }
}
