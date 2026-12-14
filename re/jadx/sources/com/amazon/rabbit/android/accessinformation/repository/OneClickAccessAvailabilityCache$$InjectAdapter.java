package com.amazon.rabbit.android.accessinformation.repository;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes27.dex */
public final class OneClickAccessAvailabilityCache$$InjectAdapter extends Binding<OneClickAccessAvailabilityCache> implements Provider<OneClickAccessAvailabilityCache> {
    public OneClickAccessAvailabilityCache$$InjectAdapter() {
        super("com.amazon.rabbit.android.accessinformation.repository.OneClickAccessAvailabilityCache", "members/com.amazon.rabbit.android.accessinformation.repository.OneClickAccessAvailabilityCache", true, OneClickAccessAvailabilityCache.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public OneClickAccessAvailabilityCache get() {
        return new OneClickAccessAvailabilityCache();
    }
}
