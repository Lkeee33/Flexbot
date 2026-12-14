package com.amazon.rabbit.android.presentation.alert.notification;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class RabbitNotificationDispatcherImpl$$InjectAdapter extends Binding<RabbitNotificationDispatcherImpl> implements Provider<RabbitNotificationDispatcherImpl> {
    private Binding<Context> context;

    public RabbitNotificationDispatcherImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.alert.notification.RabbitNotificationDispatcherImpl", "members/com.amazon.rabbit.android.presentation.alert.notification.RabbitNotificationDispatcherImpl", false, RabbitNotificationDispatcherImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", RabbitNotificationDispatcherImpl.class, RabbitNotificationDispatcherImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public RabbitNotificationDispatcherImpl get() {
        return new RabbitNotificationDispatcherImpl(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
