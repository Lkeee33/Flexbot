package com.amazon.rabbit.brics.dependency;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.eva.core.ConsumerImpl$$ExternalSyntheticLambda12;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.scanner.CameraScanMetricsHelper;
import com.amazon.rabbit.brics.Router;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DependencyContext.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 -2\u00020\u0001:\t./01234-5B\u0015\b\u0000\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J=\u0010\r\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\u0004\u0018\u0001`\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ3\u0010\u0014\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0013\"\u0004\b\u0000\u0010\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J5\u0010\r\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0006\u0018\u00012\u0016\b\n\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\u0004\u0018\u0001`\u000bH\u0086\bø\u0001\u0000¢\u0006\u0004\b\r\u0010\u0016J;\u0010\r\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f2\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\u0004\u0018\u0001`\u000b¢\u0006\u0004\b\r\u0010\u0017J*\u0010\u0014\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0013\"\u0006\b\u0000\u0010\u0006\u0018\u00012\b\b\u0002\u0010\u0019\u001a\u00020\u0018H\u0086\b¢\u0006\u0004\b\u0014\u0010\u001aJ3\u0010\u0014\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0013\"\u0004\b\u0000\u0010\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f2\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0014\u0010\u001bJA\u0010 \u001a\u00020\u001f\"\u0006\b\u0000\u0010\u0006\u0018\u00012$\b\b\u0010\u001e\u001a\u001e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00000\u001cj\b\u0012\u0004\u0012\u00028\u0000`\u001dH\u0086\bø\u0001\u0000¢\u0006\u0004\b \u0010!JE\u0010 \u001a\u00020\u001f\"\u0004\b\u0000\u0010\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f2\"\u0010\u001e\u001a\u001e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00000\u001cj\b\u0012\u0004\u0012\u00028\u0000`\u001d¢\u0006\u0004\b \u0010\"JA\u0010#\u001a\u00020\u001f\"\u0006\b\u0000\u0010\u0006\u0018\u00012$\b\b\u0010\u001e\u001a\u001e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00000\u001cj\b\u0012\u0004\u0012\u00028\u0000`\u001dH\u0086\bø\u0001\u0000¢\u0006\u0004\b#\u0010!JE\u0010#\u001a\u00020\u001f\"\u0004\b\u0000\u0010\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f2\"\u0010\u001e\u001a\u001e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00000\u001cj\b\u0012\u0004\u0012\u00028\u0000`\u001d¢\u0006\u0004\b#\u0010\"JQ\u0010%\u001a\u00020\u001f\"\u0006\b\u0000\u0010\u0006\u0018\u00012\u000e\b\n\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00110\t2$\b\b\u0010\u001e\u001a\u001e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00000\u001cj\b\u0012\u0004\u0012\u00028\u0000`\u001dH\u0086\bø\u0001\u0000¢\u0006\u0004\b%\u0010&JU\u0010%\u001a\u00020\u001f\"\u0004\b\u0000\u0010\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f2\u000e\b\u0002\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00110\t2\"\u0010\u001e\u001a\u001e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00000\u001cj\b\u0012\u0004\u0012\u00028\u0000`\u001d¢\u0006\u0004\b%\u0010'R\u0018\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010(R(\u0010+\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0012\b\u0012\u0006\u0012\u0002\b\u00030*0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00066"}, d2 = {"Lcom/amazon/rabbit/brics/dependency/DependencyContext;", "", "Lcom/amazon/rabbit/brics/Router;", "router", "<init>", "(Lcom/amazon/rabbit/brics/Router;)V", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/amazon/rabbit/brics/dependency/DependencyContext$Binding;", "binding", "Lkotlin/Function0;", "Lcom/amazon/rabbit/brics/dependency/Parameters;", "Lcom/amazon/rabbit/brics/dependency/DependencyParameters;", "parameters", "get", "(Lcom/amazon/rabbit/brics/dependency/DependencyContext$Binding;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Ljava/lang/Class;", "clazz", "", "includeChildren", "", "setOf", "(Ljava/lang/Class;Z)Ljava/util/Set;", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "(Ljava/lang/Class;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Lcom/amazon/rabbit/brics/dependency/DependencyContext$DependencyFlags;", "flags", "(Lcom/amazon/rabbit/brics/dependency/DependencyContext$DependencyFlags;)Ljava/util/Set;", "(Ljava/lang/Class;Lcom/amazon/rabbit/brics/dependency/DependencyContext$DependencyFlags;)Ljava/util/Set;", "Lkotlin/Function2;", "Lcom/amazon/rabbit/brics/dependency/DependencyFactory;", "initializer", "", "factory", "(Lkotlin/jvm/functions/Function2;)V", "(Ljava/lang/Class;Lkotlin/jvm/functions/Function2;)V", "singleton", "isValid", "intoSet", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V", "(Ljava/lang/Class;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V", "Lcom/amazon/rabbit/brics/Router;", "", "Lcom/amazon/rabbit/brics/dependency/DependencyContext$Provider;", "bindings", "Ljava/util/Map;", "Companion", "BindingType", "Binding", "Provider", "FactoryProvider", "SingletonProvider", "SetProvider", "ValidProvider", "DependencyFlags", "RabbitAndroidBrics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DependencyContext {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Map<Binding<?>, Provider<?>> bindings;
    private final Router<?> router;

    /* JADX INFO: compiled from: DependencyContext.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001f\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J)\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/brics/dependency/DependencyContext$Binding;", ExifInterface.GPS_DIRECTION_TRUE, "", "clazz", "Ljava/lang/Class;", "bindingType", "Lcom/amazon/rabbit/brics/dependency/DependencyContext$BindingType;", "<init>", "(Ljava/lang/Class;Lcom/amazon/rabbit/brics/dependency/DependencyContext$BindingType;)V", "getClazz", "()Ljava/lang/Class;", "getBindingType", "()Lcom/amazon/rabbit/brics/dependency/DependencyContext$BindingType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidBrics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Binding<T> {
        private final BindingType bindingType;
        private final Class<T> clazz;

        public Binding(Class<T> clazz, BindingType bindingType) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            Intrinsics.checkNotNullParameter(bindingType, "bindingType");
            this.clazz = clazz;
            this.bindingType = bindingType;
        }

        public /* synthetic */ Binding(Class cls, BindingType bindingType, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(cls, (i2 & 2) != 0 ? BindingType.SINGLE : bindingType);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Binding copy$default(Binding binding, Class cls, BindingType bindingType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                cls = binding.clazz;
            }
            if ((i2 & 2) != 0) {
                bindingType = binding.bindingType;
            }
            return binding.copy(cls, bindingType);
        }

        public final Class<T> component1() {
            return this.clazz;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final BindingType getBindingType() {
            return this.bindingType;
        }

        public final Binding<T> copy(Class<T> clazz, BindingType bindingType) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            Intrinsics.checkNotNullParameter(bindingType, "bindingType");
            return new Binding<>(clazz, bindingType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Binding)) {
                return false;
            }
            Binding binding = (Binding) other;
            return Intrinsics.areEqual(this.clazz, binding.clazz) && this.bindingType == binding.bindingType;
        }

        public final BindingType getBindingType() {
            return this.bindingType;
        }

        public final Class<T> getClazz() {
            return this.clazz;
        }

        public int hashCode() {
            return this.bindingType.hashCode() + (this.clazz.hashCode() * 31);
        }

        public String toString() {
            return "Binding(clazz=" + this.clazz + ", bindingType=" + this.bindingType + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: DependencyContext.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/brics/dependency/DependencyContext$BindingType;", "", "<init>", "(Ljava/lang/String;I)V", CameraScanMetricsHelper.SCANNER_TYPE_SINGLE, "MULTI", "RabbitAndroidBrics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum BindingType {
        SINGLE,
        MULTI;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<BindingType> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: DependencyContext.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\u0004\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u00062\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00060\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00060\fH\u0002J6\u0010\r\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u00062\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00060\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00060\fH\u0002¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/brics/dependency/DependencyContext$Companion;", "", "<init>", "()V", "parentSetOf", "", ExifInterface.GPS_DIRECTION_TRUE, "router", "Lcom/amazon/rabbit/brics/Router;", "binding", "Lcom/amazon/rabbit/brics/dependency/DependencyContext$Binding;", "set", "", "childSetOf", "RabbitAndroidBrics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final <T> void childSetOf(Router<?> router, Binding<T> binding, Set<T> set) {
            Set set2;
            Map map;
            for (Router<?> router2 : router.getChildren$RabbitAndroidBrics_release()) {
                DependencyContext dependencyContext = (DependencyContext) router2.getExtensionData(DependencyContext.class);
                Provider provider = (dependencyContext == null || (map = dependencyContext.bindings) == null) ? null : (Provider) map.get(binding);
                SetProvider setProvider = provider instanceof SetProvider ? (SetProvider) provider : null;
                if (setProvider != null && (set2 = (Set) Provider.get$default(setProvider, null, 1, null)) != null) {
                    set.addAll(set2);
                }
                DependencyContext.INSTANCE.childSetOf(router2, binding, set);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final <T> void parentSetOf(Router<?> router, Binding<T> binding, Set<T> set) {
            Set set2;
            Map map;
            DependencyContext dependencyContext = (DependencyContext) router.getExtensionData(DependencyContext.class);
            Provider provider = (dependencyContext == null || (map = dependencyContext.bindings) == null) ? null : (Provider) map.get(binding);
            SetProvider setProvider = provider instanceof SetProvider ? (SetProvider) provider : null;
            if (setProvider != null && (set2 = (Set) Provider.get$default(setProvider, null, 1, null)) != null) {
                set.addAll(set2);
            }
            Router<?> parent$RabbitAndroidBrics_release = router.getParent$RabbitAndroidBrics_release();
            if (parent$RabbitAndroidBrics_release != null) {
                DependencyContext.INSTANCE.parentSetOf(parent$RabbitAndroidBrics_release, binding, set);
            }
        }
    }

    /* JADX INFO: compiled from: DependencyContext.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/brics/dependency/DependencyContext$DependencyFlags;", "", "<init>", "(Ljava/lang/String;I)V", "INCLUDE_PARENT", "INCLUDE_CHILDREN", "INCLUDE_ALL", "RabbitAndroidBrics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum DependencyFlags {
        INCLUDE_PARENT,
        INCLUDE_CHILDREN,
        INCLUDE_ALL;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<DependencyFlags> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: DependencyContext.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0092\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B+\u0012\"\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0003j\b\u0012\u0004\u0012\u00028\u0000`\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\r\u001a\u00028\u00002\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0018\u00010\nj\u0004\u0018\u0001`\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR0\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0003j\b\u0012\u0004\u0012\u00028\u0000`\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/brics/dependency/DependencyContext$FactoryProvider;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/amazon/rabbit/brics/dependency/DependencyContext$Provider;", "Lkotlin/Function2;", "Lcom/amazon/rabbit/brics/dependency/DependencyContext;", "Lcom/amazon/rabbit/brics/dependency/Parameters;", "Lcom/amazon/rabbit/brics/dependency/DependencyFactory;", "initializer", "<init>", "(Lcom/amazon/rabbit/brics/dependency/DependencyContext;Lkotlin/jvm/functions/Function2;)V", "Lkotlin/Function0;", "Lcom/amazon/rabbit/brics/dependency/DependencyParameters;", "parameters", "get", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Lkotlin/jvm/functions/Function2;", "RabbitAndroidBrics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public class FactoryProvider<T> implements Provider<T> {
        private final Function2<DependencyContext, Parameters, T> initializer;
        final /* synthetic */ DependencyContext this$0;

        /* JADX WARN: Multi-variable type inference failed */
        public FactoryProvider(DependencyContext dependencyContext, Function2<? super DependencyContext, ? super Parameters, ? extends T> initializer) {
            Intrinsics.checkNotNullParameter(initializer, "initializer");
            this.this$0 = dependencyContext;
            this.initializer = initializer;
        }

        @Override // com.amazon.rabbit.brics.dependency.DependencyContext.Provider
        public T get(Function0<Parameters> parameters) {
            Parameters none;
            Function2<DependencyContext, Parameters, T> function2 = this.initializer;
            DependencyContext dependencyContext = this.this$0;
            if (parameters == null || (none = parameters.invoke()) == null) {
                none = Parameters.INSTANCE.getNONE();
            }
            return function2.invoke(dependencyContext, none);
        }
    }

    /* JADX INFO: compiled from: DependencyContext.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bb\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J%\u0010\u0003\u001a\u00028\u00002\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u0007H&¢\u0006\u0002\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/brics/dependency/DependencyContext$Provider;", ExifInterface.GPS_DIRECTION_TRUE, "", "get", "parameters", "Lkotlin/Function0;", "Lcom/amazon/rabbit/brics/dependency/Parameters;", "Lcom/amazon/rabbit/brics/dependency/DependencyParameters;", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "RabbitAndroidBrics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Provider<T> {

        /* JADX INFO: compiled from: DependencyContext.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class DefaultImpls {
        }

        /* JADX WARN: Multi-variable type inference failed */
        static /* synthetic */ Object get$default(Provider provider, Function0 function0, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: get");
            }
            if ((i2 & 1) != 0) {
                function0 = null;
            }
            return provider.get(function0);
        }

        T get(Function0<Parameters> parameters);
    }

    /* JADX INFO: compiled from: DependencyContext.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J?\u0010\u000f\u001a\u00020\u000e2\"\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0006j\b\u0012\u0004\u0012\u00028\u0000`\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\b\u0018\u00010\u000bj\u0004\u0018\u0001`\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/brics/dependency/DependencyContext$SetProvider;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/amazon/rabbit/brics/dependency/DependencyContext$Provider;", "", "<init>", "(Lcom/amazon/rabbit/brics/dependency/DependencyContext;)V", "Lkotlin/Function2;", "Lcom/amazon/rabbit/brics/dependency/DependencyContext;", "Lcom/amazon/rabbit/brics/dependency/Parameters;", "Lcom/amazon/rabbit/brics/dependency/DependencyFactory;", "initializer", "Lkotlin/Function0;", "", "isValid", "", "add", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "Lcom/amazon/rabbit/brics/dependency/DependencyParameters;", "parameters", "get", "(Lkotlin/jvm/functions/Function0;)Ljava/util/Set;", "", "Lcom/amazon/rabbit/brics/dependency/DependencyContext$ValidProvider;", "providers", "Ljava/util/Set;", "RabbitAndroidBrics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class SetProvider<T> implements Provider<Set<? extends T>> {
        private final Set<ValidProvider<T>> providers = new LinkedHashSet();

        public SetProvider() {
        }

        public final void add(Function2<? super DependencyContext, ? super Parameters, ? extends T> initializer, Function0<Boolean> isValid) {
            Intrinsics.checkNotNullParameter(initializer, "initializer");
            Intrinsics.checkNotNullParameter(isValid, "isValid");
            this.providers.add(new ValidProvider<>(new SingletonProvider(DependencyContext.this, initializer), isValid));
        }

        @Override // com.amazon.rabbit.brics.dependency.DependencyContext.Provider
        public /* bridge */ /* synthetic */ Object get(Function0 function0) {
            return get((Function0<Parameters>) function0);
        }

        @Override // com.amazon.rabbit.brics.dependency.DependencyContext.Provider
        public Set<T> get(Function0<Parameters> parameters) {
            Set<ValidProvider<T>> set = this.providers;
            ArrayList arrayList = new ArrayList();
            for (T t2 : set) {
                if (((ValidProvider) t2).isValid().invoke().booleanValue()) {
                    arrayList.add(t2);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator<T> it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(Provider.get$default(((ValidProvider) it.next()).getProvider(), null, 1, null));
            }
            return CollectionsKt___CollectionsKt.toSet(arrayList2);
        }
    }

    /* JADX INFO: compiled from: DependencyContext.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\f\u0012\u0004\u0012\u00028\u00000\u0002R\u00020\u0003B+\u0012\"\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0004j\b\u0012\u0004\u0012\u00028\u0000`\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\r\u001a\u00028\u00002\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0018\u00010\nj\u0004\u0018\u0001`\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u000f\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/brics/dependency/DependencyContext$SingletonProvider;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/amazon/rabbit/brics/dependency/DependencyContext$FactoryProvider;", "Lcom/amazon/rabbit/brics/dependency/DependencyContext;", "Lkotlin/Function2;", "Lcom/amazon/rabbit/brics/dependency/Parameters;", "Lcom/amazon/rabbit/brics/dependency/DependencyFactory;", "initializer", "<init>", "(Lcom/amazon/rabbit/brics/dependency/DependencyContext;Lkotlin/jvm/functions/Function2;)V", "Lkotlin/Function0;", "Lcom/amazon/rabbit/brics/dependency/DependencyParameters;", "parameters", "get", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "singleton", "Ljava/lang/Object;", "RabbitAndroidBrics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class SingletonProvider<T> extends FactoryProvider<T> {
        private T singleton;
        final /* synthetic */ DependencyContext this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SingletonProvider(DependencyContext dependencyContext, Function2<? super DependencyContext, ? super Parameters, ? extends T> initializer) {
            super(dependencyContext, initializer);
            Intrinsics.checkNotNullParameter(initializer, "initializer");
            this.this$0 = dependencyContext;
        }

        @Override // com.amazon.rabbit.brics.dependency.DependencyContext.FactoryProvider, com.amazon.rabbit.brics.dependency.DependencyContext.Provider
        public T get(Function0<Parameters> parameters) {
            T t2 = this.singleton;
            if (t2 != null) {
                return t2;
            }
            T t3 = (T) super.get(parameters);
            this.singleton = t3;
            return t3;
        }
    }

    /* JADX INFO: compiled from: DependencyContext.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B#\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J/\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/brics/dependency/DependencyContext$ValidProvider;", ExifInterface.GPS_DIRECTION_TRUE, "", "provider", "Lcom/amazon/rabbit/brics/dependency/DependencyContext$Provider;", "isValid", "Lkotlin/Function0;", "", "<init>", "(Lcom/amazon/rabbit/brics/dependency/DependencyContext$Provider;Lkotlin/jvm/functions/Function0;)V", "getProvider", "()Lcom/amazon/rabbit/brics/dependency/DependencyContext$Provider;", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitAndroidBrics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ValidProvider<T> {
        private final Function0<Boolean> isValid;
        private final Provider<T> provider;

        public ValidProvider(Provider<T> provider, Function0<Boolean> isValid) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            Intrinsics.checkNotNullParameter(isValid, "isValid");
            this.provider = provider;
            this.isValid = isValid;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ValidProvider copy$default(ValidProvider validProvider, Provider provider, Function0 function0, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                provider = validProvider.provider;
            }
            if ((i2 & 2) != 0) {
                function0 = validProvider.isValid;
            }
            return validProvider.copy(provider, function0);
        }

        public final Provider<T> component1() {
            return this.provider;
        }

        public final Function0<Boolean> component2() {
            return this.isValid;
        }

        public final ValidProvider<T> copy(Provider<T> provider, Function0<Boolean> isValid) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            Intrinsics.checkNotNullParameter(isValid, "isValid");
            return new ValidProvider<>(provider, isValid);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ValidProvider)) {
                return false;
            }
            ValidProvider validProvider = (ValidProvider) other;
            return Intrinsics.areEqual(this.provider, validProvider.provider) && Intrinsics.areEqual(this.isValid, validProvider.isValid);
        }

        public final Provider<T> getProvider() {
            return this.provider;
        }

        public int hashCode() {
            return this.isValid.hashCode() + (this.provider.hashCode() * 31);
        }

        public final Function0<Boolean> isValid() {
            return this.isValid;
        }

        public String toString() {
            return "ValidProvider(provider=" + this.provider + ", isValid=" + this.isValid + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    public DependencyContext(Router<?> router) {
        Intrinsics.checkNotNullParameter(router, "router");
        this.router = router;
        this.bindings = new LinkedHashMap();
    }

    private final <T> T get(Binding<T> binding, Function0<Parameters> parameters) {
        T t2;
        Provider<?> provider = this.bindings.get(binding);
        Provider<?> provider2 = provider instanceof Provider ? provider : null;
        if (provider2 != null && (t2 = (T) provider2.get(parameters)) != null) {
            return t2;
        }
        DependencyContext parentContext = DependencyContextKt.getParentContext(this.router);
        if (parentContext != null) {
            return (T) parentContext.get(binding, parameters);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object get$default(DependencyContext dependencyContext, Binding binding, Function0 function0, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            function0 = null;
        }
        return dependencyContext.get(binding, (Function0<Parameters>) function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object get$default(DependencyContext dependencyContext, Class cls, Function0 function0, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            function0 = null;
        }
        return dependencyContext.get(cls, (Function0<Parameters>) function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object get$default(DependencyContext dependencyContext, Function0 function0, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            function0 = null;
        }
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        return dependencyContext.get(Object.class, (Function0<Parameters>) function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void intoSet$default(DependencyContext dependencyContext, Class cls, Function0 function0, Function2 function2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            function0 = new ConsumerImpl$$ExternalSyntheticLambda12(9);
        }
        dependencyContext.intoSet(cls, function0, function2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void intoSet$default(DependencyContext dependencyContext, Function0 isValid, Function2 initializer, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            isValid = new Function0<Boolean>() { // from class: com.amazon.rabbit.brics.dependency.DependencyContext.intoSet.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final Boolean invoke() {
                    return Boolean.TRUE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(isValid, "isValid");
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        dependencyContext.intoSet(Object.class, isValid, initializer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean intoSet$lambda$0() {
        return true;
    }

    private final <T> Set<T> setOf(Class<T> clazz, boolean includeChildren) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Binding binding = new Binding(clazz, BindingType.MULTI);
        Companion companion = INSTANCE;
        companion.parentSetOf(this.router, binding, linkedHashSet);
        if (includeChildren) {
            companion.childSetOf(this.router, binding, linkedHashSet);
        }
        return linkedHashSet;
    }

    public static /* synthetic */ Set setOf$default(DependencyContext dependencyContext, DependencyFlags flags, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            flags = DependencyFlags.INCLUDE_PARENT;
        }
        Intrinsics.checkNotNullParameter(flags, "flags");
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        return dependencyContext.setOf(Object.class, flags);
    }

    public static /* synthetic */ Set setOf$default(DependencyContext dependencyContext, Class cls, DependencyFlags dependencyFlags, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            dependencyFlags = DependencyFlags.INCLUDE_PARENT;
        }
        return dependencyContext.setOf(cls, dependencyFlags);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> void factory(Class<T> clazz, Function2<? super DependencyContext, ? super Parameters, ? extends T> initializer) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        this.bindings.put(new Binding<>(clazz, null, 2, 0 == true ? 1 : 0), new FactoryProvider(this, initializer));
    }

    public final /* synthetic */ <T> void factory(Function2<? super DependencyContext, ? super Parameters, ? extends T> initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        factory(Object.class, initializer);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> T get(Class<T> clazz, Function0<Parameters> parameters) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) get(new Binding<>(clazz, null, 2, 0 == true ? 1 : 0), parameters);
    }

    public final /* synthetic */ <T> T get(Function0<Parameters> parameters) {
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        return (T) get(Object.class, parameters);
    }

    public final <T> void intoSet(Class<T> clazz, Function0<Boolean> isValid, Function2<? super DependencyContext, ? super Parameters, ? extends T> initializer) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(isValid, "isValid");
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        Binding<?> binding = new Binding<>(clazz, BindingType.MULTI);
        Provider<?> provider = this.bindings.get(binding);
        SetProvider setProvider = provider instanceof SetProvider ? (SetProvider) provider : null;
        if (setProvider == null) {
            setProvider = new SetProvider();
            this.bindings.put(binding, setProvider);
        }
        setProvider.add(initializer, isValid);
    }

    public final /* synthetic */ <T> void intoSet(Function0<Boolean> isValid, Function2<? super DependencyContext, ? super Parameters, ? extends T> initializer) {
        Intrinsics.checkNotNullParameter(isValid, "isValid");
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        intoSet(Object.class, isValid, initializer);
    }

    public final /* synthetic */ <T> Set<T> setOf(DependencyFlags flags) {
        Intrinsics.checkNotNullParameter(flags, "flags");
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        return setOf(Object.class, flags);
    }

    public final <T> Set<T> setOf(Class<T> clazz, DependencyFlags flags) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(flags, "flags");
        if (flags == DependencyFlags.INCLUDE_ALL) {
            return DependencyContextKt.context(this.router.getRoot$RabbitAndroidBrics_release()).setOf(clazz, DependencyFlags.INCLUDE_CHILDREN);
        }
        return setOf(clazz, flags == DependencyFlags.INCLUDE_CHILDREN);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> void singleton(Class<T> clazz, Function2<? super DependencyContext, ? super Parameters, ? extends T> initializer) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        this.bindings.put(new Binding<>(clazz, null, 2, 0 == true ? 1 : 0), new SingletonProvider(this, initializer));
    }

    public final /* synthetic */ <T> void singleton(Function2<? super DependencyContext, ? super Parameters, ? extends T> initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        singleton(Object.class, initializer);
    }
}
