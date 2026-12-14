package com.amazon.rabbit.android.onroad.core.returntostation;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class ReturnToStationSharedPreferences$$InjectAdapter extends Binding<ReturnToStationSharedPreferences> implements Provider<ReturnToStationSharedPreferences> {
    private Binding<Context> context;

    public ReturnToStationSharedPreferences$$InjectAdapter() {
        super("com.amazon.rabbit.android.onroad.core.returntostation.ReturnToStationSharedPreferences", "members/com.amazon.rabbit.android.onroad.core.returntostation.ReturnToStationSharedPreferences", false, ReturnToStationSharedPreferences.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", ReturnToStationSharedPreferences.class, ReturnToStationSharedPreferences$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ReturnToStationSharedPreferences get() {
        return new ReturnToStationSharedPreferences(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
