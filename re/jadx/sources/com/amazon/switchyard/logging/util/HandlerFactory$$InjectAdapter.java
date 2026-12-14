package com.amazon.switchyard.logging.util;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes18.dex */
public final class HandlerFactory$$InjectAdapter extends Binding<HandlerFactory> implements Provider<HandlerFactory> {
    public HandlerFactory$$InjectAdapter() {
        super("com.amazon.switchyard.logging.util.HandlerFactory", "members/com.amazon.switchyard.logging.util.HandlerFactory", false, HandlerFactory.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public HandlerFactory get() {
        return new HandlerFactory();
    }
}
