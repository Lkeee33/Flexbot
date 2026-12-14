package com.amazon.lastmile.itinerary.models.sql;

import androidx.fragment.app.FragmentTransaction$$ExternalSyntheticOutline0;
import app.cash.sqldelight.ColumnAdapter;
import com.amazon.rabbit.android.data.stops.MagicStopsDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SubstopPosition.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/lastmile/itinerary/models/sql/SubstopPosition;", "", "stopId", "", MagicStopsDaoConstants.TABLE_SUBSTOPS, "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getStopId", "()Ljava/lang/String;", "getSubstops", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Adapter", "itinerary-data-layer-internal.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SubstopPosition {
    private final String stopId;
    private final List<String> substops;

    /* JADX INFO: compiled from: SubstopPosition.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B!\u0012\u0018\u0010\u0002\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007R#\u0010\u0002\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/amazon/lastmile/itinerary/models/sql/SubstopPosition$Adapter;", "", "substopsAdapter", "Lapp/cash/sqldelight/ColumnAdapter;", "", "", "<init>", "(Lapp/cash/sqldelight/ColumnAdapter;)V", "getSubstopsAdapter", "()Lapp/cash/sqldelight/ColumnAdapter;", "itinerary-data-layer-internal.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Adapter {
        private final ColumnAdapter<List<String>, String> substopsAdapter;

        public Adapter(ColumnAdapter<List<String>, String> substopsAdapter) {
            Intrinsics.checkNotNullParameter(substopsAdapter, "substopsAdapter");
            this.substopsAdapter = substopsAdapter;
        }

        public final ColumnAdapter<List<String>, String> getSubstopsAdapter() {
            return this.substopsAdapter;
        }
    }

    public SubstopPosition(String stopId, List<String> substops) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(substops, "substops");
        this.stopId = stopId;
        this.substops = substops;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SubstopPosition copy$default(SubstopPosition substopPosition, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = substopPosition.stopId;
        }
        if ((i2 & 2) != 0) {
            list = substopPosition.substops;
        }
        return substopPosition.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    public final List<String> component2() {
        return this.substops;
    }

    public final SubstopPosition copy(String stopId, List<String> substops) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(substops, "substops");
        return new SubstopPosition(stopId, substops);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubstopPosition)) {
            return false;
        }
        SubstopPosition substopPosition = (SubstopPosition) other;
        return Intrinsics.areEqual(this.stopId, substopPosition.stopId) && Intrinsics.areEqual(this.substops, substopPosition.substops);
    }

    public final String getStopId() {
        return this.stopId;
    }

    public final List<String> getSubstops() {
        return this.substops;
    }

    public int hashCode() {
        return this.substops.hashCode() + (this.stopId.hashCode() * 31);
    }

    public String toString() {
        return FragmentTransaction$$ExternalSyntheticOutline0.m("SubstopPosition(stopId=", this.stopId, ", substops=", CrashDetailKeys.CLOSED_PARENTHESIS, this.substops);
    }
}
