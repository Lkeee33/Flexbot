package com.amazon.rabbit.android.keyforbusiness.feedback.navigation;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class SecureAccessFeedbackNavigatorImpl$$InjectAdapter extends Binding<SecureAccessFeedbackNavigatorImpl> implements Provider<SecureAccessFeedbackNavigatorImpl> {
    public SecureAccessFeedbackNavigatorImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.keyforbusiness.feedback.navigation.SecureAccessFeedbackNavigatorImpl", "members/com.amazon.rabbit.android.keyforbusiness.feedback.navigation.SecureAccessFeedbackNavigatorImpl", false, SecureAccessFeedbackNavigatorImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public SecureAccessFeedbackNavigatorImpl get() {
        return new SecureAccessFeedbackNavigatorImpl();
    }
}
