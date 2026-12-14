package com.amazon.rabbit.android.presentation.permissions;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class RequestPermissionsBuilder$$InjectAdapter extends Binding<RequestPermissionsBuilder> implements Provider<RequestPermissionsBuilder> {
    private Binding<Context> context;

    public RequestPermissionsBuilder$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.permissions.RequestPermissionsBuilder", "members/com.amazon.rabbit.android.presentation.permissions.RequestPermissionsBuilder", false, RequestPermissionsBuilder.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", RequestPermissionsBuilder.class, RequestPermissionsBuilder$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public RequestPermissionsBuilder get() {
        return new RequestPermissionsBuilder(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
