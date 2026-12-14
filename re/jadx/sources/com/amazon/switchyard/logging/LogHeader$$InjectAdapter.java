package com.amazon.switchyard.logging;

import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes18.dex */
public final class LogHeader$$InjectAdapter extends Binding<LogHeader> implements Provider<LogHeader> {
    private Binding<LogConfig> logConfig;
    private Binding<LogDeviceInfo> logDeviceInfo;

    public LogHeader$$InjectAdapter() {
        super("com.amazon.switchyard.logging.LogHeader", "members/com.amazon.switchyard.logging.LogHeader", false, LogHeader.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.logDeviceInfo = linker.requestBinding("com.amazon.switchyard.logging.LogDeviceInfo", LogHeader.class, LogHeader$$InjectAdapter.class.getClassLoader());
        this.logConfig = linker.requestBinding("com.amazon.switchyard.logging.LogConfig", LogHeader.class, LogHeader$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public LogHeader get() {
        return new LogHeader(this.logDeviceInfo.get(), this.logConfig.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.logDeviceInfo);
        set.add(this.logConfig);
    }
}
