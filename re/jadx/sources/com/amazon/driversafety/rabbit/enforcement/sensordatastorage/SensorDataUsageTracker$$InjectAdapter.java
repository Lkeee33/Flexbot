package com.amazon.driversafety.rabbit.enforcement.sensordatastorage;

import android.content.Context;
import android.content.SharedPreferences;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes23.dex */
public final class SensorDataUsageTracker$$InjectAdapter extends Binding<SensorDataUsageTracker> implements Provider<SensorDataUsageTracker> {
    private Binding<Context> context;
    private Binding<SharedPreferences> sharedPreferences;

    public SensorDataUsageTracker$$InjectAdapter() {
        super("com.amazon.driversafety.rabbit.enforcement.sensordatastorage.SensorDataUsageTracker", "members/com.amazon.driversafety.rabbit.enforcement.sensordatastorage.SensorDataUsageTracker", false, SensorDataUsageTracker.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", SensorDataUsageTracker.class, SensorDataUsageTracker$$InjectAdapter.class.getClassLoader());
        this.sharedPreferences = linker.requestBinding("android.content.SharedPreferences", SensorDataUsageTracker.class, SensorDataUsageTracker$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public SensorDataUsageTracker get() {
        return new SensorDataUsageTracker(this.context.get(), this.sharedPreferences.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
        set.add(this.sharedPreferences);
    }
}
