package com.amazon.rabbit.breaks.business;

import android.app.AlarmManager;
import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes26.dex */
public final class BreaksNotificationScheduler$$InjectAdapter extends Binding<BreaksNotificationScheduler> implements Provider<BreaksNotificationScheduler> {
    private Binding<AlarmManager> alarmManager;
    private Binding<Context> context;

    public BreaksNotificationScheduler$$InjectAdapter() {
        super("com.amazon.rabbit.breaks.business.BreaksNotificationScheduler", "members/com.amazon.rabbit.breaks.business.BreaksNotificationScheduler", false, BreaksNotificationScheduler.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", BreaksNotificationScheduler.class, BreaksNotificationScheduler$$InjectAdapter.class.getClassLoader());
        this.alarmManager = linker.requestBinding("android.app.AlarmManager", BreaksNotificationScheduler.class, BreaksNotificationScheduler$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public BreaksNotificationScheduler get() {
        return new BreaksNotificationScheduler(this.context.get(), this.alarmManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
        set.add(this.alarmManager);
    }
}
