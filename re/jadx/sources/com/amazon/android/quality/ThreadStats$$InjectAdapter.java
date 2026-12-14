package com.amazon.android.quality;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class ThreadStats$$InjectAdapter extends Binding<ThreadStats> implements Provider<ThreadStats> {
    public ThreadStats$$InjectAdapter() {
        super("com.amazon.android.quality.ThreadStats", "members/com.amazon.android.quality.ThreadStats", true, ThreadStats.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ThreadStats get() {
        return new ThreadStats();
    }
}
