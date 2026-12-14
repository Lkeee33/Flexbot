package com.amazon.rabbit.android.presentation.keyforbusiness.accessinformation;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class AccessInformationActivityNavigatorImpl$$InjectAdapter extends Binding<AccessInformationActivityNavigatorImpl> implements Provider<AccessInformationActivityNavigatorImpl> {
    public AccessInformationActivityNavigatorImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.keyforbusiness.accessinformation.AccessInformationActivityNavigatorImpl", "members/com.amazon.rabbit.android.presentation.keyforbusiness.accessinformation.AccessInformationActivityNavigatorImpl", false, AccessInformationActivityNavigatorImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public AccessInformationActivityNavigatorImpl get() {
        return new AccessInformationActivityNavigatorImpl();
    }
}
