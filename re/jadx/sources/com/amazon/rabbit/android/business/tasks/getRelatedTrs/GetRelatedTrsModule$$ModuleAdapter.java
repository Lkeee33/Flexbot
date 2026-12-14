package com.amazon.rabbit.android.business.tasks.getRelatedTrs;

import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import com.amazon.rabbit.android.data.control.RabbitFeatureLocalStore;
import dagger.internal.Binding;
import dagger.internal.BindingsGroup;
import dagger.internal.Linker;
import dagger.internal.ModuleAdapter;
import dagger.internal.ProvidesBinding;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class GetRelatedTrsModule$$ModuleAdapter extends ModuleAdapter<GetRelatedTrsModule> {
    private static final String[] INJECTS = new String[0];
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public GetRelatedTrsModule$$ModuleAdapter() {
        super(GetRelatedTrsModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    @Override // dagger.internal.ModuleAdapter
    public void getBindings(BindingsGroup bindingsGroup, final GetRelatedTrsModule getRelatedTrsModule) {
        bindingsGroup.contributeProvidesBinding("com.amazon.rabbit.android.business.tasks.getRelatedTrs.TrAndItemsProvider", new ProvidesBinding<TrAndItemsProvider>(getRelatedTrsModule) { // from class: com.amazon.rabbit.android.business.tasks.getRelatedTrs.GetRelatedTrsModule$$ModuleAdapter$ProvideTRandItemsProvider$app_StandaloneDefaultPermProdReleaseProvidesAdapter
            private Binding<Provider<FipsTrAndItemsProvider>> fipsTrAndItemsProviderProvider;
            private final GetRelatedTrsModule module;
            private Binding<Provider<PtrsTrAndItemsProvider>> ptrsTrAndItemsProviderProvider;
            private Binding<RabbitFeatureLocalStore> rabbitFeatureLocalStore;
            private Binding<WeblabManager> weblabManager;

            {
                super("com.amazon.rabbit.android.business.tasks.getRelatedTrs.TrAndItemsProvider", true, "com.amazon.rabbit.android.business.tasks.getRelatedTrs.GetRelatedTrsModule", "provideTRandItemsProvider$app_StandaloneDefaultPermProdRelease");
                this.module = getRelatedTrsModule;
                setLibrary(true);
            }

            @Override // dagger.internal.Binding
            public void attach(Linker linker) {
                this.rabbitFeatureLocalStore = linker.requestBinding("com.amazon.rabbit.android.data.control.RabbitFeatureLocalStore", GetRelatedTrsModule.class, GetRelatedTrsModule$$ModuleAdapter$ProvideTRandItemsProvider$app_StandaloneDefaultPermProdReleaseProvidesAdapter.class.getClassLoader());
                this.weblabManager = linker.requestBinding("com.amazon.rabbit.android.business.weblabs.WeblabManager", GetRelatedTrsModule.class, GetRelatedTrsModule$$ModuleAdapter$ProvideTRandItemsProvider$app_StandaloneDefaultPermProdReleaseProvidesAdapter.class.getClassLoader());
                this.ptrsTrAndItemsProviderProvider = linker.requestBinding("javax.inject.Provider<com.amazon.rabbit.android.business.tasks.getRelatedTrs.PtrsTrAndItemsProvider>", GetRelatedTrsModule.class, GetRelatedTrsModule$$ModuleAdapter$ProvideTRandItemsProvider$app_StandaloneDefaultPermProdReleaseProvidesAdapter.class.getClassLoader());
                this.fipsTrAndItemsProviderProvider = linker.requestBinding("javax.inject.Provider<com.amazon.rabbit.android.business.tasks.getRelatedTrs.FipsTrAndItemsProvider>", GetRelatedTrsModule.class, GetRelatedTrsModule$$ModuleAdapter$ProvideTRandItemsProvider$app_StandaloneDefaultPermProdReleaseProvidesAdapter.class.getClassLoader());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // dagger.internal.ProvidesBinding, dagger.internal.Binding, javax.inject.Provider
            public TrAndItemsProvider get() {
                return this.module.provideTRandItemsProvider$app_StandaloneDefaultPermProdRelease(this.rabbitFeatureLocalStore.get(), this.weblabManager.get(), this.ptrsTrAndItemsProviderProvider.get(), this.fipsTrAndItemsProviderProvider.get());
            }

            @Override // dagger.internal.Binding
            public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
                set.add(this.rabbitFeatureLocalStore);
                set.add(this.weblabManager);
                set.add(this.ptrsTrAndItemsProviderProvider);
                set.add(this.fipsTrAndItemsProviderProvider);
            }
        });
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public GetRelatedTrsModule newModule() {
        return new GetRelatedTrsModule();
    }
}
