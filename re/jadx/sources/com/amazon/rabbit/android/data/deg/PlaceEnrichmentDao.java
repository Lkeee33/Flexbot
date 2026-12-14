package com.amazon.rabbit.android.data.deg;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: PlaceEnrichmentDao.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/data/deg/PlaceEnrichmentDao;", "", "upsertPlaces", "", "stopId", "", "dataBlob", "getPlaces", "", "Lcom/amazon/rabbit/android/data/deg/Place;", "clearPlaceEnrichments", "refreshCachedGates", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PlaceEnrichmentDao {
    void clearPlaceEnrichments();

    List<Place> getPlaces(String stopId);

    void refreshCachedGates();

    void upsertPlaces(String stopId, String dataBlob);
}
