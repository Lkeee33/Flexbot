package com.amazon.rabbit.android.onroad.core.lasthundredyards.notes;

import com.amazon.rabbit.android.data.deg.Place;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDao;
import com.amazon.rabbit.android.texttranslation.business.TranslatableStopNotesProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BuildingStopNotesProvider.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/lasthundredyards/notes/BuildingStopNotesProvider;", "Lcom/amazon/rabbit/android/texttranslation/business/TranslatableStopNotesProvider;", "placeEnrichmentDao", "Lcom/amazon/rabbit/android/data/deg/PlaceEnrichmentDao;", "<init>", "(Lcom/amazon/rabbit/android/data/deg/PlaceEnrichmentDao;)V", "getAdditionalNotesForStop", "", "", "stopId", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BuildingStopNotesProvider implements TranslatableStopNotesProvider {
    private final PlaceEnrichmentDao placeEnrichmentDao;

    @Inject
    public BuildingStopNotesProvider(PlaceEnrichmentDao placeEnrichmentDao) {
        Intrinsics.checkNotNullParameter(placeEnrichmentDao, "placeEnrichmentDao");
        this.placeEnrichmentDao = placeEnrichmentDao;
    }

    @Override // com.amazon.rabbit.android.texttranslation.business.TranslatableStopNotesProvider
    public List<String> getAdditionalNotesForStop(String stopId) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        List<Place> places = this.placeEnrichmentDao.getPlaces(stopId);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = places.iterator();
        while (it.hasNext()) {
            List<String> notes = ((Place) it.next()).getNotes();
            if (notes == null) {
                notes = CollectionsKt__CollectionsKt.emptyList();
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, notes);
        }
        return arrayList;
    }
}
