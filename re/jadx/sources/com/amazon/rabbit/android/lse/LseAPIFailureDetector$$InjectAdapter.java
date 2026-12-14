package com.amazon.rabbit.android.lse;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class LseAPIFailureDetector$$InjectAdapter extends Binding<LseAPIFailureDetector> implements Provider<LseAPIFailureDetector> {
    public LseAPIFailureDetector$$InjectAdapter() {
        super("com.amazon.rabbit.android.lse.LseAPIFailureDetector", "members/com.amazon.rabbit.android.lse.LseAPIFailureDetector", true, LseAPIFailureDetector.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public LseAPIFailureDetector get() {
        return new LseAPIFailureDetector();
    }
}
