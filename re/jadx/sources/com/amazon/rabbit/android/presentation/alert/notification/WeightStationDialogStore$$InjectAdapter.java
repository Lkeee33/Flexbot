package com.amazon.rabbit.android.presentation.alert.notification;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class WeightStationDialogStore$$InjectAdapter extends Binding<WeightStationDialogStore> implements Provider<WeightStationDialogStore> {
    private Binding<Context> context;

    public WeightStationDialogStore$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.alert.notification.WeightStationDialogStore", "members/com.amazon.rabbit.android.presentation.alert.notification.WeightStationDialogStore", false, WeightStationDialogStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", WeightStationDialogStore.class, WeightStationDialogStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public WeightStationDialogStore get() {
        return new WeightStationDialogStore(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
