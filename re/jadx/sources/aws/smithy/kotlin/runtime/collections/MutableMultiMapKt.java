package aws.smithy.kotlin.runtime.collections;

import androidx.compose.ui.text.TextInclusionStrategy$Companion$$ExternalSyntheticLambda2;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MutableMultiMap.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class MutableMultiMapKt {
    public static final <K, V> MutableMultiMap<K, V> mutableMultiMapOf(Pair<? extends K, ? extends V>... pairs) {
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Pair<? extends K, ? extends V> pair : pairs) {
            Object obj = pair.first;
            Object objM = linkedHashMap.get(obj);
            if (objM == null) {
                objM = TextInclusionStrategy$Companion$$ExternalSyntheticLambda2.m(linkedHashMap, obj);
            }
            ((List) objM).add(pair.second);
        }
        return new SimpleMutableMultiMap(linkedHashMap);
    }
}
