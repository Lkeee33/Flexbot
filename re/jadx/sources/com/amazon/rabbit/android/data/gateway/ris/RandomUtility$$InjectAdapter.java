package com.amazon.rabbit.android.data.gateway.ris;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RandomUtility$$InjectAdapter extends Binding<RandomUtility> implements Provider<RandomUtility> {
    public RandomUtility$$InjectAdapter() {
        super("com.amazon.rabbit.android.data.gateway.ris.RandomUtility", "members/com.amazon.rabbit.android.data.gateway.ris.RandomUtility", false, RandomUtility.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public RandomUtility get() {
        return new RandomUtility();
    }
}
