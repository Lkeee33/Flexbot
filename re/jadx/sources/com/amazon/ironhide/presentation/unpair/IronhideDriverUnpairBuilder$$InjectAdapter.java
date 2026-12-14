package com.amazon.ironhide.presentation.unpair;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes24.dex */
public final class IronhideDriverUnpairBuilder$$InjectAdapter extends Binding<IronhideDriverUnpairBuilder> implements Provider<IronhideDriverUnpairBuilder> {
    public IronhideDriverUnpairBuilder$$InjectAdapter() {
        super("com.amazon.ironhide.presentation.unpair.IronhideDriverUnpairBuilder", "members/com.amazon.ironhide.presentation.unpair.IronhideDriverUnpairBuilder", false, IronhideDriverUnpairBuilder.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public IronhideDriverUnpairBuilder get() {
        return new IronhideDriverUnpairBuilder();
    }
}
