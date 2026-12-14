package com.amazon.lastmile.mobile.network.wire.frames.ack;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AckRangeValidator.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0000¨\u0006\u0004"}, d2 = {"isValid", "", "", "Lcom/amazon/lastmile/mobile/network/wire/frames/ack/AckRange;", "impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class AckRangeValidatorKt {
    public static final boolean isValid(List<AckRange> list) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Iterator<T> it = list.iterator();
        if (it.hasNext()) {
            ArrayList arrayList = new ArrayList();
            Object next = it.next();
            while (it.hasNext()) {
                Object next2 = it.next();
                arrayList.add(Boolean.valueOf(((AckRange) next2).getEnd() < ((AckRange) next).getStart() - 1));
                next = next2;
            }
            listEmptyList = arrayList;
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        List list2 = listEmptyList;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return true;
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            if (!((Boolean) it2.next()).booleanValue()) {
                return false;
            }
        }
        return true;
    }
}
