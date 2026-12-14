package com.amazon.rabbit.android.lasthundredyards.map;

import com.amazon.rabbit.android.lasthundredyards.shared.map.WayfindingMapFragmentFactory;
import com.amazon.rabbit.android.lasthundredyards.shared.map.brics.WayfindingMapBuilder;
import dagger.internal.Binding;
import dagger.internal.BindingsGroup;
import dagger.internal.Linker;
import dagger.internal.ModuleAdapter;
import dagger.internal.ProvidesBinding;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public final class MapModule$$ModuleAdapter extends ModuleAdapter<MapModule> {
    private static final String[] INJECTS = {"members/com.amazon.rabbit.android.lasthundredyards.map.MapFragment"};
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public MapModule$$ModuleAdapter() {
        super(MapModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    @Override // dagger.internal.ModuleAdapter
    public void getBindings(BindingsGroup bindingsGroup, final MapModule mapModule) {
        bindingsGroup.contributeProvidesBinding("com.amazon.rabbit.android.lasthundredyards.map.MapHandler", new ProvidesBinding<MapHandler>(mapModule) { // from class: com.amazon.rabbit.android.lasthundredyards.map.MapModule$$ModuleAdapter$ProvideMapHandler$LastHundredYardsAndroid_releaseProvidesAdapter
            private Binding<MapHandlerImpl> impl;
            private final MapModule module;

            {
                super("com.amazon.rabbit.android.lasthundredyards.map.MapHandler", true, "com.amazon.rabbit.android.lasthundredyards.map.MapModule", "provideMapHandler$LastHundredYardsAndroid_release");
                this.module = mapModule;
                setLibrary(true);
            }

            @Override // dagger.internal.Binding
            public void attach(Linker linker) {
                this.impl = linker.requestBinding("com.amazon.rabbit.android.lasthundredyards.map.MapHandlerImpl", MapModule.class, MapModule$$ModuleAdapter$ProvideMapHandler$LastHundredYardsAndroid_releaseProvidesAdapter.class.getClassLoader());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // dagger.internal.ProvidesBinding, dagger.internal.Binding, javax.inject.Provider
            public MapHandler get() {
                return this.module.provideMapHandler$LastHundredYardsAndroid_release(this.impl.get());
            }

            @Override // dagger.internal.Binding
            public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
                set.add(this.impl);
            }
        });
        bindingsGroup.contributeProvidesBinding("com.amazon.rabbit.android.lasthundredyards.shared.map.WayfindingMapFragmentFactory", new ProvidesBinding<WayfindingMapFragmentFactory>(mapModule) { // from class: com.amazon.rabbit.android.lasthundredyards.map.MapModule$$ModuleAdapter$ProvideWayfindingMapFragmentFactory$LastHundredYardsAndroid_releaseProvidesAdapter
            private final MapModule module;

            {
                super("com.amazon.rabbit.android.lasthundredyards.shared.map.WayfindingMapFragmentFactory", false, "com.amazon.rabbit.android.lasthundredyards.map.MapModule", "provideWayfindingMapFragmentFactory$LastHundredYardsAndroid_release");
                this.module = mapModule;
                setLibrary(true);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // dagger.internal.ProvidesBinding, dagger.internal.Binding, javax.inject.Provider
            public WayfindingMapFragmentFactory get() {
                return this.module.provideWayfindingMapFragmentFactory$LastHundredYardsAndroid_release();
            }
        });
        bindingsGroup.contributeProvidesBinding("com.amazon.rabbit.android.lasthundredyards.shared.map.brics.WayfindingMapBuilder", new ProvidesBinding<WayfindingMapBuilder>(mapModule) { // from class: com.amazon.rabbit.android.lasthundredyards.map.MapModule$$ModuleAdapter$ProvideWayfindingMapBuilder$LastHundredYardsAndroid_releaseProvidesAdapter
            private Binding<ShimMapBuilder> impl;
            private final MapModule module;

            {
                super("com.amazon.rabbit.android.lasthundredyards.shared.map.brics.WayfindingMapBuilder", false, "com.amazon.rabbit.android.lasthundredyards.map.MapModule", "provideWayfindingMapBuilder$LastHundredYardsAndroid_release");
                this.module = mapModule;
                setLibrary(true);
            }

            @Override // dagger.internal.Binding
            public void attach(Linker linker) {
                this.impl = linker.requestBinding("com.amazon.rabbit.android.lasthundredyards.map.ShimMapBuilder", MapModule.class, MapModule$$ModuleAdapter$ProvideWayfindingMapBuilder$LastHundredYardsAndroid_releaseProvidesAdapter.class.getClassLoader());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // dagger.internal.ProvidesBinding, dagger.internal.Binding, javax.inject.Provider
            public WayfindingMapBuilder get() {
                return this.module.provideWayfindingMapBuilder$LastHundredYardsAndroid_release(this.impl.get());
            }

            @Override // dagger.internal.Binding
            public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
                set.add(this.impl);
            }
        });
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public MapModule newModule() {
        return new MapModule();
    }
}
