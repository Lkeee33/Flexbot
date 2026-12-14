package com.amazon.rabbit.blackbox.impl;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes14.dex */
public final class ToastFeedbackProvider$$InjectAdapter extends Binding<ToastFeedbackProvider> implements Provider<ToastFeedbackProvider> {
    public ToastFeedbackProvider$$InjectAdapter() {
        super("com.amazon.rabbit.blackbox.impl.ToastFeedbackProvider", "members/com.amazon.rabbit.blackbox.impl.ToastFeedbackProvider", true, ToastFeedbackProvider.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ToastFeedbackProvider get() {
        return new ToastFeedbackProvider();
    }
}
