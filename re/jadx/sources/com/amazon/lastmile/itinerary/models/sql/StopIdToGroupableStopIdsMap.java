package com.amazon.lastmile.itinerary.models.sql;

import app.cash.sqldelight.ColumnAdapter;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StopIdToGroupableStopIdsMap.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/lastmile/itinerary/models/sql/StopIdToGroupableStopIdsMap;", "", "id", "", "groupableStopIds", "", "<init>", "(Ljava/lang/String;Ljava/util/Set;)V", "getId", "()Ljava/lang/String;", "getGroupableStopIds", "()Ljava/util/Set;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Adapter", "itinerary-data-layer-internal.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StopIdToGroupableStopIdsMap {
    private final Set<String> groupableStopIds;
    private final String id;

    /* JADX INFO: compiled from: StopIdToGroupableStopIdsMap.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B!\u0012\u0018\u0010\u0002\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007R#\u0010\u0002\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/amazon/lastmile/itinerary/models/sql/StopIdToGroupableStopIdsMap$Adapter;", "", "groupableStopIdsAdapter", "Lapp/cash/sqldelight/ColumnAdapter;", "", "", "<init>", "(Lapp/cash/sqldelight/ColumnAdapter;)V", "getGroupableStopIdsAdapter", "()Lapp/cash/sqldelight/ColumnAdapter;", "itinerary-data-layer-internal.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Adapter {
        private final ColumnAdapter<Set<String>, String> groupableStopIdsAdapter;

        public Adapter(ColumnAdapter<Set<String>, String> groupableStopIdsAdapter) {
            Intrinsics.checkNotNullParameter(groupableStopIdsAdapter, "groupableStopIdsAdapter");
            this.groupableStopIdsAdapter = groupableStopIdsAdapter;
        }

        public final ColumnAdapter<Set<String>, String> getGroupableStopIdsAdapter() {
            return this.groupableStopIdsAdapter;
        }
    }

    public StopIdToGroupableStopIdsMap(String id, Set<String> groupableStopIds) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(groupableStopIds, "groupableStopIds");
        this.id = id;
        this.groupableStopIds = groupableStopIds;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StopIdToGroupableStopIdsMap copy$default(StopIdToGroupableStopIdsMap stopIdToGroupableStopIdsMap, String str, Set set, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = stopIdToGroupableStopIdsMap.id;
        }
        if ((i2 & 2) != 0) {
            set = stopIdToGroupableStopIdsMap.groupableStopIds;
        }
        return stopIdToGroupableStopIdsMap.copy(str, set);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final Set<String> component2() {
        return this.groupableStopIds;
    }

    public final StopIdToGroupableStopIdsMap copy(String id, Set<String> groupableStopIds) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(groupableStopIds, "groupableStopIds");
        return new StopIdToGroupableStopIdsMap(id, groupableStopIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StopIdToGroupableStopIdsMap)) {
            return false;
        }
        StopIdToGroupableStopIdsMap stopIdToGroupableStopIdsMap = (StopIdToGroupableStopIdsMap) other;
        return Intrinsics.areEqual(this.id, stopIdToGroupableStopIdsMap.id) && Intrinsics.areEqual(this.groupableStopIds, stopIdToGroupableStopIdsMap.groupableStopIds);
    }

    public final Set<String> getGroupableStopIds() {
        return this.groupableStopIds;
    }

    public final String getId() {
        return this.id;
    }

    public int hashCode() {
        return this.groupableStopIds.hashCode() + (this.id.hashCode() * 31);
    }

    public String toString() {
        return "StopIdToGroupableStopIdsMap(id=" + this.id + ", groupableStopIds=" + this.groupableStopIds + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
