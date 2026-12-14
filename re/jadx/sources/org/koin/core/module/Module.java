package org.koin.core.module;

import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.Kind;
import org.koin.core.definition.KoinDefinition;
import org.koin.core.instance.FactoryInstanceFactory;
import org.koin.core.instance.InstanceFactory;
import org.koin.core.instance.SingleInstanceFactory;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.qualifier.StringQualifier;
import org.koin.core.registry.ScopeRegistry;
import org.koin.ext.KClassExtKt;
import org.koin.mp.KoinPlatformTools;
import org.koin.mp.KoinPlatformTools_jvmKt;

/* JADX INFO: compiled from: Module.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001R \u0010\u0003\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006RL\u0010\u000e\u001a.\u0012\b\u0012\u00060\nj\u0002`\u000b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f0\tj\u0016\u0012\b\u0012\u00060\nj\u0002`\u000b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f`\r8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u0012\u0004\b\u0012\u0010\b\u001a\u0004\b\u0010\u0010\u0011R0\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0013j\b\u0012\u0004\u0012\u00020\u0014`\u00158\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u0012\u0004\b\u001a\u0010\b\u001a\u0004\b\u0018\u0010\u0019R&\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00000\u001b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u0012\u0004\b \u0010\b\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lorg/koin/core/module/Module;", "", "", "_createdAtStart", "Z", "get_createdAtStart", "()Z", "get_createdAtStart$annotations", "()V", "Ljava/util/LinkedHashMap;", "", "Lorg/koin/core/definition/IndexKey;", "Lorg/koin/core/instance/InstanceFactory;", "Lkotlin/collections/LinkedHashMap;", "mappings", "Ljava/util/LinkedHashMap;", "getMappings", "()Ljava/util/LinkedHashMap;", "getMappings$annotations", "Ljava/util/LinkedHashSet;", "Lorg/koin/core/qualifier/Qualifier;", "Lkotlin/collections/LinkedHashSet;", "scopes", "Ljava/util/LinkedHashSet;", "getScopes", "()Ljava/util/LinkedHashSet;", "getScopes$annotations", "", "includedModules", "Ljava/util/List;", "getIncludedModules", "()Ljava/util/List;", "getIncludedModules$annotations", "koin-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Module {
    public final boolean _createdAtStart;
    public final LinkedHashSet<SingleInstanceFactory<?>> eagerInstances;
    public final String id;
    public final ArrayList includedModules;
    public final LinkedHashMap<String, InstanceFactory<?>> mappings;
    public final LinkedHashSet<Qualifier> scopes;

    public Module() {
        this(false);
    }

    public Module(boolean z2) {
        this._createdAtStart = z2;
        this.id = KoinPlatformTools_jvmKt.generateId(KoinPlatformTools.INSTANCE);
        this.eagerInstances = new LinkedHashSet<>();
        this.mappings = new LinkedHashMap<>();
        this.scopes = new LinkedHashSet<>();
        this.includedModules = new ArrayList();
    }

    public static KoinDefinition factory$default(Module module, Qualifier qualifier, Function2 definition, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            qualifier = null;
        }
        Intrinsics.checkNotNullParameter(definition, "definition");
        ScopeRegistry.Companion.getClass();
        StringQualifier stringQualifier = ScopeRegistry.rootScopeQualifier;
        Kind kind = Kind.Factory;
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        BeanDefinition beanDefinition = new BeanDefinition(stringQualifier, Reflection.getOrCreateKotlinClass(Object.class), qualifier, definition, kind, listEmptyList);
        Intrinsics.checkNotNullParameter(beanDefinition, "beanDefinition");
        FactoryInstanceFactory factoryInstanceFactory = new FactoryInstanceFactory(beanDefinition);
        module.indexPrimaryType(factoryInstanceFactory);
        return new KoinDefinition(module, factoryInstanceFactory);
    }

    public static KoinDefinition factory$default(Module module, Qualifier qualifier, Function2 definition, Qualifier scopeQualifier, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            qualifier = null;
        }
        Intrinsics.checkNotNullParameter(definition, "definition");
        Intrinsics.checkNotNullParameter(scopeQualifier, "scopeQualifier");
        Kind kind = Kind.Factory;
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        BeanDefinition beanDefinition = new BeanDefinition(scopeQualifier, Reflection.getOrCreateKotlinClass(Object.class), qualifier, definition, kind, listEmptyList);
        Intrinsics.checkNotNullParameter(beanDefinition, "beanDefinition");
        FactoryInstanceFactory factoryInstanceFactory = new FactoryInstanceFactory(beanDefinition);
        module.indexPrimaryType(factoryInstanceFactory);
        return new KoinDefinition(module, factoryInstanceFactory);
    }

    public static /* synthetic */ void getIncludedModules$annotations() {
    }

    public static /* synthetic */ void getMappings$annotations() {
    }

    public static /* synthetic */ void getScopes$annotations() {
    }

    public static /* synthetic */ void get_createdAtStart$annotations() {
    }

    public static KoinDefinition single$default(Module module, Qualifier qualifier, boolean z2, Function2 definition, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            qualifier = null;
        }
        Qualifier qualifier2 = qualifier;
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        Intrinsics.checkNotNullParameter(definition, "definition");
        ScopeRegistry.Companion.getClass();
        StringQualifier stringQualifier = ScopeRegistry.rootScopeQualifier;
        Kind kind = Kind.Singleton;
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        BeanDefinition beanDefinition = new BeanDefinition(stringQualifier, Reflection.getOrCreateKotlinClass(Object.class), qualifier2, definition, kind, listEmptyList);
        Intrinsics.checkNotNullParameter(beanDefinition, "beanDefinition");
        SingleInstanceFactory<?> singleInstanceFactory = new SingleInstanceFactory<>(beanDefinition);
        module.indexPrimaryType(singleInstanceFactory);
        if (z2 || module._createdAtStart) {
            module.prepareForCreationAtStart(singleInstanceFactory);
        }
        return new KoinDefinition(module, singleInstanceFactory);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Module)) {
            return false;
        }
        return Intrinsics.areEqual(this.id, ((Module) obj).id);
    }

    public final int hashCode() {
        return this.id.hashCode();
    }

    public final void indexPrimaryType(InstanceFactory<?> instanceFactory) {
        String value;
        Intrinsics.checkNotNullParameter(instanceFactory, "instanceFactory");
        BeanDefinition<?> beanDefinition = instanceFactory.beanDefinition;
        KClass<?> kClass = beanDefinition.primaryType;
        Qualifier qualifier = beanDefinition.qualifier;
        Qualifier qualifier2 = beanDefinition.scopeQualifier;
        StringBuilder sb = new StringBuilder();
        sb.append(KClassExtKt.getFullName(kClass));
        sb.append(AbstractJsonLexerKt.COLON);
        if (qualifier == null || (value = qualifier.getValue()) == null) {
            value = "";
        }
        sb.append(value);
        sb.append(AbstractJsonLexerKt.COLON);
        sb.append(qualifier2);
        saveMapping(instanceFactory, sb.toString());
    }

    public final void indexSecondaryTypes(InstanceFactory<?> instanceFactory) {
        String value;
        Intrinsics.checkNotNullParameter(instanceFactory, "instanceFactory");
        BeanDefinition<?> beanDefinition = instanceFactory.beanDefinition;
        Iterator<T> it = beanDefinition.secondaryTypes.iterator();
        while (it.hasNext()) {
            KClass kClass = (KClass) it.next();
            Qualifier qualifier = beanDefinition.qualifier;
            Qualifier qualifier2 = beanDefinition.scopeQualifier;
            StringBuilder sb = new StringBuilder();
            sb.append(KClassExtKt.getFullName(kClass));
            sb.append(AbstractJsonLexerKt.COLON);
            if (qualifier == null || (value = qualifier.getValue()) == null) {
                value = "";
            }
            sb.append(value);
            sb.append(AbstractJsonLexerKt.COLON);
            sb.append(qualifier2);
            saveMapping(instanceFactory, sb.toString());
        }
    }

    public final void prepareForCreationAtStart(SingleInstanceFactory<?> instanceFactory) {
        Intrinsics.checkNotNullParameter(instanceFactory, "instanceFactory");
        this.eagerInstances.add(instanceFactory);
    }

    public final void saveMapping(InstanceFactory factory, String mapping) {
        Intrinsics.checkNotNullParameter(mapping, "mapping");
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.mappings.put(mapping, factory);
    }
}
