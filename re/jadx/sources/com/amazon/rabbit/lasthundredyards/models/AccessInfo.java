package com.amazon.rabbit.lasthundredyards.models;

import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Location.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/AccessInfo;", "", PlaceEnrichmentDaoImpl.COL_PLACE_ACCESS_CODES, "", "", "isRemoteUnlockAvailable", "", "<init>", "(Ljava/util/List;Z)V", "getAccessCodes", "()Ljava/util/List;", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AccessInfo {
    private final List<String> accessCodes;
    private final boolean isRemoteUnlockAvailable;

    public AccessInfo(List<String> accessCodes, boolean z2) {
        Intrinsics.checkNotNullParameter(accessCodes, "accessCodes");
        this.accessCodes = accessCodes;
        this.isRemoteUnlockAvailable = z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AccessInfo copy$default(AccessInfo accessInfo, List list, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = accessInfo.accessCodes;
        }
        if ((i2 & 2) != 0) {
            z2 = accessInfo.isRemoteUnlockAvailable;
        }
        return accessInfo.copy(list, z2);
    }

    public final List<String> component1() {
        return this.accessCodes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsRemoteUnlockAvailable() {
        return this.isRemoteUnlockAvailable;
    }

    public final AccessInfo copy(List<String> accessCodes, boolean isRemoteUnlockAvailable) {
        Intrinsics.checkNotNullParameter(accessCodes, "accessCodes");
        return new AccessInfo(accessCodes, isRemoteUnlockAvailable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccessInfo)) {
            return false;
        }
        AccessInfo accessInfo = (AccessInfo) other;
        return Intrinsics.areEqual(this.accessCodes, accessInfo.accessCodes) && this.isRemoteUnlockAvailable == accessInfo.isRemoteUnlockAvailable;
    }

    public final List<String> getAccessCodes() {
        return this.accessCodes;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isRemoteUnlockAvailable) + (this.accessCodes.hashCode() * 31);
    }

    public final boolean isRemoteUnlockAvailable() {
        return this.isRemoteUnlockAvailable;
    }

    public String toString() {
        return "AccessInfo(accessCodes=" + this.accessCodes + ", isRemoteUnlockAvailable=" + this.isRemoteUnlockAvailable + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
