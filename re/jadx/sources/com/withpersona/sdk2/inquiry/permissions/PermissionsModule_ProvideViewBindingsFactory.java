package com.withpersona.sdk2.inquiry.permissions;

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
public final class PermissionsModule_ProvideViewBindingsFactory implements Factory<Set<ViewFactory<?>>> {

    public static final class InstanceHolder {
        static final PermissionsModule_ProvideViewBindingsFactory INSTANCE = new PermissionsModule_ProvideViewBindingsFactory();

        private InstanceHolder() {
        }
    }

    public static PermissionsModule_ProvideViewBindingsFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Set<ViewFactory<?>> provideViewBindings() {
        return (Set) Preconditions.checkNotNullFromProvides(PermissionsModule.provideViewBindings());
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return provideViewBindings();
    }
}
