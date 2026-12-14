package com.amazon.lastmile.itinerary.models.sql;

import app.cash.sqldelight.ColumnAdapter;
import com.amazon.lastmile.itinerary.models.bundles.StatusReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DependencyStatusReasonMap.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/lastmile/itinerary/models/sql/DependencyStatusReasonMap;", "", "id", "", "statusReason", "Lcom/amazon/lastmile/itinerary/models/bundles/StatusReason;", "<init>", "(Ljava/lang/String;Lcom/amazon/lastmile/itinerary/models/bundles/StatusReason;)V", "getId", "()Ljava/lang/String;", "getStatusReason", "()Lcom/amazon/lastmile/itinerary/models/bundles/StatusReason;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Adapter", "itinerary-data-layer-internal.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DependencyStatusReasonMap {
    private final String id;
    private final StatusReason statusReason;

    /* JADX INFO: compiled from: DependencyStatusReasonMap.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/amazon/lastmile/itinerary/models/sql/DependencyStatusReasonMap$Adapter;", "", "statusReasonAdapter", "Lapp/cash/sqldelight/ColumnAdapter;", "Lcom/amazon/lastmile/itinerary/models/bundles/StatusReason;", "", "<init>", "(Lapp/cash/sqldelight/ColumnAdapter;)V", "getStatusReasonAdapter", "()Lapp/cash/sqldelight/ColumnAdapter;", "itinerary-data-layer-internal.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Adapter {
        private final ColumnAdapter<StatusReason, String> statusReasonAdapter;

        public Adapter(ColumnAdapter<StatusReason, String> statusReasonAdapter) {
            Intrinsics.checkNotNullParameter(statusReasonAdapter, "statusReasonAdapter");
            this.statusReasonAdapter = statusReasonAdapter;
        }

        public final ColumnAdapter<StatusReason, String> getStatusReasonAdapter() {
            return this.statusReasonAdapter;
        }
    }

    public DependencyStatusReasonMap(String id, StatusReason statusReason) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(statusReason, "statusReason");
        this.id = id;
        this.statusReason = statusReason;
    }

    public static /* synthetic */ DependencyStatusReasonMap copy$default(DependencyStatusReasonMap dependencyStatusReasonMap, String str, StatusReason statusReason, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = dependencyStatusReasonMap.id;
        }
        if ((i2 & 2) != 0) {
            statusReason = dependencyStatusReasonMap.statusReason;
        }
        return dependencyStatusReasonMap.copy(str, statusReason);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final StatusReason getStatusReason() {
        return this.statusReason;
    }

    public final DependencyStatusReasonMap copy(String id, StatusReason statusReason) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(statusReason, "statusReason");
        return new DependencyStatusReasonMap(id, statusReason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DependencyStatusReasonMap)) {
            return false;
        }
        DependencyStatusReasonMap dependencyStatusReasonMap = (DependencyStatusReasonMap) other;
        return Intrinsics.areEqual(this.id, dependencyStatusReasonMap.id) && Intrinsics.areEqual(this.statusReason, dependencyStatusReasonMap.statusReason);
    }

    public final String getId() {
        return this.id;
    }

    public final StatusReason getStatusReason() {
        return this.statusReason;
    }

    public int hashCode() {
        return this.statusReason.hashCode() + (this.id.hashCode() * 31);
    }

    public String toString() {
        return "DependencyStatusReasonMap(id=" + this.id + ", statusReason=" + this.statusReason + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
