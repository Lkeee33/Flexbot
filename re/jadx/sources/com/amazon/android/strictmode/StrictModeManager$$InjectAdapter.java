package com.amazon.android.strictmode;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class StrictModeManager$$InjectAdapter extends Binding<StrictModeManager> implements Provider<StrictModeManager> {
    public StrictModeManager$$InjectAdapter() {
        super("com.amazon.android.strictmode.StrictModeManager", "members/com.amazon.android.strictmode.StrictModeManager", true, StrictModeManager.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public StrictModeManager get() {
        return new StrictModeManager();
    }
}
