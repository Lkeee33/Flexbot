package com.amazon.lastmile.itinerary.models.sql;

import a.D$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import app.cash.sqldelight.ColumnAdapter;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TrIdToFulfillmentIdsMap.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0018B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/amazon/lastmile/itinerary/models/sql/TrIdToFulfillmentIdsMap;", "", "id", "", "key", "value_", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getKey", "getValue_", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Adapter", "itinerary-data-layer-internal.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TrIdToFulfillmentIdsMap {
    private final String id;
    private final String key;
    private final List<String> value_;

    /* JADX INFO: compiled from: TrIdToFulfillmentIdsMap.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B!\u0012\u0018\u0010\u0002\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007R#\u0010\u0002\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/amazon/lastmile/itinerary/models/sql/TrIdToFulfillmentIdsMap$Adapter;", "", "value_Adapter", "Lapp/cash/sqldelight/ColumnAdapter;", "", "", "<init>", "(Lapp/cash/sqldelight/ColumnAdapter;)V", "getValue_Adapter", "()Lapp/cash/sqldelight/ColumnAdapter;", "itinerary-data-layer-internal.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Adapter {
        private final ColumnAdapter<List<String>, String> value_Adapter;

        public Adapter(ColumnAdapter<List<String>, String> value_Adapter) {
            Intrinsics.checkNotNullParameter(value_Adapter, "value_Adapter");
            this.value_Adapter = value_Adapter;
        }

        public final ColumnAdapter<List<String>, String> getValue_Adapter() {
            return this.value_Adapter;
        }
    }

    public TrIdToFulfillmentIdsMap(String id, String key, List<String> value_) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value_, "value_");
        this.id = id;
        this.key = key;
        this.value_ = value_;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TrIdToFulfillmentIdsMap copy$default(TrIdToFulfillmentIdsMap trIdToFulfillmentIdsMap, String str, String str2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = trIdToFulfillmentIdsMap.id;
        }
        if ((i2 & 2) != 0) {
            str2 = trIdToFulfillmentIdsMap.key;
        }
        if ((i2 & 4) != 0) {
            list = trIdToFulfillmentIdsMap.value_;
        }
        return trIdToFulfillmentIdsMap.copy(str, str2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    public final List<String> component3() {
        return this.value_;
    }

    public final TrIdToFulfillmentIdsMap copy(String id, String key, List<String> value_) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value_, "value_");
        return new TrIdToFulfillmentIdsMap(id, key, value_);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrIdToFulfillmentIdsMap)) {
            return false;
        }
        TrIdToFulfillmentIdsMap trIdToFulfillmentIdsMap = (TrIdToFulfillmentIdsMap) other;
        return Intrinsics.areEqual(this.id, trIdToFulfillmentIdsMap.id) && Intrinsics.areEqual(this.key, trIdToFulfillmentIdsMap.key) && Intrinsics.areEqual(this.value_, trIdToFulfillmentIdsMap.value_);
    }

    public final String getId() {
        return this.id;
    }

    public final String getKey() {
        return this.key;
    }

    public final List<String> getValue_() {
        return this.value_;
    }

    public int hashCode() {
        return this.value_.hashCode() + c$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.key);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.key;
        return D$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("TrIdToFulfillmentIdsMap(id=", str, ", key=", str2, ", value_="), this.value_, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
