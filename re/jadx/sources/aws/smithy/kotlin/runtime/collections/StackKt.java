package aws.smithy.kotlin.runtime.collections;

import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Stack.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class StackKt {
    public static /* synthetic */ void ListStack$annotations() {
    }

    public static final <T> T pop(List<T> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return (T) CollectionsKt__MutableCollectionsKt.removeLast(list);
    }

    public static final <T> T popOrNull(List<T> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return (T) CollectionsKt__MutableCollectionsKt.removeLastOrNull(list);
    }

    public static final <T> boolean push(List<T> list, T t2) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return list.add(t2);
    }

    public static final <T> T replaceTop(List<T> list, T t2) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        T t3 = (T) popOrNull(list);
        push(list, t2);
        return t3;
    }

    public static final <T> T top(List<T> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return list.get(list.size() - 1);
    }

    public static final <T> T topOrNull(List<T> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return (T) top(list);
    }
}
