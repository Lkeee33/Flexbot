package com.amazon.flex.scheduling.offers.reserveoffers.presentation;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes23.dex */
public final class ValidationResponseAlertHandler$$InjectAdapter extends Binding<ValidationResponseAlertHandler> implements Provider<ValidationResponseAlertHandler> {
    public ValidationResponseAlertHandler$$InjectAdapter() {
        super("com.amazon.flex.scheduling.offers.reserveoffers.presentation.ValidationResponseAlertHandler", "members/com.amazon.flex.scheduling.offers.reserveoffers.presentation.ValidationResponseAlertHandler", false, ValidationResponseAlertHandler.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ValidationResponseAlertHandler get() {
        return new ValidationResponseAlertHandler();
    }
}
