package com.amazon.rabbit.android.accessinformation.api.oneclickexit;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitjj.locationProvider.LocationFusionMetricConstants;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AccessStartOneClickExitTimerContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/oneclickexit/AccessStartOneClickExitTimerContract;", "", "primaryStopId", "", LocationFusionMetricConstants.KEY_SUBSTOP_IDS, "", "<init>", "(Ljava/lang/String;Ljava/util/Set;)V", "getPrimaryStopId", "()Ljava/lang/String;", "getSubstopIds", "()Ljava/util/Set;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AccessStartOneClickExitTimerContract {
    private final String primaryStopId;
    private final Set<String> substopIds;

    public AccessStartOneClickExitTimerContract(String str, Set<String> substopIds) {
        Intrinsics.checkNotNullParameter(substopIds, "substopIds");
        this.primaryStopId = str;
        this.substopIds = substopIds;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AccessStartOneClickExitTimerContract copy$default(AccessStartOneClickExitTimerContract accessStartOneClickExitTimerContract, String str, Set set, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = accessStartOneClickExitTimerContract.primaryStopId;
        }
        if ((i2 & 2) != 0) {
            set = accessStartOneClickExitTimerContract.substopIds;
        }
        return accessStartOneClickExitTimerContract.copy(str, set);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPrimaryStopId() {
        return this.primaryStopId;
    }

    public final Set<String> component2() {
        return this.substopIds;
    }

    public final AccessStartOneClickExitTimerContract copy(String primaryStopId, Set<String> substopIds) {
        Intrinsics.checkNotNullParameter(substopIds, "substopIds");
        return new AccessStartOneClickExitTimerContract(primaryStopId, substopIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccessStartOneClickExitTimerContract)) {
            return false;
        }
        AccessStartOneClickExitTimerContract accessStartOneClickExitTimerContract = (AccessStartOneClickExitTimerContract) other;
        return Intrinsics.areEqual(this.primaryStopId, accessStartOneClickExitTimerContract.primaryStopId) && Intrinsics.areEqual(this.substopIds, accessStartOneClickExitTimerContract.substopIds);
    }

    public final String getPrimaryStopId() {
        return this.primaryStopId;
    }

    public final Set<String> getSubstopIds() {
        return this.substopIds;
    }

    public int hashCode() {
        String str = this.primaryStopId;
        return this.substopIds.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public String toString() {
        return "AccessStartOneClickExitTimerContract(primaryStopId=" + this.primaryStopId + ", substopIds=" + this.substopIds + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
