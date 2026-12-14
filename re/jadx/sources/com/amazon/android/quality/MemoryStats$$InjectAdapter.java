package com.amazon.android.quality;

import android.app.ActivityManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class MemoryStats$$InjectAdapter extends Binding<MemoryStats> implements Provider<MemoryStats> {
    private Binding<ActivityManager> activityManager;

    public MemoryStats$$InjectAdapter() {
        super("com.amazon.android.quality.MemoryStats", "members/com.amazon.android.quality.MemoryStats", false, MemoryStats.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.activityManager = linker.requestBinding("android.app.ActivityManager", MemoryStats.class, MemoryStats$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public MemoryStats get() {
        return new MemoryStats(this.activityManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.activityManager);
    }
}
