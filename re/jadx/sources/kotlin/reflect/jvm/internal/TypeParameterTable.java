package kotlin.reflect.jvm.internal;

import com.amazon.flex.scheduling.offers.offerdetails.OfferGroupMetricKeys;
import com.google.crypto.tink.mac.AesCmacKeyManager$$ExternalSyntheticLambda0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.KVariance;
import kotlin.reflect.jvm.internal.impl.km.Attributes;
import kotlin.reflect.jvm.internal.impl.km.KmType;
import kotlin.reflect.jvm.internal.impl.km.KmTypeParameter;

/* JADX INFO: compiled from: ConvertFromMetadata.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class TypeParameterTable {
    public static final Companion Companion = new Companion(0);
    public static final TypeParameterTable EMPTY = new TypeParameterTable(CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), null);
    public final Map<Integer, KTypeParameter> map;
    public final List<KTypeParameterImpl> ownTypeParameters;
    public final TypeParameterTable parent;

    /* JADX INFO: compiled from: ConvertFromMetadata.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lkotlin/reflect/jvm/internal/TypeParameterTable$Companion;", "", "<init>", "()V", "Lkotlin/reflect/jvm/internal/TypeParameterTable;", OfferGroupMetricKeys.EMPTY, "Lkotlin/reflect/jvm/internal/TypeParameterTable;", "kotlin-reflection"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r3v4 */
        /* JADX WARN: Type inference failed for: r3v6, types: [java.util.List] */
        public static TypeParameterTable create(List kmTypeParameters, TypeParameterTable typeParameterTable, KTypeParameterOwnerImpl container, ClassLoader classLoader) {
            Intrinsics.checkNotNullParameter(kmTypeParameters, "kmTypeParameters");
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(classLoader, "classLoader");
            List<KmTypeParameter> list = kmTypeParameters;
            ArrayList<KTypeParameterImpl> arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (KmTypeParameter kmTypeParameter : list) {
                String name = kmTypeParameter.getName();
                KVariance kVariance = ConvertFromMetadataKt.toKVariance(kmTypeParameter.getVariance());
                Attributes.isReified(kmTypeParameter);
                arrayList.add(new KTypeParameterImpl(container, name, kVariance));
            }
            Iterable<IndexedValue> iterableWithIndex = CollectionsKt___CollectionsKt.withIndex(list);
            LinkedHashMap linkedHashMap = new LinkedHashMap(AesCmacKeyManager$$ExternalSyntheticLambda0.m(iterableWithIndex, 10, 16));
            for (IndexedValue indexedValue : iterableWithIndex) {
                Pair pair = TuplesKt.to(Integer.valueOf(((KmTypeParameter) indexedValue.value).getId()), arrayList.get(indexedValue.index));
                linkedHashMap.put(pair.first, pair.second);
            }
            TypeParameterTable typeParameterTable2 = new TypeParameterTable(arrayList, linkedHashMap, typeParameterTable);
            int i2 = 0;
            for (KTypeParameterImpl kTypeParameterImpl : arrayList) {
                int i3 = i2 + 1;
                List<KmType> upperBounds = ((KmTypeParameter) kmTypeParameters.get(i2)).getUpperBounds();
                ?? arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(upperBounds, 10));
                Iterator it = upperBounds.iterator();
                while (it.hasNext()) {
                    ClassLoader classLoader2 = classLoader;
                    arrayList2.add(ConvertFromMetadataKt.toKType$default((KmType) it.next(), classLoader2, typeParameterTable2, null, 4, null));
                    classLoader = classLoader2;
                }
                ClassLoader classLoader3 = classLoader;
                if (arrayList2.isEmpty()) {
                    StandardKTypes.INSTANCE.getClass();
                    arrayList2 = CollectionsKt__CollectionsJVMKt.listOf(StandardKTypes.getNULLABLE_ANY());
                }
                List<? extends KType> list2 = (List) arrayList2;
                kTypeParameterImpl.getClass();
                Intrinsics.checkNotNullParameter(list2, "<set-?>");
                kTypeParameterImpl.upperBounds = list2;
                i2 = i3;
                classLoader = classLoader3;
            }
            return typeParameterTable2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TypeParameterTable(List<KTypeParameterImpl> list, Map<Integer, ? extends KTypeParameter> map, TypeParameterTable typeParameterTable) {
        this.ownTypeParameters = list;
        this.map = map;
        this.parent = typeParameterTable;
    }

    public final KTypeParameter get(int i2) {
        KTypeParameter kTypeParameter = this.map.get(Integer.valueOf(i2));
        if (kTypeParameter != null) {
            return kTypeParameter;
        }
        TypeParameterTable typeParameterTable = this.parent;
        if (typeParameterTable != null) {
            return typeParameterTable.get(i2);
        }
        return null;
    }
}
