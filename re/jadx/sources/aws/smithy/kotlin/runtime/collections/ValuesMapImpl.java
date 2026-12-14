package aws.smithy.kotlin.runtime.collections;

import androidx.exifinterface.media.ExifInterface;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ValuesMap.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Laws/smithy/kotlin/runtime/collections/ValuesMapImpl;", ExifInterface.GPS_DIRECTION_TRUE, "Laws/smithy/kotlin/runtime/collections/ValuesMap;", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ValuesMapImpl<T> implements ValuesMap<T> {
    public final boolean caseInsensitiveName;
    public final Map<String, List<T>> values;

    public ValuesMapImpl() {
        this(false, MapsKt__MapsKt.emptyMap());
    }

    public ValuesMapImpl(boolean z2, Map<String, ? extends List<? extends T>> initialValues) {
        Intrinsics.checkNotNullParameter(initialValues, "initialValues");
        this.caseInsensitiveName = z2;
        CaseInsensitiveMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(initialValues.size()));
        Iterator<T> it = initialValues.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), CollectionsKt___CollectionsKt.toList((List) entry.getValue()));
        }
        if (this.caseInsensitiveName) {
            CaseInsensitiveMap caseInsensitiveMap = new CaseInsensitiveMap();
            caseInsensitiveMap.putAll(linkedHashMap);
            linkedHashMap = caseInsensitiveMap;
        }
        this.values = (Map<String, List<T>>) linkedHashMap;
    }

    @Override // aws.smithy.kotlin.runtime.collections.ValuesMap
    public final boolean contains() {
        Intrinsics.checkNotNullParameter("Accept-Encoding", "name");
        return this.values.containsKey("Accept-Encoding");
    }

    @Override // aws.smithy.kotlin.runtime.collections.ValuesMap
    public final Set<Map.Entry<String, List<T>>> entries() {
        return this.values.entrySet();
    }

    public final boolean equals(Object obj) {
        boolean z2 = obj instanceof ValuesMapImpl;
        Map<String, List<T>> map = this.values;
        boolean z3 = this.caseInsensitiveName;
        if (z2) {
            ValuesMapImpl valuesMapImpl = (ValuesMapImpl) obj;
            return z3 == valuesMapImpl.caseInsensitiveName && Intrinsics.areEqual(map, valuesMapImpl.values);
        }
        if (!(obj instanceof ValuesMap)) {
            return false;
        }
        ValuesMap valuesMap = (ValuesMap) obj;
        return z3 == valuesMap.getCaseInsensitiveName() && Intrinsics.areEqual(map.entrySet(), valuesMap.entries());
    }

    @Override // aws.smithy.kotlin.runtime.collections.ValuesMap
    public final List<T> getAll(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.values.get(name);
    }

    @Override // aws.smithy.kotlin.runtime.collections.ValuesMap
    public final boolean getCaseInsensitiveName() {
        return this.caseInsensitiveName;
    }

    public final int hashCode() {
        return this.values.hashCode();
    }

    @Override // aws.smithy.kotlin.runtime.collections.ValuesMap
    public final boolean isEmpty() {
        return this.values.isEmpty();
    }
}
