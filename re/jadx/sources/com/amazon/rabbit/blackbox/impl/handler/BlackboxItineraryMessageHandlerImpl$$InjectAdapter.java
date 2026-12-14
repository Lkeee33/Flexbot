package com.amazon.rabbit.blackbox.impl.handler;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes14.dex */
public final class BlackboxItineraryMessageHandlerImpl$$InjectAdapter extends Binding<BlackboxItineraryMessageHandlerImpl> implements Provider<BlackboxItineraryMessageHandlerImpl> {
    public BlackboxItineraryMessageHandlerImpl$$InjectAdapter() {
        super("com.amazon.rabbit.blackbox.impl.handler.BlackboxItineraryMessageHandlerImpl", "members/com.amazon.rabbit.blackbox.impl.handler.BlackboxItineraryMessageHandlerImpl", true, BlackboxItineraryMessageHandlerImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public BlackboxItineraryMessageHandlerImpl get() {
        return new BlackboxItineraryMessageHandlerImpl();
    }
}
