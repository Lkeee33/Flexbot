package com.amazon.rabbit.android.onroad.core.deliverease;

import a.F$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.lasthundredyards.models.BuildingPlaceMetadata;
import com.amazon.rabbit.lasthundredyards.models.Place;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeliverEaseCacheStore.kt */
/* JADX INFO: loaded from: classes8.dex */
@Singleton
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\u0014\u0010\u000e\u001a\u00020\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0010J\u001a\u0010\u0011\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u0013J\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u0010J\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u0013J\b\u0010\u0016\u001a\u00020\rH\u0002R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/deliverease/DeliverEaseCacheStore;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "<init>", "()V", "placesCache", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/amazon/rabbit/lasthundredyards/models/Place;", "buildingPlaceMetadataCache", "Lcom/amazon/rabbit/lasthundredyards/models/BuildingPlaceMetadata;", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "", "savePlaces", "places", "", "saveBuildingPlaceMetadata", "buildingPlaceMetadata", "", "getGroupablePlaces", "getBuildingPlaceMetadata", "clearDeliverEaseStore", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeliverEaseCacheStore implements RabbitPreferences {
    private final ConcurrentHashMap<String, Place> placesCache = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, BuildingPlaceMetadata> buildingPlaceMetadataCache = new ConcurrentHashMap<>();

    @Inject
    public DeliverEaseCacheStore() {
    }

    private final void clearDeliverEaseStore() {
        synchronized (this.placesCache) {
            synchronized (this.buildingPlaceMetadataCache) {
                this.buildingPlaceMetadataCache.clear();
                this.placesCache.clear();
                RLog.i("DeliverEaseCacheStore", "DeliverEase store cleared from both memory and SharedPreferences", (Throwable) null);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        clearDeliverEaseStore();
    }

    public final Map<String, BuildingPlaceMetadata> getBuildingPlaceMetadata() {
        return MapsKt__MapsKt.toMap(this.buildingPlaceMetadataCache);
    }

    public final Set<Place> getGroupablePlaces() {
        Collection<Place> collectionValues = this.placesCache.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return CollectionsKt___CollectionsKt.toSet(collectionValues);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.STOP;
    }

    public final void saveBuildingPlaceMetadata(Map<String, BuildingPlaceMetadata> buildingPlaceMetadata) {
        Intrinsics.checkNotNullParameter(buildingPlaceMetadata, "buildingPlaceMetadata");
        F$$ExternalSyntheticOutline1.m(buildingPlaceMetadata.size(), "Total buildingPlaceMetadata to save: ", "DeliverEaseCacheStore", null);
        synchronized (this.buildingPlaceMetadataCache) {
            try {
                Iterator<T> it = buildingPlaceMetadata.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    this.buildingPlaceMetadataCache.put((String) entry.getKey(), (BuildingPlaceMetadata) entry.getValue());
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void savePlaces(Set<? extends Place> places) {
        Intrinsics.checkNotNullParameter(places, "places");
        F$$ExternalSyntheticOutline1.m(places.size(), "Total places to save: ", "DeliverEaseCacheStore", null);
        synchronized (this.placesCache) {
            try {
                for (Place place : places) {
                    this.placesCache.put(place.getId(), place);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
