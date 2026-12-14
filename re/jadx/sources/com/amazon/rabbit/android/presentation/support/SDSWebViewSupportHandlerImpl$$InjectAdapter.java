package com.amazon.rabbit.android.presentation.support;

import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class SDSWebViewSupportHandlerImpl$$InjectAdapter extends Binding<SDSWebViewSupportHandlerImpl> implements Provider<SDSWebViewSupportHandlerImpl> {
    private Binding<SDSWebViewLauncher> sdsWebViewLauncher;

    public SDSWebViewSupportHandlerImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.support.SDSWebViewSupportHandlerImpl", "members/com.amazon.rabbit.android.presentation.support.SDSWebViewSupportHandlerImpl", false, SDSWebViewSupportHandlerImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.sdsWebViewLauncher = linker.requestBinding("com.amazon.rabbit.android.presentation.support.SDSWebViewLauncher", SDSWebViewSupportHandlerImpl.class, SDSWebViewSupportHandlerImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public SDSWebViewSupportHandlerImpl get() {
        return new SDSWebViewSupportHandlerImpl(this.sdsWebViewLauncher.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.sdsWebViewLauncher);
    }
}
