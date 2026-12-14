package com.amazon.lastmile.itinerary.models.sql;

import app.cash.sqldelight.ColumnAdapter;
import com.amazon.lastmile.itinerary.models.ItineraryVersionString;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.motivation.data.TransporterMotivationStateMachineProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItineraryVersion.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/lastmile/itinerary/models/sql/ItineraryVersion;", "", TransporterMotivationStateMachineProvider.ITINERARY_VERSION, "Lcom/amazon/lastmile/itinerary/models/ItineraryVersionString;", "<init>", "(Lcom/amazon/lastmile/itinerary/models/ItineraryVersionString;)V", "getItineraryVersion", "()Lcom/amazon/lastmile/itinerary/models/ItineraryVersionString;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Adapter", "itinerary-data-layer-internal.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ItineraryVersion {
    private final ItineraryVersionString itineraryVersion;

    /* JADX INFO: compiled from: ItineraryVersion.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/amazon/lastmile/itinerary/models/sql/ItineraryVersion$Adapter;", "", "itineraryVersionAdapter", "Lapp/cash/sqldelight/ColumnAdapter;", "Lcom/amazon/lastmile/itinerary/models/ItineraryVersionString;", "", "<init>", "(Lapp/cash/sqldelight/ColumnAdapter;)V", "getItineraryVersionAdapter", "()Lapp/cash/sqldelight/ColumnAdapter;", "itinerary-data-layer-internal.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Adapter {
        private final ColumnAdapter<ItineraryVersionString, String> itineraryVersionAdapter;

        public Adapter(ColumnAdapter<ItineraryVersionString, String> itineraryVersionAdapter) {
            Intrinsics.checkNotNullParameter(itineraryVersionAdapter, "itineraryVersionAdapter");
            this.itineraryVersionAdapter = itineraryVersionAdapter;
        }

        public final ColumnAdapter<ItineraryVersionString, String> getItineraryVersionAdapter() {
            return this.itineraryVersionAdapter;
        }
    }

    public ItineraryVersion(ItineraryVersionString itineraryVersion) {
        Intrinsics.checkNotNullParameter(itineraryVersion, "itineraryVersion");
        this.itineraryVersion = itineraryVersion;
    }

    public static /* synthetic */ ItineraryVersion copy$default(ItineraryVersion itineraryVersion, ItineraryVersionString itineraryVersionString, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            itineraryVersionString = itineraryVersion.itineraryVersion;
        }
        return itineraryVersion.copy(itineraryVersionString);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ItineraryVersionString getItineraryVersion() {
        return this.itineraryVersion;
    }

    public final ItineraryVersion copy(ItineraryVersionString itineraryVersion) {
        Intrinsics.checkNotNullParameter(itineraryVersion, "itineraryVersion");
        return new ItineraryVersion(itineraryVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ItineraryVersion) && Intrinsics.areEqual(this.itineraryVersion, ((ItineraryVersion) other).itineraryVersion);
    }

    public final ItineraryVersionString getItineraryVersion() {
        return this.itineraryVersion;
    }

    public int hashCode() {
        return this.itineraryVersion.hashCode();
    }

    public String toString() {
        return "ItineraryVersion(itineraryVersion=" + this.itineraryVersion + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
