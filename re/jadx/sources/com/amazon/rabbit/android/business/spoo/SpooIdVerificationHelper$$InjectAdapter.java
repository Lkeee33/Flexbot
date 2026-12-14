package com.amazon.rabbit.android.business.spoo;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class SpooIdVerificationHelper$$InjectAdapter extends Binding<SpooIdVerificationHelper> implements Provider<SpooIdVerificationHelper> {
    public SpooIdVerificationHelper$$InjectAdapter() {
        super("com.amazon.rabbit.android.business.spoo.SpooIdVerificationHelper", "members/com.amazon.rabbit.android.business.spoo.SpooIdVerificationHelper", false, SpooIdVerificationHelper.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public SpooIdVerificationHelper get() {
        return new SpooIdVerificationHelper();
    }
}
