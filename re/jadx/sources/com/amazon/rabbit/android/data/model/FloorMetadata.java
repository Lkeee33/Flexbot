package com.amazon.rabbit.android.data.model;

import com.amazon.rabbit.android.data.deg.EnrichmentsDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;

/* JADX INFO: compiled from: FloorMetadata.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0005HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/data/model/FloorMetadata;", "", EnrichmentsDaoConstants.COL_FLOOR_INDEX, "", "floorDisplay", "", "<init>", "(Ljava/lang/Long;Ljava/lang/String;)V", "getFloorIndex", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getFloorDisplay", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/Long;Ljava/lang/String;)Lcom/amazon/rabbit/android/data/model/FloorMetadata;", "equals", "", "other", "hashCode", "", "toString", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class FloorMetadata {
    private final String floorDisplay;
    private final Long floorIndex;

    public FloorMetadata(Long l2, String str) {
        this.floorIndex = l2;
        this.floorDisplay = str;
    }

    public static /* synthetic */ FloorMetadata copy$default(FloorMetadata floorMetadata, Long l2, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            l2 = floorMetadata.floorIndex;
        }
        if ((i2 & 2) != 0) {
            str = floorMetadata.floorDisplay;
        }
        return floorMetadata.copy(l2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getFloorIndex() {
        return this.floorIndex;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFloorDisplay() {
        return this.floorDisplay;
    }

    public final FloorMetadata copy(Long floorIndex, String floorDisplay) {
        return new FloorMetadata(floorIndex, floorDisplay);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FloorMetadata)) {
            return false;
        }
        FloorMetadata floorMetadata = (FloorMetadata) other;
        return Intrinsics.areEqual(this.floorIndex, floorMetadata.floorIndex) && Intrinsics.areEqual(this.floorDisplay, floorMetadata.floorDisplay);
    }

    public final String getFloorDisplay() {
        return this.floorDisplay;
    }

    public final Long getFloorIndex() {
        return this.floorIndex;
    }

    public int hashCode() {
        Long l2 = this.floorIndex;
        int iHashCode = (l2 == null ? 0 : l2.hashCode()) * 31;
        String str = this.floorDisplay;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "FloorMetadata(floorIndex=" + this.floorIndex + ", floorDisplay=" + this.floorDisplay + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
