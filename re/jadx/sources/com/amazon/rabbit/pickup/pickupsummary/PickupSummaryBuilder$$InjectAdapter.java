package com.amazon.rabbit.pickup.pickupsummary;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes16.dex */
public final class PickupSummaryBuilder$$InjectAdapter extends Binding<PickupSummaryBuilder> implements Provider<PickupSummaryBuilder> {
    public PickupSummaryBuilder$$InjectAdapter() {
        super("com.amazon.rabbit.pickup.pickupsummary.PickupSummaryBuilder", "members/com.amazon.rabbit.pickup.pickupsummary.PickupSummaryBuilder", false, PickupSummaryBuilder.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public PickupSummaryBuilder get() {
        return new PickupSummaryBuilder();
    }
}
