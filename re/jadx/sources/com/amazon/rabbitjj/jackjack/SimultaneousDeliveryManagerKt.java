package com.amazon.rabbitjj.jackjack;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SimultaneousDeliveryManager.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\u001a<\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0005H\u0000¨\u0006\u0006"}, d2 = {"deriveSDGroups", "", "", "allSubstopIds", "eligibilityMap", "", "public_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class SimultaneousDeliveryManagerKt {
    public static final List<List<String>> deriveSDGroups(List<String> allSubstopIds, Map<String, ? extends List<String>> eligibilityMap) {
        Intrinsics.checkNotNullParameter(allSubstopIds, "allSubstopIds");
        Intrinsics.checkNotNullParameter(eligibilityMap, "eligibilityMap");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = new ArrayList();
        for (String str : allSubstopIds) {
            if (!linkedHashSet.contains(str)) {
                List<String> listListOf = eligibilityMap.get(str);
                if (listListOf == null) {
                    listListOf = CollectionsKt__CollectionsJVMKt.listOf(str);
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listListOf) {
                    if (!linkedHashSet.contains((String) obj)) {
                        arrayList2.add(obj);
                    }
                }
                if (arrayList2.size() > 1) {
                    arrayList.add(arrayList2);
                    linkedHashSet.addAll(arrayList2);
                } else {
                    linkedHashSet.add(str);
                }
            }
        }
        return arrayList;
    }
}
