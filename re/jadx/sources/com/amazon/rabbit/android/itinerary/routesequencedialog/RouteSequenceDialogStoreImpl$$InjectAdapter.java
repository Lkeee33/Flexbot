package com.amazon.rabbit.android.itinerary.routesequencedialog;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class RouteSequenceDialogStoreImpl$$InjectAdapter extends Binding<RouteSequenceDialogStoreImpl> implements Provider<RouteSequenceDialogStoreImpl> {
    private Binding<Context> context;

    public RouteSequenceDialogStoreImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.itinerary.routesequencedialog.RouteSequenceDialogStoreImpl", "members/com.amazon.rabbit.android.itinerary.routesequencedialog.RouteSequenceDialogStoreImpl", true, RouteSequenceDialogStoreImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", RouteSequenceDialogStoreImpl.class, RouteSequenceDialogStoreImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public RouteSequenceDialogStoreImpl get() {
        return new RouteSequenceDialogStoreImpl(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
