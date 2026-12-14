package com.amazon.rabbit.android.accessinformation.accessdialog.awareness;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes27.dex */
public final class StopAmazonAccessAvailabilityCache$$InjectAdapter extends Binding<StopAmazonAccessAvailabilityCache> implements Provider<StopAmazonAccessAvailabilityCache> {
    public StopAmazonAccessAvailabilityCache$$InjectAdapter() {
        super("com.amazon.rabbit.android.accessinformation.accessdialog.awareness.StopAmazonAccessAvailabilityCache", "members/com.amazon.rabbit.android.accessinformation.accessdialog.awareness.StopAmazonAccessAvailabilityCache", true, StopAmazonAccessAvailabilityCache.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public StopAmazonAccessAvailabilityCache get() {
        return new StopAmazonAccessAvailabilityCache();
    }
}
