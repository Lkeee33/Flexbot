package com.amazon.rabbit.android.onroad.core.lasthundredyards.notes;

import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDao;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class BuildingStopNotesProvider$$InjectAdapter extends Binding<BuildingStopNotesProvider> implements Provider<BuildingStopNotesProvider> {
    private Binding<PlaceEnrichmentDao> placeEnrichmentDao;

    public BuildingStopNotesProvider$$InjectAdapter() {
        super("com.amazon.rabbit.android.onroad.core.lasthundredyards.notes.BuildingStopNotesProvider", "members/com.amazon.rabbit.android.onroad.core.lasthundredyards.notes.BuildingStopNotesProvider", false, BuildingStopNotesProvider.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.placeEnrichmentDao = linker.requestBinding("com.amazon.rabbit.android.data.deg.PlaceEnrichmentDao", BuildingStopNotesProvider.class, BuildingStopNotesProvider$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public BuildingStopNotesProvider get() {
        return new BuildingStopNotesProvider(this.placeEnrichmentDao.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.placeEnrichmentDao);
    }
}
