package com.amazon.rabbit.android.presentation.newsfeed;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class PendingBlockPlusDeepLinkStore$$InjectAdapter extends Binding<PendingBlockPlusDeepLinkStore> implements Provider<PendingBlockPlusDeepLinkStore> {
    public PendingBlockPlusDeepLinkStore$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.newsfeed.PendingBlockPlusDeepLinkStore", "members/com.amazon.rabbit.android.presentation.newsfeed.PendingBlockPlusDeepLinkStore", true, PendingBlockPlusDeepLinkStore.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public PendingBlockPlusDeepLinkStore get() {
        return new PendingBlockPlusDeepLinkStore();
    }
}
