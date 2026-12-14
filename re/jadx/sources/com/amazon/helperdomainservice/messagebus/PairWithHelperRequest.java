package com.amazon.helperdomainservice.messagebus;

import a.D$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PairWithHelperRequest.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007HÆ\u0003JC\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/amazon/helperdomainservice/messagebus/PairWithHelperRequest;", "", "messageMetadata", "Lcom/amazon/helperdomainservice/messagebus/MessageMetadata;", "driverShortSessionId", "", "helperDeviceIds", "", "helperShortSessionIdList", "(Lcom/amazon/helperdomainservice/messagebus/MessageMetadata;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getDriverShortSessionId", "()Ljava/lang/String;", "getHelperDeviceIds", "()Ljava/util/List;", "getHelperShortSessionIdList", "getMessageMetadata", "()Lcom/amazon/helperdomainservice/messagebus/MessageMetadata;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "HelperDomainServiceMessageBusModel-Android"}, k = 1, mv = {1, 1, 16})
public final /* data */ class PairWithHelperRequest {
    private final String driverShortSessionId;
    private final List<String> helperDeviceIds;
    private final List<String> helperShortSessionIdList;
    private final MessageMetadata messageMetadata;

    public PairWithHelperRequest(MessageMetadata messageMetadata) {
        this(messageMetadata, null, null, null, 14, null);
    }

    public PairWithHelperRequest(MessageMetadata messageMetadata, String str) {
        this(messageMetadata, str, null, null, 12, null);
    }

    public PairWithHelperRequest(MessageMetadata messageMetadata, String str, List<String> list) {
        this(messageMetadata, str, list, null, 8, null);
    }

    public PairWithHelperRequest(MessageMetadata messageMetadata, String str, List<String> list, List<String> list2) {
        Intrinsics.checkParameterIsNotNull(messageMetadata, "messageMetadata");
        this.messageMetadata = messageMetadata;
        this.driverShortSessionId = str;
        this.helperDeviceIds = list;
        this.helperShortSessionIdList = list2;
    }

    public /* synthetic */ PairWithHelperRequest(MessageMetadata messageMetadata, String str, List list, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(messageMetadata, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : list, (i2 & 8) != 0 ? null : list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PairWithHelperRequest copy$default(PairWithHelperRequest pairWithHelperRequest, MessageMetadata messageMetadata, String str, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            messageMetadata = pairWithHelperRequest.messageMetadata;
        }
        if ((i2 & 2) != 0) {
            str = pairWithHelperRequest.driverShortSessionId;
        }
        if ((i2 & 4) != 0) {
            list = pairWithHelperRequest.helperDeviceIds;
        }
        if ((i2 & 8) != 0) {
            list2 = pairWithHelperRequest.helperShortSessionIdList;
        }
        return pairWithHelperRequest.copy(messageMetadata, str, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MessageMetadata getMessageMetadata() {
        return this.messageMetadata;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDriverShortSessionId() {
        return this.driverShortSessionId;
    }

    public final List<String> component3() {
        return this.helperDeviceIds;
    }

    public final List<String> component4() {
        return this.helperShortSessionIdList;
    }

    public final PairWithHelperRequest copy(MessageMetadata messageMetadata, String driverShortSessionId, List<String> helperDeviceIds, List<String> helperShortSessionIdList) {
        Intrinsics.checkParameterIsNotNull(messageMetadata, "messageMetadata");
        return new PairWithHelperRequest(messageMetadata, driverShortSessionId, helperDeviceIds, helperShortSessionIdList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PairWithHelperRequest)) {
            return false;
        }
        PairWithHelperRequest pairWithHelperRequest = (PairWithHelperRequest) other;
        return Intrinsics.areEqual(this.messageMetadata, pairWithHelperRequest.messageMetadata) && Intrinsics.areEqual(this.driverShortSessionId, pairWithHelperRequest.driverShortSessionId) && Intrinsics.areEqual(this.helperDeviceIds, pairWithHelperRequest.helperDeviceIds) && Intrinsics.areEqual(this.helperShortSessionIdList, pairWithHelperRequest.helperShortSessionIdList);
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

    public final MessageMetadata getMessageMetadata() {
        return this.messageMetadata;
    }

    public int hashCode() {
        MessageMetadata messageMetadata = this.messageMetadata;
        int iHashCode = (messageMetadata != null ? messageMetadata.hashCode() : 0) * 31;
        String str = this.driverShortSessionId;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        List<String> list = this.helperDeviceIds;
        int iHashCode3 = (iHashCode2 + (list != null ? list.hashCode() : 0)) * 31;
        List<String> list2 = this.helperShortSessionIdList;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PairWithHelperRequest(messageMetadata=");
        sb.append(this.messageMetadata);
        sb.append(", driverShortSessionId=");
        sb.append(this.driverShortSessionId);
        sb.append(", helperDeviceIds=");
        sb.append(this.helperDeviceIds);
        sb.append(", helperShortSessionIdList=");
        return D$$ExternalSyntheticOutline0.m(sb, this.helperShortSessionIdList, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
