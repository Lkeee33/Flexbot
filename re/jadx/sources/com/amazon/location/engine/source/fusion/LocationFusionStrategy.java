package com.amazon.location.engine.source.fusion;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline0;
import com.amazon.location.interfaces.provider.LocationProviderSource;
import com.amazon.location.model.Location;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocationFusionStrategy.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u000eJ6\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nH&J0\u0010\f\u001a\u0004\u0018\u00010\r2\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nH&¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/location/engine/source/fusion/LocationFusionStrategy;", "", "evaluate", "", "incomingProviderName", "", "providers", "", "Lcom/amazon/location/engine/source/fusion/LocationFusionStrategy$ProviderSnapshot;", "stalenessThresholdMs", "", "nowMs", "findBestAvailable", "Lcom/amazon/location/model/Location;", "ProviderSnapshot", "LocationAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LocationFusionStrategy {

    /* JADX INFO: compiled from: LocationFusionStrategy.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX INFO: compiled from: LocationFusionStrategy.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0017JD\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020$HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017¨\u0006&"}, d2 = {"Lcom/amazon/location/engine/source/fusion/LocationFusionStrategy$ProviderSnapshot;", "", "providerName", "", "quality", "Lcom/amazon/location/interfaces/provider/LocationProviderSource$Quality;", "status", "Lcom/amazon/location/interfaces/provider/LocationProviderSource$Status;", "lastLocation", "Lcom/amazon/location/model/Location;", "lastLocationTimestampMs", "", "<init>", "(Ljava/lang/String;Lcom/amazon/location/interfaces/provider/LocationProviderSource$Quality;Lcom/amazon/location/interfaces/provider/LocationProviderSource$Status;Lcom/amazon/location/model/Location;Ljava/lang/Long;)V", "getProviderName", "()Ljava/lang/String;", "getQuality", "()Lcom/amazon/location/interfaces/provider/LocationProviderSource$Quality;", "getStatus", "()Lcom/amazon/location/interfaces/provider/LocationProviderSource$Status;", "getLastLocation", "()Lcom/amazon/location/model/Location;", "getLastLocationTimestampMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Lcom/amazon/location/interfaces/provider/LocationProviderSource$Quality;Lcom/amazon/location/interfaces/provider/LocationProviderSource$Status;Lcom/amazon/location/model/Location;Ljava/lang/Long;)Lcom/amazon/location/engine/source/fusion/LocationFusionStrategy$ProviderSnapshot;", "equals", "", "other", "hashCode", "", "toString", "LocationAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ProviderSnapshot {
        private final Location lastLocation;
        private final Long lastLocationTimestampMs;
        private final String providerName;
        private final LocationProviderSource.Quality quality;
        private final LocationProviderSource.Status status;

        public ProviderSnapshot(String providerName, LocationProviderSource.Quality quality, LocationProviderSource.Status status, Location location, Long l2) {
            Intrinsics.checkNotNullParameter(providerName, "providerName");
            Intrinsics.checkNotNullParameter(quality, "quality");
            Intrinsics.checkNotNullParameter(status, "status");
            this.providerName = providerName;
            this.quality = quality;
            this.status = status;
            this.lastLocation = location;
            this.lastLocationTimestampMs = l2;
        }

        public static /* synthetic */ ProviderSnapshot copy$default(ProviderSnapshot providerSnapshot, String str, LocationProviderSource.Quality quality, LocationProviderSource.Status status, Location location, Long l2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = providerSnapshot.providerName;
            }
            if ((i2 & 2) != 0) {
                quality = providerSnapshot.quality;
            }
            if ((i2 & 4) != 0) {
                status = providerSnapshot.status;
            }
            if ((i2 & 8) != 0) {
                location = providerSnapshot.lastLocation;
            }
            if ((i2 & 16) != 0) {
                l2 = providerSnapshot.lastLocationTimestampMs;
            }
            Long l3 = l2;
            LocationProviderSource.Status status2 = status;
            return providerSnapshot.copy(str, quality, status2, location, l3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getProviderName() {
            return this.providerName;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LocationProviderSource.Quality getQuality() {
            return this.quality;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final LocationProviderSource.Status getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Location getLastLocation() {
            return this.lastLocation;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Long getLastLocationTimestampMs() {
            return this.lastLocationTimestampMs;
        }

        public final ProviderSnapshot copy(String providerName, LocationProviderSource.Quality quality, LocationProviderSource.Status status, Location lastLocation, Long lastLocationTimestampMs) {
            Intrinsics.checkNotNullParameter(providerName, "providerName");
            Intrinsics.checkNotNullParameter(quality, "quality");
            Intrinsics.checkNotNullParameter(status, "status");
            return new ProviderSnapshot(providerName, quality, status, lastLocation, lastLocationTimestampMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProviderSnapshot)) {
                return false;
            }
            ProviderSnapshot providerSnapshot = (ProviderSnapshot) other;
            return Intrinsics.areEqual(this.providerName, providerSnapshot.providerName) && this.quality == providerSnapshot.quality && this.status == providerSnapshot.status && Intrinsics.areEqual(this.lastLocation, providerSnapshot.lastLocation) && Intrinsics.areEqual(this.lastLocationTimestampMs, providerSnapshot.lastLocationTimestampMs);
        }

        public final Location getLastLocation() {
            return this.lastLocation;
        }

        public final Long getLastLocationTimestampMs() {
            return this.lastLocationTimestampMs;
        }

        public final String getProviderName() {
            return this.providerName;
        }

        public final LocationProviderSource.Quality getQuality() {
            return this.quality;
        }

        public final LocationProviderSource.Status getStatus() {
            return this.status;
        }

        public int hashCode() {
            int iHashCode = (this.status.hashCode() + ((this.quality.hashCode() + (this.providerName.hashCode() * 31)) * 31)) * 31;
            Location location = this.lastLocation;
            int iHashCode2 = (iHashCode + (location == null ? 0 : location.hashCode())) * 31;
            Long l2 = this.lastLocationTimestampMs;
            return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
        }

        public String toString() {
            String str = this.providerName;
            LocationProviderSource.Quality quality = this.quality;
            LocationProviderSource.Status status = this.status;
            Location location = this.lastLocation;
            Long l2 = this.lastLocationTimestampMs;
            StringBuilder sb = new StringBuilder("ProviderSnapshot(providerName=");
            sb.append(str);
            sb.append(", quality=");
            sb.append(quality);
            sb.append(", status=");
            sb.append(status);
            sb.append(", lastLocation=");
            sb.append(location);
            sb.append(", lastLocationTimestampMs=");
            return j$a$$ExternalSyntheticOutline0.m(sb, l2, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    static /* synthetic */ boolean evaluate$default(LocationFusionStrategy locationFusionStrategy, String str, Map map, long j2, long j3, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: evaluate");
        }
        if ((i2 & 8) != 0) {
            j3 = System.currentTimeMillis();
        }
        return locationFusionStrategy.evaluate(str, map, j2, j3);
    }

    static /* synthetic */ Location findBestAvailable$default(LocationFusionStrategy locationFusionStrategy, Map map, long j2, long j3, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findBestAvailable");
        }
        if ((i2 & 4) != 0) {
            j3 = System.currentTimeMillis();
        }
        return locationFusionStrategy.findBestAvailable(map, j2, j3);
    }

    boolean evaluate(String incomingProviderName, Map<String, ProviderSnapshot> providers, long stalenessThresholdMs, long nowMs);

    Location findBestAvailable(Map<String, ProviderSnapshot> providers, long stalenessThresholdMs, long nowMs);
}
