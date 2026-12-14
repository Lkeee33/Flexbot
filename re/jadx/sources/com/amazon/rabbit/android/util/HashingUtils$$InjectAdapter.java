package com.amazon.rabbit.android.util;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes12.dex */
public final class HashingUtils$$InjectAdapter extends Binding<HashingUtils> implements Provider<HashingUtils> {
    public HashingUtils$$InjectAdapter() {
        super("com.amazon.rabbit.android.util.HashingUtils", "members/com.amazon.rabbit.android.util.HashingUtils", false, HashingUtils.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public HashingUtils get() {
        return new HashingUtils();
    }
}
