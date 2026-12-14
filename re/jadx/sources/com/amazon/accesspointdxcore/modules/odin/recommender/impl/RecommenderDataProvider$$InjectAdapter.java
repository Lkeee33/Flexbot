package com.amazon.accesspointdxcore.modules.odin.recommender.impl;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes22.dex */
public final class RecommenderDataProvider$$InjectAdapter extends Binding<RecommenderDataProvider> implements Provider<RecommenderDataProvider> {
    public RecommenderDataProvider$$InjectAdapter() {
        super("com.amazon.accesspointdxcore.modules.odin.recommender.impl.RecommenderDataProvider", "members/com.amazon.accesspointdxcore.modules.odin.recommender.impl.RecommenderDataProvider", true, RecommenderDataProvider.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public RecommenderDataProvider get() {
        return new RecommenderDataProvider();
    }
}
