package com.amazon.rabbit.android.presentation.returns.revy;

import android.app.Application;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class ADOLSelectionActivityLauncherImpl$$InjectAdapter extends Binding<ADOLSelectionActivityLauncherImpl> implements Provider<ADOLSelectionActivityLauncherImpl> {
    private Binding<Application> application;

    public ADOLSelectionActivityLauncherImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.returns.revy.ADOLSelectionActivityLauncherImpl", "members/com.amazon.rabbit.android.presentation.returns.revy.ADOLSelectionActivityLauncherImpl", true, ADOLSelectionActivityLauncherImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.application = linker.requestBinding("android.app.Application", ADOLSelectionActivityLauncherImpl.class, ADOLSelectionActivityLauncherImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ADOLSelectionActivityLauncherImpl get() {
        return new ADOLSelectionActivityLauncherImpl(this.application.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.application);
    }
}
