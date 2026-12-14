package com.amazon.rabbit.android;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes27.dex */
public final class MAPEnvironmentImpl$$InjectAdapter extends Binding<MAPEnvironmentImpl> implements Provider<MAPEnvironmentImpl> {
    public MAPEnvironmentImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.MAPEnvironmentImpl", "members/com.amazon.rabbit.android.MAPEnvironmentImpl", true, MAPEnvironmentImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public MAPEnvironmentImpl get() {
        return new MAPEnvironmentImpl();
    }
}
