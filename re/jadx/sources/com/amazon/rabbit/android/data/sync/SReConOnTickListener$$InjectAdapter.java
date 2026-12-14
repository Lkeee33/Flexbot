package com.amazon.rabbit.android.data.sync;

import android.content.Context;
import dagger.MembersInjector;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class SReConOnTickListener$$InjectAdapter extends Binding<SReConOnTickListener> implements Provider<SReConOnTickListener>, MembersInjector<SReConOnTickListener> {
    private Binding<Context> context;
    private Binding<AbstractOnTickListener> supertype;
    private Binding<SyncProvider> syncProvider;

    public SReConOnTickListener$$InjectAdapter() {
        super("com.amazon.rabbit.android.data.sync.SReConOnTickListener", "members/com.amazon.rabbit.android.data.sync.SReConOnTickListener", false, SReConOnTickListener.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.syncProvider = linker.requestBinding("com.amazon.rabbit.android.data.sync.SyncProvider", SReConOnTickListener.class, SReConOnTickListener$$InjectAdapter.class.getClassLoader());
        this.context = linker.requestBinding("android.content.Context", SReConOnTickListener.class, SReConOnTickListener$$InjectAdapter.class.getClassLoader());
        this.supertype = linker.requestBinding("members/com.amazon.rabbit.android.data.sync.AbstractOnTickListener", SReConOnTickListener.class, SReConOnTickListener$$InjectAdapter.class.getClassLoader(), false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public SReConOnTickListener get() {
        SReConOnTickListener sReConOnTickListener = new SReConOnTickListener(this.syncProvider.get(), this.context.get());
        injectMembers(sReConOnTickListener);
        return sReConOnTickListener;
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.syncProvider);
        set.add(this.context);
        set2.add(this.supertype);
    }

    @Override // dagger.internal.Binding, dagger.MembersInjector
    public void injectMembers(SReConOnTickListener sReConOnTickListener) {
        this.supertype.injectMembers(sReConOnTickListener);
    }
}
