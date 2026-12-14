package com.amazon.flex.scheduling.currentrequests.dagger;

import com.amazon.flex.scheduling.currentrequests.data.mapper.RequestHistoryQueryMapper;
import dagger.internal.BindingsGroup;
import dagger.internal.ModuleAdapter;
import dagger.internal.ProvidesBinding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes23.dex */
public final class CurrentRequestsGraphQLDaggerModule$$ModuleAdapter extends ModuleAdapter<CurrentRequestsGraphQLDaggerModule> {
    private static final String[] INJECTS = new String[0];
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    /* JADX INFO: compiled from: CurrentRequestsGraphQLDaggerModule$$ModuleAdapter.java */
    public static final class ProvideRequestHistoryQueryMapperProvidesAdapter extends ProvidesBinding<RequestHistoryQueryMapper> implements Provider<RequestHistoryQueryMapper> {
        private final CurrentRequestsGraphQLDaggerModule module;

        public ProvideRequestHistoryQueryMapperProvidesAdapter(CurrentRequestsGraphQLDaggerModule currentRequestsGraphQLDaggerModule) {
            super("com.amazon.flex.scheduling.currentrequests.data.mapper.RequestHistoryQueryMapper", false, "com.amazon.flex.scheduling.currentrequests.dagger.CurrentRequestsGraphQLDaggerModule", "provideRequestHistoryQueryMapper");
            this.module = currentRequestsGraphQLDaggerModule;
            setLibrary(true);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // dagger.internal.ProvidesBinding, dagger.internal.Binding, javax.inject.Provider
        public RequestHistoryQueryMapper get() {
            return this.module.provideRequestHistoryQueryMapper();
        }
    }

    public CurrentRequestsGraphQLDaggerModule$$ModuleAdapter() {
        super(CurrentRequestsGraphQLDaggerModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    @Override // dagger.internal.ModuleAdapter
    public void getBindings(BindingsGroup bindingsGroup, CurrentRequestsGraphQLDaggerModule currentRequestsGraphQLDaggerModule) {
        bindingsGroup.contributeProvidesBinding("com.amazon.flex.scheduling.currentrequests.data.mapper.RequestHistoryQueryMapper", new ProvideRequestHistoryQueryMapperProvidesAdapter(currentRequestsGraphQLDaggerModule));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public CurrentRequestsGraphQLDaggerModule newModule() {
        return new CurrentRequestsGraphQLDaggerModule();
    }
}
