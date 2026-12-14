package com.amazon.rabbit.android.presentation.debug;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class DebugActivityLauncherImpl$$InjectAdapter extends Binding<DebugActivityLauncherImpl> implements Provider<DebugActivityLauncherImpl> {
    public DebugActivityLauncherImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.debug.DebugActivityLauncherImpl", "members/com.amazon.rabbit.android.presentation.debug.DebugActivityLauncherImpl", true, DebugActivityLauncherImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public DebugActivityLauncherImpl get() {
        return new DebugActivityLauncherImpl();
    }
}
