package com.amazon.rabbit.android.bunny;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class RabbitTravelActivityStateListenerImpl$$InjectAdapter extends Binding<RabbitTravelActivityStateListenerImpl> implements Provider<RabbitTravelActivityStateListenerImpl> {
    public RabbitTravelActivityStateListenerImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.bunny.RabbitTravelActivityStateListenerImpl", "members/com.amazon.rabbit.android.bunny.RabbitTravelActivityStateListenerImpl", true, RabbitTravelActivityStateListenerImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public RabbitTravelActivityStateListenerImpl get() {
        return new RabbitTravelActivityStateListenerImpl();
    }
}
