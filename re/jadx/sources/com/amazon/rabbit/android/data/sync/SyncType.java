package com.amazon.rabbit.android.data.sync;

import com.amazon.rabbit.android.data.remoteconfig.RemoteFeature;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: SyncCadenceController.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/data/sync/SyncType;", "", "remoteFeature", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteFeature;", "defaultMs", "", "<init>", "(Ljava/lang/String;ILcom/amazon/rabbit/android/data/remoteconfig/RemoteFeature;J)V", "getRemoteFeature", "()Lcom/amazon/rabbit/android/data/remoteconfig/RemoteFeature;", "getDefaultMs", "()J", "TAS", "COD", "GEOTRACE", "ENSURE_LOCATION", "UPLOAD_TRS", "PICKUP_EVENTS", "MAYBE_SYNC_ITINERARY", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum SyncType {
    TAS(RemoteFeature.SYNC_CADENCE_TAS_INTERVAL, 300000),
    COD(RemoteFeature.SYNC_CADENCE_COD_INTERVAL, 30000),
    GEOTRACE(RemoteFeature.SYNC_CADENCE_GEOTRACE_INTERVAL, 60000),
    ENSURE_LOCATION(RemoteFeature.SYNC_CADENCE_ENSURE_LOCATION_INTERVAL, 0),
    UPLOAD_TRS(RemoteFeature.SYNC_CADENCE_UPLOAD_TRS_INTERVAL, 0),
    PICKUP_EVENTS(RemoteFeature.SYNC_CADENCE_PICKUP_EVENTS_INTERVAL, 0),
    MAYBE_SYNC_ITINERARY(RemoteFeature.SYNC_CADENCE_MAYBE_SYNC_ITINERARY_INTERVAL, 0);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final long defaultMs;
    private final RemoteFeature remoteFeature;

    SyncType(RemoteFeature remoteFeature, long j2) {
        this.remoteFeature = remoteFeature;
        this.defaultMs = j2;
    }

    public static EnumEntries<SyncType> getEntries() {
        return $ENTRIES;
    }

    public final long getDefaultMs() {
        return this.defaultMs;
    }

    public final RemoteFeature getRemoteFeature() {
        return this.remoteFeature;
    }
}
