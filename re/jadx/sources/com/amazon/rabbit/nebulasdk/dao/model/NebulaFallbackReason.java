package com.amazon.rabbit.nebulasdk.dao.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NebulaFallbackReason.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/nebulasdk/dao/model/NebulaFallbackReason;", "", "location", "Lcom/amazon/rabbit/nebulasdk/dao/model/NebulaLocation;", "codeValue", "", "<init>", "(Lcom/amazon/rabbit/nebulasdk/dao/model/NebulaLocation;Ljava/lang/String;)V", "getLocation", "()Lcom/amazon/rabbit/nebulasdk/dao/model/NebulaLocation;", "getCodeValue", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "nebula-data-layer-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NebulaFallbackReason {
    private final String codeValue;
    private final NebulaLocation location;

    public NebulaFallbackReason(NebulaLocation location, String codeValue) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(codeValue, "codeValue");
        this.location = location;
        this.codeValue = codeValue;
    }

    public static /* synthetic */ NebulaFallbackReason copy$default(NebulaFallbackReason nebulaFallbackReason, NebulaLocation nebulaLocation, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            nebulaLocation = nebulaFallbackReason.location;
        }
        if ((i2 & 2) != 0) {
            str = nebulaFallbackReason.codeValue;
        }
        return nebulaFallbackReason.copy(nebulaLocation, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final NebulaLocation getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCodeValue() {
        return this.codeValue;
    }

    public final NebulaFallbackReason copy(NebulaLocation location, String codeValue) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(codeValue, "codeValue");
        return new NebulaFallbackReason(location, codeValue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NebulaFallbackReason)) {
            return false;
        }
        NebulaFallbackReason nebulaFallbackReason = (NebulaFallbackReason) other;
        return Intrinsics.areEqual(this.location, nebulaFallbackReason.location) && Intrinsics.areEqual(this.codeValue, nebulaFallbackReason.codeValue);
    }

    public final String getCodeValue() {
        return this.codeValue;
    }

    public final NebulaLocation getLocation() {
        return this.location;
    }

    public int hashCode() {
        return this.codeValue.hashCode() + (this.location.hashCode() * 31);
    }

    public String toString() {
        return "NebulaFallbackReason(location=" + this.location + ", codeValue=" + this.codeValue + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
