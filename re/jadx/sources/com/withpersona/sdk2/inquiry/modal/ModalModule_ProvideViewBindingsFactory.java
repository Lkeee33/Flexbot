package com.withpersona.sdk2.inquiry.modal;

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
public final class ModalModule_ProvideViewBindingsFactory implements Factory<Set<ViewFactory<?>>> {

    public static final class InstanceHolder {
        static final ModalModule_ProvideViewBindingsFactory INSTANCE = new ModalModule_ProvideViewBindingsFactory();

        private InstanceHolder() {
        }
    }

    public static ModalModule_ProvideViewBindingsFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Set<ViewFactory<?>> provideViewBindings() {
        return (Set) Preconditions.checkNotNullFromProvides(ModalModule.provideViewBindings());
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return provideViewBindings();
    }
}
