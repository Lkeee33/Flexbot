package com.amazon.rabbit.android.data.gateway;

import android.content.SharedPreferences;
import com.amazon.rabbit.platform.properties.AppProperties;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class NetworkLogger$$InjectAdapter extends Binding<NetworkLogger> implements Provider<NetworkLogger> {
    private Binding<AppProperties> appProperties;
    private Binding<SharedPreferences> sharedPreferences;

    public NetworkLogger$$InjectAdapter() {
        super("com.amazon.rabbit.android.data.gateway.NetworkLogger", "members/com.amazon.rabbit.android.data.gateway.NetworkLogger", true, NetworkLogger.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.sharedPreferences = linker.requestBinding("android.content.SharedPreferences", NetworkLogger.class, NetworkLogger$$InjectAdapter.class.getClassLoader());
        this.appProperties = linker.requestBinding("com.amazon.rabbit.platform.properties.AppProperties", NetworkLogger.class, NetworkLogger$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public NetworkLogger get() {
        return new NetworkLogger(this.sharedPreferences.get(), this.appProperties.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.sharedPreferences);
        set.add(this.appProperties);
    }
}
