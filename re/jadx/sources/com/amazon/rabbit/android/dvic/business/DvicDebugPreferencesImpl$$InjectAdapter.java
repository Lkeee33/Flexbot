package com.amazon.rabbit.android.dvic.business;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class DvicDebugPreferencesImpl$$InjectAdapter extends Binding<DvicDebugPreferencesImpl> implements Provider<DvicDebugPreferencesImpl> {
    public DvicDebugPreferencesImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.dvic.business.DvicDebugPreferencesImpl", "members/com.amazon.rabbit.android.dvic.business.DvicDebugPreferencesImpl", true, DvicDebugPreferencesImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public DvicDebugPreferencesImpl get() {
        return new DvicDebugPreferencesImpl();
    }
}
