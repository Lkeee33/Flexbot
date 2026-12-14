package com.amazon.nebulasdk.core.services.devicestatus;

import androidx.fragment.app.FragmentTransaction$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AccessPointStatusCacheKey.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/nebulasdk/core/services/devicestatus/AccessPointStatusCacheKey;", "", HandleDeliveryExceptionTask.KEY_ACCESS_POINT_ID, "", "sortedTrIds", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getAccessPointId", "()Ljava/lang/String;", "getSortedTrIds", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AccessPointStatusCacheKey {
    private final String accessPointId;
    private final List<String> sortedTrIds;

    public AccessPointStatusCacheKey(String accessPointId, List<String> sortedTrIds) {
        Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
        Intrinsics.checkNotNullParameter(sortedTrIds, "sortedTrIds");
        this.accessPointId = accessPointId;
        this.sortedTrIds = sortedTrIds;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AccessPointStatusCacheKey copy$default(AccessPointStatusCacheKey accessPointStatusCacheKey, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = accessPointStatusCacheKey.accessPointId;
        }
        if ((i2 & 2) != 0) {
            list = accessPointStatusCacheKey.sortedTrIds;
        }
        return accessPointStatusCacheKey.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessPointId() {
        return this.accessPointId;
    }

    public final List<String> component2() {
        return this.sortedTrIds;
    }

    public final AccessPointStatusCacheKey copy(String accessPointId, List<String> sortedTrIds) {
        Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
        Intrinsics.checkNotNullParameter(sortedTrIds, "sortedTrIds");
        return new AccessPointStatusCacheKey(accessPointId, sortedTrIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccessPointStatusCacheKey)) {
            return false;
        }
        AccessPointStatusCacheKey accessPointStatusCacheKey = (AccessPointStatusCacheKey) other;
        return Intrinsics.areEqual(this.accessPointId, accessPointStatusCacheKey.accessPointId) && Intrinsics.areEqual(this.sortedTrIds, accessPointStatusCacheKey.sortedTrIds);
    }

    public final String getAccessPointId() {
        return this.accessPointId;
    }

    public final List<String> getSortedTrIds() {
        return this.sortedTrIds;
    }

    public int hashCode() {
        return this.sortedTrIds.hashCode() + (this.accessPointId.hashCode() * 31);
    }

    public String toString() {
        return FragmentTransaction$$ExternalSyntheticOutline0.m("AccessPointStatusCacheKey(accessPointId=", this.accessPointId, ", sortedTrIds=", CrashDetailKeys.CLOSED_PARENTHESIS, this.sortedTrIds);
    }
}
