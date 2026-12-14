package com.amazon.rabbit.android.business.tasks.logout;

import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class LogoutTask$$InjectAdapter extends Binding<LogoutTask> implements Provider<LogoutTask> {
    private Binding<LogoutManager> mLogoutManager;

    public LogoutTask$$InjectAdapter() {
        super("com.amazon.rabbit.android.business.tasks.logout.LogoutTask", "members/com.amazon.rabbit.android.business.tasks.logout.LogoutTask", false, LogoutTask.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.mLogoutManager = linker.requestBinding("com.amazon.rabbit.android.business.tasks.logout.LogoutManager", LogoutTask.class, LogoutTask$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public LogoutTask get() {
        return new LogoutTask(this.mLogoutManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.mLogoutManager);
    }
}
