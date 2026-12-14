package com.amazon.rabbit.android.chrome.adapters;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class ChromeSyncFragmentFactoryImpl$$InjectAdapter extends Binding<ChromeSyncFragmentFactoryImpl> implements Provider<ChromeSyncFragmentFactoryImpl> {
    public ChromeSyncFragmentFactoryImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.chrome.adapters.ChromeSyncFragmentFactoryImpl", "members/com.amazon.rabbit.android.chrome.adapters.ChromeSyncFragmentFactoryImpl", false, ChromeSyncFragmentFactoryImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ChromeSyncFragmentFactoryImpl get() {
        return new ChromeSyncFragmentFactoryImpl();
    }
}
