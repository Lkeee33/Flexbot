package com.amazon.flex.scheduling.data.preference;

import android.content.SharedPreferences;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes23.dex */
public final class SchedulingTransporterPreferenceDaoImpl$$InjectAdapter extends Binding<SchedulingTransporterPreferenceDaoImpl> implements Provider<SchedulingTransporterPreferenceDaoImpl> {
    private Binding<SharedPreferences> preferences;

    public SchedulingTransporterPreferenceDaoImpl$$InjectAdapter() {
        super("com.amazon.flex.scheduling.data.preference.SchedulingTransporterPreferenceDaoImpl", "members/com.amazon.flex.scheduling.data.preference.SchedulingTransporterPreferenceDaoImpl", false, SchedulingTransporterPreferenceDaoImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.preferences = linker.requestBinding("android.content.SharedPreferences", SchedulingTransporterPreferenceDaoImpl.class, SchedulingTransporterPreferenceDaoImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public SchedulingTransporterPreferenceDaoImpl get() {
        return new SchedulingTransporterPreferenceDaoImpl(this.preferences.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.preferences);
    }
}
