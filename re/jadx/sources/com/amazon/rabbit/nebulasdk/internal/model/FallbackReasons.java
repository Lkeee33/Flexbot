package com.amazon.rabbit.nebulasdk.internal.model;

import a.G$$ExternalSyntheticOutline0;
import app.cash.sqldelight.ColumnAdapter;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.nebulasdk.dao.model.NebulaLocationType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FallbackReasons.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0018B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/nebulasdk/internal/model/FallbackReasons;", "", "locationId", "", "locationType", "Lcom/amazon/rabbit/nebulasdk/dao/model/NebulaLocationType;", "codeValue", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/nebulasdk/dao/model/NebulaLocationType;Ljava/lang/String;)V", "getLocationId", "()Ljava/lang/String;", "getLocationType", "()Lcom/amazon/rabbit/nebulasdk/dao/model/NebulaLocationType;", "getCodeValue", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Adapter", "nebula-data-layer-internal.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FallbackReasons {
    private final String codeValue;
    private final String locationId;
    private final NebulaLocationType locationType;

    /* JADX INFO: compiled from: FallbackReasons.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/nebulasdk/internal/model/FallbackReasons$Adapter;", "", "locationTypeAdapter", "Lapp/cash/sqldelight/ColumnAdapter;", "Lcom/amazon/rabbit/nebulasdk/dao/model/NebulaLocationType;", "", "<init>", "(Lapp/cash/sqldelight/ColumnAdapter;)V", "getLocationTypeAdapter", "()Lapp/cash/sqldelight/ColumnAdapter;", "nebula-data-layer-internal.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Adapter {
        private final ColumnAdapter<NebulaLocationType, String> locationTypeAdapter;

        public Adapter(ColumnAdapter<NebulaLocationType, String> locationTypeAdapter) {
            Intrinsics.checkNotNullParameter(locationTypeAdapter, "locationTypeAdapter");
            this.locationTypeAdapter = locationTypeAdapter;
        }

        public final ColumnAdapter<NebulaLocationType, String> getLocationTypeAdapter() {
            return this.locationTypeAdapter;
        }
    }

    public FallbackReasons(String locationId, NebulaLocationType locationType, String codeValue) {
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        Intrinsics.checkNotNullParameter(locationType, "locationType");
        Intrinsics.checkNotNullParameter(codeValue, "codeValue");
        this.locationId = locationId;
        this.locationType = locationType;
        this.codeValue = codeValue;
    }

    public static /* synthetic */ FallbackReasons copy$default(FallbackReasons fallbackReasons, String str, NebulaLocationType nebulaLocationType, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = fallbackReasons.locationId;
        }
        if ((i2 & 2) != 0) {
            nebulaLocationType = fallbackReasons.locationType;
        }
        if ((i2 & 4) != 0) {
            str2 = fallbackReasons.codeValue;
        }
        return fallbackReasons.copy(str, nebulaLocationType, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLocationId() {
        return this.locationId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final NebulaLocationType getLocationType() {
        return this.locationType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCodeValue() {
        return this.codeValue;
    }

    public final FallbackReasons copy(String locationId, NebulaLocationType locationType, String codeValue) {
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        Intrinsics.checkNotNullParameter(locationType, "locationType");
        Intrinsics.checkNotNullParameter(codeValue, "codeValue");
        return new FallbackReasons(locationId, locationType, codeValue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FallbackReasons)) {
            return false;
        }
        FallbackReasons fallbackReasons = (FallbackReasons) other;
        return Intrinsics.areEqual(this.locationId, fallbackReasons.locationId) && this.locationType == fallbackReasons.locationType && Intrinsics.areEqual(this.codeValue, fallbackReasons.codeValue);
    }

    public final String getCodeValue() {
        return this.codeValue;
    }

    public final String getLocationId() {
        return this.locationId;
    }

    public final NebulaLocationType getLocationType() {
        return this.locationType;
    }

    public int hashCode() {
        return this.codeValue.hashCode() + ((this.locationType.hashCode() + (this.locationId.hashCode() * 31)) * 31);
    }

    public String toString() {
        String str = this.locationId;
        NebulaLocationType nebulaLocationType = this.locationType;
        String str2 = this.codeValue;
        StringBuilder sb = new StringBuilder("FallbackReasons(locationId=");
        sb.append(str);
        sb.append(", locationType=");
        sb.append(nebulaLocationType);
        sb.append(", codeValue=");
        return G$$ExternalSyntheticOutline0.m(sb, str2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
