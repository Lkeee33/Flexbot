package com.amazon.rabbit.android.presentation.itinerary.list;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.itinerary.bulkdelivery.BulkDeliveryCardData;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContainerGroup.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0015\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0003J/\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0007HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/presentation/itinerary/list/ContainerGroupResult;", "", "groups", "", "Lcom/amazon/rabbit/android/presentation/itinerary/list/ContainerGroup;", "bulkDeliveryCardDataByStopKey", "", "", "Lcom/amazon/rabbit/android/presentation/itinerary/bulkdelivery/BulkDeliveryCardData;", "<init>", "(Ljava/util/List;Ljava/util/Map;)V", "getGroups", "()Ljava/util/List;", "getBulkDeliveryCardDataByStopKey", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ContainerGroupResult {
    private final Map<String, BulkDeliveryCardData> bulkDeliveryCardDataByStopKey;
    private final List<ContainerGroup> groups;

    public ContainerGroupResult(List<ContainerGroup> groups, Map<String, BulkDeliveryCardData> bulkDeliveryCardDataByStopKey) {
        Intrinsics.checkNotNullParameter(groups, "groups");
        Intrinsics.checkNotNullParameter(bulkDeliveryCardDataByStopKey, "bulkDeliveryCardDataByStopKey");
        this.groups = groups;
        this.bulkDeliveryCardDataByStopKey = bulkDeliveryCardDataByStopKey;
    }

    public /* synthetic */ ContainerGroupResult(List list, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i2 & 2) != 0 ? MapsKt__MapsKt.emptyMap() : map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ContainerGroupResult copy$default(ContainerGroupResult containerGroupResult, List list, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = containerGroupResult.groups;
        }
        if ((i2 & 2) != 0) {
            map = containerGroupResult.bulkDeliveryCardDataByStopKey;
        }
        return containerGroupResult.copy(list, map);
    }

    public final List<ContainerGroup> component1() {
        return this.groups;
    }

    public final Map<String, BulkDeliveryCardData> component2() {
        return this.bulkDeliveryCardDataByStopKey;
    }

    public final ContainerGroupResult copy(List<ContainerGroup> groups, Map<String, BulkDeliveryCardData> bulkDeliveryCardDataByStopKey) {
        Intrinsics.checkNotNullParameter(groups, "groups");
        Intrinsics.checkNotNullParameter(bulkDeliveryCardDataByStopKey, "bulkDeliveryCardDataByStopKey");
        return new ContainerGroupResult(groups, bulkDeliveryCardDataByStopKey);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContainerGroupResult)) {
            return false;
        }
        ContainerGroupResult containerGroupResult = (ContainerGroupResult) other;
        return Intrinsics.areEqual(this.groups, containerGroupResult.groups) && Intrinsics.areEqual(this.bulkDeliveryCardDataByStopKey, containerGroupResult.bulkDeliveryCardDataByStopKey);
    }

    public final Map<String, BulkDeliveryCardData> getBulkDeliveryCardDataByStopKey() {
        return this.bulkDeliveryCardDataByStopKey;
    }

    public final List<ContainerGroup> getGroups() {
        return this.groups;
    }

    public int hashCode() {
        return this.bulkDeliveryCardDataByStopKey.hashCode() + (this.groups.hashCode() * 31);
    }

    public String toString() {
        return "ContainerGroupResult(groups=" + this.groups + ", bulkDeliveryCardDataByStopKey=" + this.bulkDeliveryCardDataByStopKey + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
