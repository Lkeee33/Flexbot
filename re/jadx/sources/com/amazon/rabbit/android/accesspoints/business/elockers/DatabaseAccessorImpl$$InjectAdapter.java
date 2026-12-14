package com.amazon.rabbit.android.accesspoints.business.elockers;

import com.amazon.rabbit.android.data.elocker.ELockerSessionDao;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes27.dex */
public final class DatabaseAccessorImpl$$InjectAdapter extends Binding<DatabaseAccessorImpl> implements Provider<DatabaseAccessorImpl> {
    private Binding<ELockerSessionDao> eLockerSessionDao;

    public DatabaseAccessorImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.accesspoints.business.elockers.DatabaseAccessorImpl", "members/com.amazon.rabbit.android.accesspoints.business.elockers.DatabaseAccessorImpl", false, DatabaseAccessorImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.eLockerSessionDao = linker.requestBinding("com.amazon.rabbit.android.data.elocker.ELockerSessionDao", DatabaseAccessorImpl.class, DatabaseAccessorImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public DatabaseAccessorImpl get() {
        return new DatabaseAccessorImpl(this.eLockerSessionDao.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.eLockerSessionDao);
    }
}
