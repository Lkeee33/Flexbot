package com.amazon.rabbit.android.presentation.keyforbusiness.smartpackage;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class AmzlProgramCheckerImpl$$InjectAdapter extends Binding<AmzlProgramCheckerImpl> implements Provider<AmzlProgramCheckerImpl> {
    public AmzlProgramCheckerImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.keyforbusiness.smartpackage.AmzlProgramCheckerImpl", "members/com.amazon.rabbit.android.presentation.keyforbusiness.smartpackage.AmzlProgramCheckerImpl", false, AmzlProgramCheckerImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public AmzlProgramCheckerImpl get() {
        return new AmzlProgramCheckerImpl();
    }
}
