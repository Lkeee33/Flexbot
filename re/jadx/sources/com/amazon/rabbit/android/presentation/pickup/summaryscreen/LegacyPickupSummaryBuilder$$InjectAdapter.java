package com.amazon.rabbit.android.presentation.pickup.summaryscreen;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class LegacyPickupSummaryBuilder$$InjectAdapter extends Binding<LegacyPickupSummaryBuilder> implements Provider<LegacyPickupSummaryBuilder> {
    public LegacyPickupSummaryBuilder$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.pickup.summaryscreen.LegacyPickupSummaryBuilder", "members/com.amazon.rabbit.android.presentation.pickup.summaryscreen.LegacyPickupSummaryBuilder", false, LegacyPickupSummaryBuilder.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public LegacyPickupSummaryBuilder get() {
        return new LegacyPickupSummaryBuilder();
    }
}
