package com.amazon.rabbit.android.securedelivery.utils;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes11.dex */
public final class GarageUnlockStateHolder$$InjectAdapter extends Binding<GarageUnlockStateHolder> implements Provider<GarageUnlockStateHolder> {
    public GarageUnlockStateHolder$$InjectAdapter() {
        super("com.amazon.rabbit.android.securedelivery.utils.GarageUnlockStateHolder", "members/com.amazon.rabbit.android.securedelivery.utils.GarageUnlockStateHolder", true, GarageUnlockStateHolder.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public GarageUnlockStateHolder get() {
        return new GarageUnlockStateHolder();
    }
}
