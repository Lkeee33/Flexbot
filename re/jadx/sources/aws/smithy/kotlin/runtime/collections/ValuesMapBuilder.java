package aws.smithy.kotlin.runtime.collections;

import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ValuesMap.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0017\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Laws/smithy/kotlin/runtime/collections/ValuesMapBuilder;", ExifInterface.GPS_DIRECTION_TRUE, "", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ValuesMapBuilder<T> {
    public final Map<String, List<T>> values;

    public ValuesMapBuilder() {
        this(false);
    }

    public ValuesMapBuilder(boolean z2) {
        this.values = z2 ? new CaseInsensitiveMap<>() : new LinkedHashMap<>(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit appendAll$lambda$0(ValuesMapBuilder valuesMapBuilder, String name, List values) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(values, "values");
        valuesMapBuilder.appendAll(name, values);
        return Unit.INSTANCE;
    }

    private static final Unit appendMissing$lambda$1(ValuesMapBuilder valuesMapBuilder, String name, List values) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(values, "values");
        valuesMapBuilder.appendMissing(name, values);
        return Unit.INSTANCE;
    }

    public final void append(Object obj, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        ensureListForKey(1, name).add(obj);
    }

    public final void appendAll(ValuesMap<T> valuesMap) {
        Intrinsics.checkNotNullParameter(valuesMap, "valuesMap");
        valuesMap.forEach(new ValuesMapBuilder$$ExternalSyntheticLambda0(this, 0));
    }

    public final void appendAll(String name, Iterable<? extends T> values) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(values, "values");
        Collection collection = values instanceof Collection ? (Collection) values : null;
        List listEnsureListForKey = ensureListForKey(collection != null ? collection.size() : 2, name);
        Iterator<? extends T> it = values.iterator();
        while (it.hasNext()) {
            listEnsureListForKey.add(it.next());
        }
    }

    public final void appendMissing(String name, List values) {
        Set setEmptySet;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(values, "values");
        List<T> list = this.values.get(name);
        if (list == null || (setEmptySet = CollectionsKt___CollectionsKt.toSet(list)) == null) {
            setEmptySet = SetsKt__SetsKt.emptySet();
        }
        ArrayList arrayList = new ArrayList();
        for (T t2 : values) {
            if (!setEmptySet.contains(t2)) {
                arrayList.add(t2);
            }
        }
        appendAll(name, arrayList);
    }

    public final List ensureListForKey(int i2, String str) {
        Map<String, List<T>> map = this.values;
        List<T> list = map.get(str);
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList(i2);
        map.put(str, arrayList);
        return arrayList;
    }

    public final T get(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(name, "name");
        List<T> list = this.values.get(name);
        if (list != null) {
            return (T) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        }
        return null;
    }

    public final void set(String name, T t2) {
        Intrinsics.checkNotNullParameter(name, "name");
        List listEnsureListForKey = ensureListForKey(1, name);
        listEnsureListForKey.clear();
        listEnsureListForKey.add(t2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setMissing(String str) {
        Intrinsics.checkNotNullParameter("Content-Type", "name");
        if (this.values.containsKey("Content-Type")) {
            return;
        }
        set("Content-Type", str);
    }
}
