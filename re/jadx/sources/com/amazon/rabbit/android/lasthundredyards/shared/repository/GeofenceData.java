package com.amazon.rabbit.android.lasthundredyards.shared.repository;

import a.B$$ExternalSyntheticOutline0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.data.ptrs.model.TransportRequest;
import com.amazon.rabbit.android.data.stops.model.Stop;
import com.amazon.rabbit.android.data.stops.model.Substop;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LastHundredYardsRepository.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\u0010\u0010\u0005\u001a\f\u0012\b\u0012\u00060\u0007j\u0002`\b0\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u0014\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\u0013\u0010\u0015\u001a\f\u0012\b\u0012\u00060\u0007j\u0002`\b0\u0006HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\u0012\b\u0002\u0010\u0005\u001a\f\u0012\b\u0012\u00060\u0007j\u0002`\b0\u00062\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0005\u001a\f\u0012\b\u0012\u00060\u0007j\u0002`\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/shared/repository/GeofenceData;", "", "legacyStop", "Lcom/amazon/rabbit/android/data/stops/model/Stop;", "Lcom/amazon/rabbit/android/lasthundredyards/models/legacy/LegacyStop;", "legacySubstops", "", "Lcom/amazon/rabbit/android/data/stops/model/Substop;", "Lcom/amazon/rabbit/android/lasthundredyards/models/legacy/LegacySubstop;", "trs", "", "Lcom/amazon/rabbit/android/data/ptrs/model/TransportRequest;", "<init>", "(Lcom/amazon/rabbit/android/data/stops/model/Stop;Ljava/util/List;Ljava/util/Set;)V", "getLegacyStop", "()Lcom/amazon/rabbit/android/data/stops/model/Stop;", "getLegacySubstops", "()Ljava/util/List;", "getTrs", "()Ljava/util/Set;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "LastHundredYardsAndroid-Shared_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GeofenceData {
    private final Stop legacyStop;
    private final List<Substop> legacySubstops;
    private final Set<TransportRequest> trs;

    public GeofenceData(Stop legacyStop, List<Substop> legacySubstops, Set<TransportRequest> trs) {
        Intrinsics.checkNotNullParameter(legacyStop, "legacyStop");
        Intrinsics.checkNotNullParameter(legacySubstops, "legacySubstops");
        Intrinsics.checkNotNullParameter(trs, "trs");
        this.legacyStop = legacyStop;
        this.legacySubstops = legacySubstops;
        this.trs = trs;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GeofenceData copy$default(GeofenceData geofenceData, Stop stop, List list, Set set, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            stop = geofenceData.legacyStop;
        }
        if ((i2 & 2) != 0) {
            list = geofenceData.legacySubstops;
        }
        if ((i2 & 4) != 0) {
            set = geofenceData.trs;
        }
        return geofenceData.copy(stop, list, set);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Stop getLegacyStop() {
        return this.legacyStop;
    }

    public final List<Substop> component2() {
        return this.legacySubstops;
    }

    public final Set<TransportRequest> component3() {
        return this.trs;
    }

    public final GeofenceData copy(Stop legacyStop, List<Substop> legacySubstops, Set<TransportRequest> trs) {
        Intrinsics.checkNotNullParameter(legacyStop, "legacyStop");
        Intrinsics.checkNotNullParameter(legacySubstops, "legacySubstops");
        Intrinsics.checkNotNullParameter(trs, "trs");
        return new GeofenceData(legacyStop, legacySubstops, trs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeofenceData)) {
            return false;
        }
        GeofenceData geofenceData = (GeofenceData) other;
        return Intrinsics.areEqual(this.legacyStop, geofenceData.legacyStop) && Intrinsics.areEqual(this.legacySubstops, geofenceData.legacySubstops) && Intrinsics.areEqual(this.trs, geofenceData.trs);
    }

    public final Stop getLegacyStop() {
        return this.legacyStop;
    }

    public final List<Substop> getLegacySubstops() {
        return this.legacySubstops;
    }

    public final Set<TransportRequest> getTrs() {
        return this.trs;
    }

    public int hashCode() {
        return this.trs.hashCode() + B$$ExternalSyntheticOutline0.m(this.legacyStop.hashCode() * 31, 31, this.legacySubstops);
    }

    public String toString() {
        Stop stop = this.legacyStop;
        List<Substop> list = this.legacySubstops;
        Set<TransportRequest> set = this.trs;
        StringBuilder sb = new StringBuilder("GeofenceData(legacyStop=");
        sb.append(stop);
        sb.append(", legacySubstops=");
        sb.append(list);
        sb.append(", trs=");
        return FtsTableInfo$$ExternalSyntheticOutline1.m(sb, set, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
