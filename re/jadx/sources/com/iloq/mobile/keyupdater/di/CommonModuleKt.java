package com.iloq.mobile.keyupdater.di;

import androidx.datastore.core.DataStore;
import com.iloq.mobile.keyupdater.IloqMobileKeyUpdater;
import com.iloq.mobile.keyupdater.IloqMobileKeyUpdaterImpl;
import com.iloq.mobile.keyupdater.remote.ApiService;
import com.iloq.mobile.keyupdater.repository.PreferencesRepository;
import com.iloq.mobile.keyupdater.repository.PreferencesRepositoryImpl;
import com.iloq.mobile.keyupdater.repository.UrlRepository;
import com.iloq.mobile.keyupdater.repository.UrlRepositoryImpl;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.Kind;
import org.koin.core.instance.FactoryInstanceFactory;
import org.koin.core.instance.SingleInstanceFactory;
import org.koin.core.module.Module;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.StringQualifier;
import org.koin.core.registry.ScopeRegistry;
import org.koin.core.scope.Scope;
import org.koin.dsl.ModuleDSLKt;

/* JADX INFO: compiled from: CommonModule.kt */
/* JADX INFO: loaded from: classes15.dex */
public final class CommonModuleKt {
    private static final Module commonModule = ModuleDSLKt.module$default(false, new Function1<Module, Unit>() { // from class: com.iloq.mobile.keyupdater.di.CommonModuleKt$commonModule$1
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Module module) {
            Module module2 = module;
            Intrinsics.checkNotNullParameter(module2, "$this$module");
            AnonymousClass1 anonymousClass1 = new Function2<Scope, ParametersHolder, PreferencesRepository>() { // from class: com.iloq.mobile.keyupdater.di.CommonModuleKt$commonModule$1.1
                @Override // kotlin.jvm.functions.Function2
                public final PreferencesRepository invoke(Scope scope, ParametersHolder parametersHolder) {
                    Scope single = scope;
                    ParametersHolder it = parametersHolder;
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new PreferencesRepositoryImpl((DataStore) single.get(Reflection.getOrCreateKotlinClass(DataStore.class), null, null));
                }
            };
            ScopeRegistry.Companion.getClass();
            StringQualifier stringQualifier = ScopeRegistry.rootScopeQualifier;
            Kind kind = Kind.Singleton;
            BeanDefinition beanDefinition = new BeanDefinition(stringQualifier, Reflection.getOrCreateKotlinClass(PreferencesRepository.class), null, anonymousClass1, kind, CollectionsKt__CollectionsKt.emptyList());
            Intrinsics.checkNotNullParameter(beanDefinition, "beanDefinition");
            SingleInstanceFactory<?> factory = new SingleInstanceFactory<>(beanDefinition);
            module2.indexPrimaryType(factory);
            boolean z2 = module2._createdAtStart;
            if (z2) {
                module2.prepareForCreationAtStart(factory);
            }
            Intrinsics.checkNotNullParameter(module2, "module");
            Intrinsics.checkNotNullParameter(factory, "factory");
            AnonymousClass2 anonymousClass2 = new Function2<Scope, ParametersHolder, UrlRepository>() { // from class: com.iloq.mobile.keyupdater.di.CommonModuleKt$commonModule$1.2
                @Override // kotlin.jvm.functions.Function2
                public final UrlRepository invoke(Scope scope, ParametersHolder parametersHolder) {
                    Scope factory2 = scope;
                    ParametersHolder it = parametersHolder;
                    Intrinsics.checkNotNullParameter(factory2, "$this$factory");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new UrlRepositoryImpl((ApiService) factory2.get(Reflection.getOrCreateKotlinClass(ApiService.class), null, null), (PreferencesRepository) factory2.get(Reflection.getOrCreateKotlinClass(PreferencesRepository.class), null, null));
                }
            };
            BeanDefinition beanDefinition2 = new BeanDefinition(ScopeRegistry.rootScopeQualifier, Reflection.getOrCreateKotlinClass(UrlRepository.class), null, anonymousClass2, Kind.Factory, CollectionsKt__CollectionsKt.emptyList());
            Intrinsics.checkNotNullParameter(beanDefinition2, "beanDefinition");
            FactoryInstanceFactory factory2 = new FactoryInstanceFactory(beanDefinition2);
            module2.indexPrimaryType(factory2);
            Intrinsics.checkNotNullParameter(module2, "module");
            Intrinsics.checkNotNullParameter(factory2, "factory");
            AnonymousClass3 anonymousClass3 = new Function2<Scope, ParametersHolder, IloqMobileKeyUpdater>() { // from class: com.iloq.mobile.keyupdater.di.CommonModuleKt$commonModule$1.3
                @Override // kotlin.jvm.functions.Function2
                public final IloqMobileKeyUpdater invoke(Scope scope, ParametersHolder parametersHolder) {
                    Scope single = scope;
                    ParametersHolder it = parametersHolder;
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new IloqMobileKeyUpdaterImpl((UrlRepository) single.get(Reflection.getOrCreateKotlinClass(UrlRepository.class), null, null));
                }
            };
            BeanDefinition beanDefinition3 = new BeanDefinition(ScopeRegistry.rootScopeQualifier, Reflection.getOrCreateKotlinClass(IloqMobileKeyUpdater.class), null, anonymousClass3, kind, CollectionsKt__CollectionsKt.emptyList());
            Intrinsics.checkNotNullParameter(beanDefinition3, "beanDefinition");
            SingleInstanceFactory<?> factory3 = new SingleInstanceFactory<>(beanDefinition3);
            module2.indexPrimaryType(factory3);
            if (z2) {
                module2.prepareForCreationAtStart(factory3);
            }
            Intrinsics.checkNotNullParameter(module2, "module");
            Intrinsics.checkNotNullParameter(factory3, "factory");
            return Unit.INSTANCE;
        }
    }, 1, null);

    public static final Module getCommonModule() {
        return commonModule;
    }
}
