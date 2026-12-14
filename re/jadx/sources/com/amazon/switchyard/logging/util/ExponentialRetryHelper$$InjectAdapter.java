package com.amazon.switchyard.logging.util;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes18.dex */
public final class ExponentialRetryHelper$$InjectAdapter extends Binding<ExponentialRetryHelper> implements Provider<ExponentialRetryHelper> {
    public ExponentialRetryHelper$$InjectAdapter() {
        super("com.amazon.switchyard.logging.util.ExponentialRetryHelper", "members/com.amazon.switchyard.logging.util.ExponentialRetryHelper", false, ExponentialRetryHelper.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ExponentialRetryHelper get() {
        return new ExponentialRetryHelper();
    }
}
