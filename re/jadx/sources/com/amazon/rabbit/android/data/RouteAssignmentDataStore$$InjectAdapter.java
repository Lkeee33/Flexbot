package com.amazon.rabbit.android.data;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RouteAssignmentDataStore$$InjectAdapter extends Binding<RouteAssignmentDataStore> implements Provider<RouteAssignmentDataStore> {
    private Binding<Context> context;

    public RouteAssignmentDataStore$$InjectAdapter() {
        super("com.amazon.rabbit.android.data.RouteAssignmentDataStore", "members/com.amazon.rabbit.android.data.RouteAssignmentDataStore", true, RouteAssignmentDataStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", RouteAssignmentDataStore.class, RouteAssignmentDataStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public RouteAssignmentDataStore get() {
        return new RouteAssignmentDataStore(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
