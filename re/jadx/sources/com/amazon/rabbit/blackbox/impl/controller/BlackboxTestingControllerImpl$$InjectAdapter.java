package com.amazon.rabbit.blackbox.impl.controller;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes14.dex */
public final class BlackboxTestingControllerImpl$$InjectAdapter extends Binding<BlackboxTestingControllerImpl> implements Provider<BlackboxTestingControllerImpl> {
    public BlackboxTestingControllerImpl$$InjectAdapter() {
        super("com.amazon.rabbit.blackbox.impl.controller.BlackboxTestingControllerImpl", "members/com.amazon.rabbit.blackbox.impl.controller.BlackboxTestingControllerImpl", true, BlackboxTestingControllerImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public BlackboxTestingControllerImpl get() {
        return new BlackboxTestingControllerImpl();
    }
}
