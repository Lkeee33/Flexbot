package com.amazon.helperdomainservice.messagebus;

import a.D$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PairWithHelperRequestV2.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J9\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/helperdomainservice/messagebus/PairWithHelperRequestV2;", "", "driverShortSessionId", "", "helperDeviceIds", "", "helperShortSessionIdList", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getDriverShortSessionId", "()Ljava/lang/String;", "getHelperDeviceIds", "()Ljava/util/List;", "getHelperShortSessionIdList", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "HelperDomainServiceMessageBusModel-Android"}, k = 1, mv = {1, 1, 16})
public final /* data */ class PairWithHelperRequestV2 {
    private final String driverShortSessionId;
    private final List<String> helperDeviceIds;
    private final List<String> helperShortSessionIdList;

    public PairWithHelperRequestV2() {
        this(null, null, null, 7, null);
    }

    public PairWithHelperRequestV2(String str) {
        this(str, null, null, 6, null);
    }

    public PairWithHelperRequestV2(String str, List<String> list) {
        this(str, list, null, 4, null);
    }

    public PairWithHelperRequestV2(String str, List<String> list, List<String> list2) {
        this.driverShortSessionId = str;
        this.helperDeviceIds = list;
        this.helperShortSessionIdList = list2;
    }

    public /* synthetic */ PairWithHelperRequestV2(String str, List list, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : list, (i2 & 4) != 0 ? null : list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PairWithHelperRequestV2 copy$default(PairWithHelperRequestV2 pairWithHelperRequestV2, String str, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = pairWithHelperRequestV2.driverShortSessionId;
        }
        if ((i2 & 2) != 0) {
            list = pairWithHelperRequestV2.helperDeviceIds;
        }
        if ((i2 & 4) != 0) {
            list2 = pairWithHelperRequestV2.helperShortSessionIdList;
        }
        return pairWithHelperRequestV2.copy(str, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDriverShortSessionId() {
        return this.driverShortSessionId;
    }

    public final List<String> component2() {
        return this.helperDeviceIds;
    }

    public final List<String> component3() {
        return this.helperShortSessionIdList;
    }

    public final PairWithHelperRequestV2 copy(String driverShortSessionId, List<String> helperDeviceIds, List<String> helperShortSessionIdList) {
        return new PairWithHelperRequestV2(driverShortSessionId, helperDeviceIds, helperShortSessionIdList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PairWithHelperRequestV2)) {
            return false;
        }
        PairWithHelperRequestV2 pairWithHelperRequestV2 = (PairWithHelperRequestV2) other;
        return Intrinsics.areEqual(this.driverShortSessionId, pairWithHelperRequestV2.driverShortSessionId) && Intrinsics.areEqual(this.helperDeviceIds, pairWithHelperRequestV2.helperDeviceIds) && Intrinsics.areEqual(this.helperShortSessionIdList, pairWithHelperRequestV2.helperShortSessionIdList);
    }

    public final String getDriverShortSessionId() {
        return this.driverShortSessionId;
    }

    public final List<String> getHelperDeviceIds() {
        return this.helperDeviceIds;
    }

    public final List<String> getHelperShortSessionIdList() {
        return this.helperShortSessionIdList;
    }

    public int hashCode() {
        String str = this.driverShortSessionId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        List<String> list = this.helperDeviceIds;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        List<String> list2 = this.helperShortSessionIdList;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PairWithHelperRequestV2(driverShortSessionId=");
        sb.append(this.driverShortSessionId);
        sb.append(", helperDeviceIds=");
        sb.append(this.helperDeviceIds);
        sb.append(", helperShortSessionIdList=");
        return D$$ExternalSyntheticOutline0.m(sb, this.helperShortSessionIdList, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
