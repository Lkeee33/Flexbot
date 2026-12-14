package com.amazon.rabbit.android.accessinformation.accessdialog.awareness;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes27.dex */
public final class StopAmazonAccessPointsCache$$InjectAdapter extends Binding<StopAmazonAccessPointsCache> implements Provider<StopAmazonAccessPointsCache> {
    public StopAmazonAccessPointsCache$$InjectAdapter() {
        super("com.amazon.rabbit.android.accessinformation.accessdialog.awareness.StopAmazonAccessPointsCache", "members/com.amazon.rabbit.android.accessinformation.accessdialog.awareness.StopAmazonAccessPointsCache", true, StopAmazonAccessPointsCache.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public StopAmazonAccessPointsCache get() {
        return new StopAmazonAccessPointsCache();
    }
}
