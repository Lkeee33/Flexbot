package com.amazon.rabbit.android.keyforbusiness.lockbox.common.ui;

import android.app.Application;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class LockboxHapticFeedback$$InjectAdapter extends Binding<LockboxHapticFeedback> implements Provider<LockboxHapticFeedback> {
    private Binding<Application> application;

    public LockboxHapticFeedback$$InjectAdapter() {
        super("com.amazon.rabbit.android.keyforbusiness.lockbox.common.ui.LockboxHapticFeedback", "members/com.amazon.rabbit.android.keyforbusiness.lockbox.common.ui.LockboxHapticFeedback", false, LockboxHapticFeedback.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.application = linker.requestBinding("android.app.Application", LockboxHapticFeedback.class, LockboxHapticFeedback$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public LockboxHapticFeedback get() {
        return new LockboxHapticFeedback(this.application.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.application);
    }
}
