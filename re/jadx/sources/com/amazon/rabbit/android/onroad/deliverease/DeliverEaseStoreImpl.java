package com.amazon.rabbit.android.onroad.deliverease;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.deg.Place;
import com.amazon.rabbit.android.data.deliverease.DeliverEaseStore;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.amazon.rabbit.android.log.RLog;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.conscrypt.OpenSSLProvider$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: DeliverEaseStoreImpl.kt */
/* JADX INFO: loaded from: classes8.dex */
@Singleton
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 #2\u00020\u00012\u00020\u0002:\u0001#B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0013H\u0016J\b\u0010\u0017\u001a\u00020\u0013H\u0016J\u0010\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u000bH\u0016J\u0010\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u000bH\u0016J\b\u0010\u001b\u001a\u00020\u0015H\u0016J\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0019\u001a\u00020\u000bH\u0016J\u001e\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u000b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016J\b\u0010\u001f\u001a\u00020 H\u0016J\b\u0010!\u001a\u00020\u0015H\u0016J\b\u0010\"\u001a\u00020\u0015H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/amazon/rabbit/android/onroad/deliverease/DeliverEaseStoreImpl;", "Lcom/amazon/rabbit/android/data/deliverease/DeliverEaseStore;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "mSharedPreferences", "Landroid/content/SharedPreferences;", "eligibleStops", "", "", "eligibleStopsLock", "", "placesByStopCache", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/amazon/rabbit/android/data/deg/Place;", "isBuildingPlaceDataPresent", "", "setBuildingDataPresent", "", "isPresent", "isBuildingDataPresent", "addEligibleStop", "stopId", "isStopEligible", "clearEligibleStops", "getPlaces", "cachePlaces", "places", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "clearPlaceCache", "Companion", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeliverEaseStoreImpl implements DeliverEaseStore, RabbitPreferences {
    private static final String BUILDING_DATA_PRESENT_KEY = "building_data_present";
    private static final String TAG;
    private final Set<String> eligibleStops;
    private final Object eligibleStopsLock;
    private boolean isBuildingPlaceDataPresent;
    private final SharedPreferences mSharedPreferences;
    private final ConcurrentHashMap<String, List<Place>> placesByStopCache;

    static {
        Intrinsics.checkNotNullExpressionValue("DeliverEaseStoreImpl", "getSimpleName(...)");
        TAG = "DeliverEaseStoreImpl";
    }

    @Inject
    public DeliverEaseStoreImpl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences(TAG, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.mSharedPreferences = sharedPreferences;
        this.eligibleStops = new LinkedHashSet();
        this.eligibleStopsLock = new Object();
        this.placesByStopCache = new ConcurrentHashMap<>();
    }

    private final void clearPlaceCache() {
        this.placesByStopCache.clear();
    }

    @Override // com.amazon.rabbit.android.data.deliverease.DeliverEaseStore
    public void addEligibleStop(String stopId) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        if (stopId.length() > 0) {
            setBuildingDataPresent(true);
            synchronized (this.eligibleStopsLock) {
                this.eligibleStops.add(stopId);
                RLog.i("DeliverEaseStoreImpl", "Stop " + stopId + " added to eligible DeliverEase cache", (Throwable) null);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    @Override // com.amazon.rabbit.android.data.deliverease.DeliverEaseStore
    public void cachePlaces(String stopId, List<Place> places) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(places, "places");
        this.placesByStopCache.put(stopId, places);
        RLog.i("DeliverEaseStoreImpl", AudioConfigUtil$$ExternalSyntheticOutline0.m(places.size(), "Stop ", stopId, " cached with ", " places for DeliverEase"), (Throwable) null);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        this.isBuildingPlaceDataPresent = false;
        SharedPreferences.Editor editorEdit = this.mSharedPreferences.edit();
        editorEdit.clear();
        editorEdit.apply();
        clearEligibleStops();
        clearPlaceCache();
    }

    @Override // com.amazon.rabbit.android.data.deliverease.DeliverEaseStore
    public void clearEligibleStops() {
        synchronized (this.eligibleStopsLock) {
            this.eligibleStops.clear();
            RLog.i("DeliverEaseStoreImpl", "DeliverEase eligible stops cache cleared", (Throwable) null);
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.amazon.rabbit.android.data.deliverease.DeliverEaseStore
    public List<Place> getPlaces(String stopId) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        List<Place> list = this.placesByStopCache.get(stopId);
        return list == null ? CollectionsKt__CollectionsKt.emptyList() : list;
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.LOGIN;
    }

    @Override // com.amazon.rabbit.android.data.deliverease.DeliverEaseStore
    public boolean isBuildingDataPresent() {
        return this.isBuildingPlaceDataPresent || this.mSharedPreferences.getBoolean(BUILDING_DATA_PRESENT_KEY, false);
    }

    @Override // com.amazon.rabbit.android.data.deliverease.DeliverEaseStore
    public boolean isStopEligible(String stopId) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        synchronized (this.eligibleStopsLock) {
            if (stopId.length() != 0 && isBuildingDataPresent()) {
                return this.eligibleStops.contains(stopId);
            }
            return false;
        }
    }

    @Override // com.amazon.rabbit.android.data.deliverease.DeliverEaseStore
    public void setBuildingDataPresent(boolean isPresent) {
        if (this.isBuildingPlaceDataPresent) {
            return;
        }
        OpenSSLProvider$$ExternalSyntheticOutline0.m(this.mSharedPreferences, BUILDING_DATA_PRESENT_KEY, isPresent);
        this.isBuildingPlaceDataPresent = true;
    }
}
