package com.amazon.rabbit.platform.context;

import android.content.SharedPreferences;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes16.dex */
public final class DataStoreResourcePrefs$$InjectAdapter extends Binding<DataStoreResourcePrefs> implements Provider<DataStoreResourcePrefs> {
    private Binding<SharedPreferences> sharedPreferences;

    public DataStoreResourcePrefs$$InjectAdapter() {
        super("com.amazon.rabbit.platform.context.DataStoreResourcePrefs", "members/com.amazon.rabbit.platform.context.DataStoreResourcePrefs", false, DataStoreResourcePrefs.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.sharedPreferences = linker.requestBinding("android.content.SharedPreferences", DataStoreResourcePrefs.class, DataStoreResourcePrefs$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public DataStoreResourcePrefs get() {
        return new DataStoreResourcePrefs(this.sharedPreferences.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.sharedPreferences);
    }
}
