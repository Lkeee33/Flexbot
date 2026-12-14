package com.amazon.rabbit.android.presentation.maps;

import com.amazon.rabbit.android.darkmode.business.RabbitDarkModeManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class MapsDarkModeAdapter$$InjectAdapter extends Binding<MapsDarkModeAdapter> implements Provider<MapsDarkModeAdapter> {
    private Binding<RabbitDarkModeManager> darkModeManager;

    public MapsDarkModeAdapter$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.maps.MapsDarkModeAdapter", "members/com.amazon.rabbit.android.presentation.maps.MapsDarkModeAdapter", false, MapsDarkModeAdapter.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.darkModeManager = linker.requestBinding("com.amazon.rabbit.android.darkmode.business.RabbitDarkModeManager", MapsDarkModeAdapter.class, MapsDarkModeAdapter$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public MapsDarkModeAdapter get() {
        return new MapsDarkModeAdapter(this.darkModeManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.darkModeManager);
    }
}
