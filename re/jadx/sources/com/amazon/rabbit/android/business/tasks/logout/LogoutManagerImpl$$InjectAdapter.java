package com.amazon.rabbit.android.business.tasks.logout;

import com.amazon.rabbit.android.business.authentication.Authenticator;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class LogoutManagerImpl$$InjectAdapter extends Binding<LogoutManagerImpl> implements Provider<LogoutManagerImpl> {
    private Binding<Authenticator> authenticator;

    public LogoutManagerImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.business.tasks.logout.LogoutManagerImpl", "members/com.amazon.rabbit.android.business.tasks.logout.LogoutManagerImpl", false, LogoutManagerImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.authenticator = linker.requestBinding("com.amazon.rabbit.android.business.authentication.Authenticator", LogoutManagerImpl.class, LogoutManagerImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public LogoutManagerImpl get() {
        return new LogoutManagerImpl(this.authenticator.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.authenticator);
    }
}
