package com.amazon.switchyard.logging;

import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes18.dex */
public final class LogConfig$$InjectAdapter extends Binding<LogConfig> implements Provider<LogConfig> {
    private Binding<SharedPreferencesWrapper> sharedPreferencesWrapper;

    public LogConfig$$InjectAdapter() {
        super("com.amazon.switchyard.logging.LogConfig", "members/com.amazon.switchyard.logging.LogConfig", true, LogConfig.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.sharedPreferencesWrapper = linker.requestBinding("com.amazon.switchyard.logging.SharedPreferencesWrapper", LogConfig.class, LogConfig$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public LogConfig get() {
        return new LogConfig(this.sharedPreferencesWrapper.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.sharedPreferencesWrapper);
    }
}
