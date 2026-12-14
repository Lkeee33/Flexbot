package com.iloq.mobile.keyupdater.di;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.DataStore;
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler;
import androidx.datastore.preferences.PreferenceDataStoreFile;
import androidx.datastore.preferences.core.PreferenceDataStoreFactory;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesFactory;
import java.io.File;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import org.koin.android.ext.koin.ModuleExtKt;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.Kind;
import org.koin.core.instance.SingleInstanceFactory;
import org.koin.core.module.Module;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.registry.ScopeRegistry;
import org.koin.core.scope.Scope;
import org.koin.dsl.ModuleDSLKt;

/* JADX INFO: compiled from: DataStoreModule.kt */
/* JADX INFO: loaded from: classes15.dex */
public final class DataStoreModuleKt {
    private static final Module dataStoreModule = ModuleDSLKt.module$default(false, new Function1<Module, Unit>() { // from class: com.iloq.mobile.keyupdater.di.DataStoreModuleKt$dataStoreModule$1
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Module module) {
            Module module2 = module;
            Intrinsics.checkNotNullParameter(module2, "$this$module");
            AnonymousClass1 anonymousClass1 = new Function2<Scope, ParametersHolder, DataStore<Preferences>>() { // from class: com.iloq.mobile.keyupdater.di.DataStoreModuleKt$dataStoreModule$1.1
                @Override // kotlin.jvm.functions.Function2
                public final DataStore<Preferences> invoke(Scope scope, ParametersHolder parametersHolder) {
                    final Scope single = scope;
                    ParametersHolder it = parametersHolder;
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return PreferenceDataStoreFactory.create$default(PreferenceDataStoreFactory.INSTANCE, new ReplaceFileCorruptionHandler(new Function1<CorruptionException, Preferences>() { // from class: com.iloq.mobile.keyupdater.di.DataStoreModuleKt.dataStoreModule.1.1.1
                        @Override // kotlin.jvm.functions.Function1
                        public final Preferences invoke(CorruptionException corruptionException) {
                            CorruptionException it2 = corruptionException;
                            Intrinsics.checkNotNullParameter(it2, "it");
                            return PreferencesFactory.createEmpty();
                        }
                    }), (List) null, (CoroutineScope) null, new Function0<File>() { // from class: com.iloq.mobile.keyupdater.di.DataStoreModuleKt.dataStoreModule.1.1.2
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final File invoke() {
                            return PreferenceDataStoreFile.preferencesDataStoreFile(ModuleExtKt.androidContext(single), "iloqkeyupdatersettings");
                        }
                    }, 6, (Object) null);
                }
            };
            ScopeRegistry.Companion.getClass();
            BeanDefinition beanDefinition = new BeanDefinition(ScopeRegistry.rootScopeQualifier, Reflection.getOrCreateKotlinClass(DataStore.class), null, anonymousClass1, Kind.Singleton, CollectionsKt__CollectionsKt.emptyList());
            Intrinsics.checkNotNullParameter(beanDefinition, "beanDefinition");
            SingleInstanceFactory<?> factory = new SingleInstanceFactory<>(beanDefinition);
            module2.indexPrimaryType(factory);
            if (module2._createdAtStart) {
                module2.prepareForCreationAtStart(factory);
            }
            Intrinsics.checkNotNullParameter(module2, "module");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return Unit.INSTANCE;
        }
    }, 1, null);

    public static final Module getDataStoreModule() {
        return dataStoreModule;
    }
}
