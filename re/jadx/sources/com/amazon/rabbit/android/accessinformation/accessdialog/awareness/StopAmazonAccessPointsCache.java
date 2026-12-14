package com.amazon.rabbit.android.accessinformation.accessdialog.awareness;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.accessinformation.api.repository.SecureAccessPreferences;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitjj.locationProvider.LocationFusionMetricConstants;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StopAmazonAccessPointsCache.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0012B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\n2\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\fJ\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0007J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\nH\u0016R \u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/accessdialog/awareness/StopAmazonAccessPointsCache;", "Lcom/amazon/rabbit/android/accessinformation/api/repository/SecureAccessPreferences;", "<init>", "()V", "accessPointsBySubstopId", "Ljava/util/concurrent/ConcurrentHashMap;", "", "", "Lcom/amazon/rabbit/android/accessinformation/accessdialog/awareness/StopAmazonAccessPointsCache$AccessPointIdentity;", "updateAccessPoints", "", "accessPoints", "", "getAccessPoints", LocationFusionMetricConstants.KEY_SUBSTOP_IDS, "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "AccessPointIdentity", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Singleton
public final class StopAmazonAccessPointsCache implements SecureAccessPreferences {
    public static final int $stable = 8;
    private final ConcurrentHashMap<String, List<AccessPointIdentity>> accessPointsBySubstopId = new ConcurrentHashMap<>();

    /* JADX INFO: compiled from: StopAmazonAccessPointsCache.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/accessdialog/awareness/StopAmazonAccessPointsCache$AccessPointIdentity;", "", HandleDeliveryExceptionTask.KEY_ACCESS_POINT_ID, "", "accessPointName", PlaceEnrichmentDaoImpl.COL_PLACE_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccessPointId", "()Ljava/lang/String;", "getAccessPointName", "getPlaceId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AccessPointIdentity {
        public static final int $stable = 0;
        private final String accessPointId;
        private final String accessPointName;
        private final String placeId;

        public AccessPointIdentity(String accessPointId, String accessPointName, String placeId) {
            Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
            Intrinsics.checkNotNullParameter(accessPointName, "accessPointName");
            Intrinsics.checkNotNullParameter(placeId, "placeId");
            this.accessPointId = accessPointId;
            this.accessPointName = accessPointName;
            this.placeId = placeId;
        }

        public static /* synthetic */ AccessPointIdentity copy$default(AccessPointIdentity accessPointIdentity, String str, String str2, String str3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = accessPointIdentity.accessPointId;
            }
            if ((i2 & 2) != 0) {
                str2 = accessPointIdentity.accessPointName;
            }
            if ((i2 & 4) != 0) {
                str3 = accessPointIdentity.placeId;
            }
            return accessPointIdentity.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAccessPointId() {
            return this.accessPointId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAccessPointName() {
            return this.accessPointName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPlaceId() {
            return this.placeId;
        }

        public final AccessPointIdentity copy(String accessPointId, String accessPointName, String placeId) {
            Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
            Intrinsics.checkNotNullParameter(accessPointName, "accessPointName");
            Intrinsics.checkNotNullParameter(placeId, "placeId");
            return new AccessPointIdentity(accessPointId, accessPointName, placeId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AccessPointIdentity)) {
                return false;
            }
            AccessPointIdentity accessPointIdentity = (AccessPointIdentity) other;
            return Intrinsics.areEqual(this.accessPointId, accessPointIdentity.accessPointId) && Intrinsics.areEqual(this.accessPointName, accessPointIdentity.accessPointName) && Intrinsics.areEqual(this.placeId, accessPointIdentity.placeId);
        }

        public final String getAccessPointId() {
            return this.accessPointId;
        }

        public final String getAccessPointName() {
            return this.accessPointName;
        }

        public final String getPlaceId() {
            return this.placeId;
        }

        public int hashCode() {
            return this.placeId.hashCode() + c$$ExternalSyntheticOutline0.m(this.accessPointId.hashCode() * 31, 31, this.accessPointName);
        }

        public String toString() {
            String str = this.accessPointId;
            String str2 = this.accessPointName;
            return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("AccessPointIdentity(accessPointId=", str, ", accessPointName=", str2, ", placeId="), this.placeId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    @Inject
    public StopAmazonAccessPointsCache() {
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        this.accessPointsBySubstopId.clear();
    }

    public final List<AccessPointIdentity> getAccessPoints(List<String> substopIds) {
        Intrinsics.checkNotNullParameter(substopIds, "substopIds");
        ConcurrentHashMap<String, List<AccessPointIdentity>> concurrentHashMap = this.accessPointsBySubstopId;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, List<AccessPointIdentity>> entry : concurrentHashMap.entrySet()) {
            if (substopIds.contains(entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return CollectionsKt___CollectionsKt.distinct(CollectionsKt__IterablesKt.flatten(linkedHashMap.values()));
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.CURRENT_STOP;
    }

    public final void updateAccessPoints(Map<String, ? extends List<AccessPointIdentity>> accessPoints) {
        Intrinsics.checkNotNullParameter(accessPoints, "accessPoints");
        this.accessPointsBySubstopId.putAll(accessPoints);
    }
}
