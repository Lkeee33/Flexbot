package com.amazon.rabbit.android.onroad.core.packages;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class ParcelStateHelper$$InjectAdapter extends Binding<ParcelStateHelper> implements Provider<ParcelStateHelper> {
    public ParcelStateHelper$$InjectAdapter() {
        super("com.amazon.rabbit.android.onroad.core.packages.ParcelStateHelper", "members/com.amazon.rabbit.android.onroad.core.packages.ParcelStateHelper", false, ParcelStateHelper.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ParcelStateHelper get() {
        return new ParcelStateHelper();
    }
}
