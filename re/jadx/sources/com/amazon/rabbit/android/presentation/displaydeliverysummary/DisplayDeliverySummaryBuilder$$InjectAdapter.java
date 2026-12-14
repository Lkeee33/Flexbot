package com.amazon.rabbit.android.presentation.displaydeliverysummary;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class DisplayDeliverySummaryBuilder$$InjectAdapter extends Binding<DisplayDeliverySummaryBuilder> implements Provider<DisplayDeliverySummaryBuilder> {
    public DisplayDeliverySummaryBuilder$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.displaydeliverysummary.DisplayDeliverySummaryBuilder", "members/com.amazon.rabbit.android.presentation.displaydeliverysummary.DisplayDeliverySummaryBuilder", false, DisplayDeliverySummaryBuilder.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public DisplayDeliverySummaryBuilder get() {
        return new DisplayDeliverySummaryBuilder();
    }
}
