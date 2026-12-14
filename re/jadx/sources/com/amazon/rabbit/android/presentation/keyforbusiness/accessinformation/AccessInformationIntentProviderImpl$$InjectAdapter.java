package com.amazon.rabbit.android.presentation.keyforbusiness.accessinformation;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class AccessInformationIntentProviderImpl$$InjectAdapter extends Binding<AccessInformationIntentProviderImpl> implements Provider<AccessInformationIntentProviderImpl> {
    public AccessInformationIntentProviderImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.keyforbusiness.accessinformation.AccessInformationIntentProviderImpl", "members/com.amazon.rabbit.android.presentation.keyforbusiness.accessinformation.AccessInformationIntentProviderImpl", false, AccessInformationIntentProviderImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public AccessInformationIntentProviderImpl get() {
        return new AccessInformationIntentProviderImpl();
    }
}
