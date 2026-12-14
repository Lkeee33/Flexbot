package com.amazon.rabbit.android.onroad.core.addressinfo;

import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class NotesGate$$InjectAdapter extends Binding<NotesGate> implements Provider<NotesGate> {
    private Binding<WeblabManager> weblabManager;

    public NotesGate$$InjectAdapter() {
        super("com.amazon.rabbit.android.onroad.core.addressinfo.NotesGate", "members/com.amazon.rabbit.android.onroad.core.addressinfo.NotesGate", false, NotesGate.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.weblabManager = linker.requestBinding("com.amazon.rabbit.android.business.weblabs.WeblabManager", NotesGate.class, NotesGate$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public NotesGate get() {
        return new NotesGate(this.weblabManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.weblabManager);
    }
}
