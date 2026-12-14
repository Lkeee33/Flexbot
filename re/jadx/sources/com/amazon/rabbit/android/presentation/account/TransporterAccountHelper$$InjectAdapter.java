package com.amazon.rabbit.android.presentation.account;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class TransporterAccountHelper$$InjectAdapter extends Binding<TransporterAccountHelper> implements Provider<TransporterAccountHelper> {
    public TransporterAccountHelper$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.account.TransporterAccountHelper", "members/com.amazon.rabbit.android.presentation.account.TransporterAccountHelper", false, TransporterAccountHelper.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public TransporterAccountHelper get() {
        return new TransporterAccountHelper();
    }
}
