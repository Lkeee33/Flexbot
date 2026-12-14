package com.amazon.rabbit.communication.homescreen.dao;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes26.dex */
public final class DisplayedNewsitemDAOImpl$$InjectAdapter extends Binding<DisplayedNewsitemDAOImpl> implements Provider<DisplayedNewsitemDAOImpl> {
    private Binding<Context> context;

    public DisplayedNewsitemDAOImpl$$InjectAdapter() {
        super("com.amazon.rabbit.communication.homescreen.dao.DisplayedNewsitemDAOImpl", "members/com.amazon.rabbit.communication.homescreen.dao.DisplayedNewsitemDAOImpl", false, DisplayedNewsitemDAOImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", DisplayedNewsitemDAOImpl.class, DisplayedNewsitemDAOImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public DisplayedNewsitemDAOImpl get() {
        return new DisplayedNewsitemDAOImpl(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
