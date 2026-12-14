package com.amazon.lmmaps.poisearch;

import androidx.annotation.Keep;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CdaService.kt */
/* JADX INFO: loaded from: classes25.dex */
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/lmmaps/poisearch/CdaRoadEntry;", "", "addressId", "", "location", "Lcom/amazon/lmmaps/poisearch/CdaCoordinate;", "<init>", "(Ljava/lang/String;Lcom/amazon/lmmaps/poisearch/CdaCoordinate;)V", "getAddressId", "()Ljava/lang/String;", "getLocation", "()Lcom/amazon/lmmaps/poisearch/CdaCoordinate;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "LMMapsPoiSearch-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CdaRoadEntry {
    private final String addressId;
    private final CdaCoordinate location;

    /* JADX WARN: Multi-variable type inference failed */
    public CdaRoadEntry() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public CdaRoadEntry(String str, CdaCoordinate cdaCoordinate) {
        this.addressId = str;
        this.location = cdaCoordinate;
    }

    public /* synthetic */ CdaRoadEntry(String str, CdaCoordinate cdaCoordinate, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : cdaCoordinate);
    }

    public static /* synthetic */ CdaRoadEntry copy$default(CdaRoadEntry cdaRoadEntry, String str, CdaCoordinate cdaCoordinate, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = cdaRoadEntry.addressId;
        }
        if ((i2 & 2) != 0) {
            cdaCoordinate = cdaRoadEntry.location;
        }
        return cdaRoadEntry.copy(str, cdaCoordinate);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CdaCoordinate getLocation() {
        return this.location;
    }

    public final CdaRoadEntry copy(String addressId, CdaCoordinate location) {
        return new CdaRoadEntry(addressId, location);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CdaRoadEntry)) {
            return false;
        }
        CdaRoadEntry cdaRoadEntry = (CdaRoadEntry) other;
        return Intrinsics.areEqual(this.addressId, cdaRoadEntry.addressId) && Intrinsics.areEqual(this.location, cdaRoadEntry.location);
    }

    public final String getAddressId() {
        return this.addressId;
    }

    public final CdaCoordinate getLocation() {
        return this.location;
    }

    public int hashCode() {
        String str = this.addressId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        CdaCoordinate cdaCoordinate = this.location;
        return iHashCode + (cdaCoordinate != null ? cdaCoordinate.hashCode() : 0);
    }

    public String toString() {
        return "CdaRoadEntry(addressId=" + this.addressId + ", location=" + this.location + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
