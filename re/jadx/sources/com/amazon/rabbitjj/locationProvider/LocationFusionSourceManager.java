package com.amazon.rabbitjj.locationProvider;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocationFusionSourceManager.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bH&J\u001a\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0016J\u001a\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0016¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitjj/locationProvider/LocationFusionSourceManager;", "", "attachAll", "", "stopId", "", "detachAll", LocationFusionMetricConstants.KEY_SUBSTOP_IDS, "", "onStopStarted", "firstSubstopId", "onSubstopChanged", "substopId", LocationFusionMetricConstants.KEY_SUBSTOP_INDEX, "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LocationFusionSourceManager {

    /* JADX INFO: compiled from: LocationFusionSourceManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void onStopStarted(LocationFusionSourceManager locationFusionSourceManager, String stopId, String str) {
            Intrinsics.checkNotNullParameter(stopId, "stopId");
            LocationFusionSourceManager.super.onStopStarted(stopId, str);
        }

        @Deprecated
        public static void onSubstopChanged(LocationFusionSourceManager locationFusionSourceManager, String str, int i2) {
            LocationFusionSourceManager.super.onSubstopChanged(str, i2);
        }
    }

    static /* synthetic */ void attachAll$default(LocationFusionSourceManager locationFusionSourceManager, String str, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: attachAll");
        }
        if ((i2 & 1) != 0) {
            str = null;
        }
        locationFusionSourceManager.attachAll(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void detachAll$default(LocationFusionSourceManager locationFusionSourceManager, List list, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: detachAll");
        }
        if ((i2 & 1) != 0) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        locationFusionSourceManager.detachAll(list);
    }

    void attachAll(String stopId);

    void detachAll(List<String> substopIds);

    default void onStopStarted(String stopId, String firstSubstopId) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
    }

    default void onSubstopChanged(String substopId, int substopIndex) {
    }
}
