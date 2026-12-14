package com.withpersona.sdk2.inquiry.sandbox;

import com.squareup.workflow1.ui.ViewFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import java.util.Set;

/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class SandboxModule_ProvideViewBindingsFactory implements Factory<Set<ViewFactory<?>>> {

    public static final class InstanceHolder {
        static final SandboxModule_ProvideViewBindingsFactory INSTANCE = new SandboxModule_ProvideViewBindingsFactory();

        private InstanceHolder() {
        }
    }

    public static SandboxModule_ProvideViewBindingsFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Set<ViewFactory<?>> provideViewBindings() {
        return (Set) Preconditions.checkNotNullFromProvides(SandboxModule.provideViewBindings());
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return provideViewBindings();
    }
}
