package com.amazon.rabbit.android.onroad.core.lasthundredyards;

import com.amazon.rabbit.android.data.deg.localtranslation.LocalFulfillmentTranslationUtils;
import com.amazon.rabbit.android.data.stops.MagicStopsDaoConstants;
import com.amazon.rabbit.lasthundredyards.models.Parcel;
import com.amazon.rabbit.lasthundredyards.models.Stop;
import com.amazon.rabbit.lasthundredyards.models.Substop;
import com.amazon.rabbit.lasthundredyards.models.SubstopExtensionsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LHYToTRModelTranslator.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\b\b\u0002\u0010\t\u001a\u00020\nH\u0016J&\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\b\b\u0002\u0010\t\u001a\u00020\nH\u0016J&\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00052\b\b\u0002\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/lasthundredyards/LHYToTRModelTranslator;", "", "<init>", "()V", "createTRIds", "", "", "subStops", "Lcom/amazon/rabbit/lasthundredyards/models/Substop;", "isLocalTranslation", "", "createSubStopIds", "createStopIds", MagicStopsDaoConstants.TABLE_STOPS, "Lcom/amazon/rabbit/lasthundredyards/models/Stop;", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class LHYToTRModelTranslator {
    @Inject
    public LHYToTRModelTranslator() {
    }

    public static /* synthetic */ Set createStopIds$default(LHYToTRModelTranslator lHYToTRModelTranslator, Set set, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createStopIds");
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        return lHYToTRModelTranslator.createStopIds(set, z2);
    }

    public static /* synthetic */ Set createSubStopIds$default(LHYToTRModelTranslator lHYToTRModelTranslator, Set set, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createSubStopIds");
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        return lHYToTRModelTranslator.createSubStopIds(set, z2);
    }

    public static /* synthetic */ Set createTRIds$default(LHYToTRModelTranslator lHYToTRModelTranslator, Set set, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createTRIds");
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        return lHYToTRModelTranslator.createTRIds(set, z2);
    }

    public Set<String> createStopIds(Set<? extends Stop> stops, boolean isLocalTranslation) {
        Intrinsics.checkNotNullParameter(stops, "stops");
        Set<? extends Stop> set = stops;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(LocalFulfillmentTranslationUtils.INSTANCE.removeLocalSuffix(((Stop) it.next()).getId(), isLocalTranslation));
        }
        return CollectionsKt___CollectionsKt.toSet(arrayList);
    }

    public Set<String> createSubStopIds(Set<? extends Substop> subStops, boolean isLocalTranslation) {
        Intrinsics.checkNotNullParameter(subStops, "subStops");
        Set<? extends Substop> set = subStops;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(LocalFulfillmentTranslationUtils.INSTANCE.removeLocalSuffix(((Substop) it.next()).getId(), isLocalTranslation));
        }
        return CollectionsKt___CollectionsKt.toSet(arrayList);
    }

    public Set<String> createTRIds(Set<? extends Substop> subStops, boolean isLocalTranslation) {
        Intrinsics.checkNotNullParameter(subStops, "subStops");
        Set<? extends Substop> set = subStops;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(SubstopExtensionsKt.getParcels((Substop) it.next()));
        }
        List listFlatten = CollectionsKt__IterablesKt.flatten(arrayList);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFlatten, 10));
        Iterator it2 = listFlatten.iterator();
        while (it2.hasNext()) {
            arrayList2.add(LocalFulfillmentTranslationUtils.INSTANCE.removeLocalSuffix(((Parcel) it2.next()).getId(), isLocalTranslation));
        }
        return CollectionsKt___CollectionsKt.toSet(arrayList2);
    }
}
