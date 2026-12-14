package com.amazon.rabbit.android.onroad.core.maps.upnext;

import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class UpNextGate$$InjectAdapter extends Binding<UpNextGate> implements Provider<UpNextGate> {
    private Binding<WeblabManager> weblabManager;

    public UpNextGate$$InjectAdapter() {
        super("com.amazon.rabbit.android.onroad.core.maps.upnext.UpNextGate", "members/com.amazon.rabbit.android.onroad.core.maps.upnext.UpNextGate", false, UpNextGate.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.weblabManager = linker.requestBinding("com.amazon.rabbit.android.business.weblabs.WeblabManager", UpNextGate.class, UpNextGate$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public UpNextGate get() {
        return new UpNextGate(this.weblabManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.weblabManager);
    }
}
