package com.amazon.rabbit.android.presentation.connecteddevices;

import android.app.Application;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class ForegroundActivityTracker$$InjectAdapter extends Binding<ForegroundActivityTracker> implements Provider<ForegroundActivityTracker> {
    private Binding<Application> application;

    public ForegroundActivityTracker$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.connecteddevices.ForegroundActivityTracker", "members/com.amazon.rabbit.android.presentation.connecteddevices.ForegroundActivityTracker", true, ForegroundActivityTracker.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.application = linker.requestBinding("android.app.Application", ForegroundActivityTracker.class, ForegroundActivityTracker$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ForegroundActivityTracker get() {
        return new ForegroundActivityTracker(this.application.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.application);
    }
}
