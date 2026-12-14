package com.amazon.rabbit.lasthundredyards.models;

import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ParcelExtentions.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0002\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003\"\u001b\u0010\u0004\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0006¨\u0006\u0007"}, d2 = {"isSsdOrder", "", "Lcom/amazon/rabbit/lasthundredyards/models/Parcel;", "(Lcom/amazon/rabbit/lasthundredyards/models/Parcel;)Z", "isSsdRoute", "", "(Ljava/util/Collection;)Z", "LastHundredYardsModels-Kotlin"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ParcelExtentionsKt {
    public static final boolean isSsdOrder(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "<this>");
        return !parcel.getTags().isEmpty() && parcel.getTags().contains(Tag.SSD);
    }

    public static final boolean isSsdRoute(Collection<? extends Parcel> collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        Collection<? extends Parcel> collection2 = collection;
        if (collection2.isEmpty()) {
            return false;
        }
        Iterator<T> it = collection2.iterator();
        while (it.hasNext()) {
            if (isSsdOrder((Parcel) it.next())) {
                return true;
            }
        }
        return false;
    }
}
