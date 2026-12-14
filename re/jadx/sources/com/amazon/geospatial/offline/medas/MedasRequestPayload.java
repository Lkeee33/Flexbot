package com.amazon.geospatial.offline.medas;

import androidx.annotation.Keep;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MedasRequestPayload.kt */
/* JADX INFO: loaded from: classes24.dex */
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J+\u0010\u000f\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0004HÖ\u0081\u0004R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/geospatial/offline/medas/MedasRequestPayload;", "", "metadata", "", "", "medasDeviceLocation", "Lcom/amazon/geospatial/offline/medas/MedasDeviceLocation;", "<init>", "(Ljava/util/Map;Lcom/amazon/geospatial/offline/medas/MedasDeviceLocation;)V", "getMetadata", "()Ljava/util/Map;", "getMedasDeviceLocation", "()Lcom/amazon/geospatial/offline/medas/MedasDeviceLocation;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MedasRequestPayload {
    private final MedasDeviceLocation medasDeviceLocation;
    private final Map<String, String> metadata;

    public MedasRequestPayload(Map<String, String> metadata, MedasDeviceLocation medasDeviceLocation) {
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        this.metadata = metadata;
        this.medasDeviceLocation = medasDeviceLocation;
    }

    public /* synthetic */ MedasRequestPayload(Map map, MedasDeviceLocation medasDeviceLocation, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(map, (i2 & 2) != 0 ? null : medasDeviceLocation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MedasRequestPayload copy$default(MedasRequestPayload medasRequestPayload, Map map, MedasDeviceLocation medasDeviceLocation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            map = medasRequestPayload.metadata;
        }
        if ((i2 & 2) != 0) {
            medasDeviceLocation = medasRequestPayload.medasDeviceLocation;
        }
        return medasRequestPayload.copy(map, medasDeviceLocation);
    }

    public final Map<String, String> component1() {
        return this.metadata;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MedasDeviceLocation getMedasDeviceLocation() {
        return this.medasDeviceLocation;
    }

    public final MedasRequestPayload copy(Map<String, String> metadata, MedasDeviceLocation medasDeviceLocation) {
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        return new MedasRequestPayload(metadata, medasDeviceLocation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MedasRequestPayload)) {
            return false;
        }
        MedasRequestPayload medasRequestPayload = (MedasRequestPayload) other;
        return Intrinsics.areEqual(this.metadata, medasRequestPayload.metadata) && Intrinsics.areEqual(this.medasDeviceLocation, medasRequestPayload.medasDeviceLocation);
    }

    public final MedasDeviceLocation getMedasDeviceLocation() {
        return this.medasDeviceLocation;
    }

    public final Map<String, String> getMetadata() {
        return this.metadata;
    }

    public int hashCode() {
        int iHashCode = this.metadata.hashCode() * 31;
        MedasDeviceLocation medasDeviceLocation = this.medasDeviceLocation;
        return iHashCode + (medasDeviceLocation == null ? 0 : medasDeviceLocation.hashCode());
    }

    public String toString() {
        return "MedasRequestPayload(metadata=" + this.metadata + ", medasDeviceLocation=" + this.medasDeviceLocation + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
