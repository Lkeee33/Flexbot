package com.amazon.lastmile.itinerary.models.sql;

import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline0;
import app.cash.sqldelight.ColumnAdapter;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StopPosition.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/lastmile/itinerary/models/sql/StopPosition;", "", "stopId", "", "stopSequenceNumber", "", "<init>", "(Ljava/lang/String;I)V", "getStopId", "()Ljava/lang/String;", "getStopSequenceNumber", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "Adapter", "itinerary-data-layer-internal.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StopPosition {
    private final String stopId;
    private final int stopSequenceNumber;

    /* JADX INFO: compiled from: StopPosition.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/amazon/lastmile/itinerary/models/sql/StopPosition$Adapter;", "", "stopSequenceNumberAdapter", "Lapp/cash/sqldelight/ColumnAdapter;", "", "", "<init>", "(Lapp/cash/sqldelight/ColumnAdapter;)V", "getStopSequenceNumberAdapter", "()Lapp/cash/sqldelight/ColumnAdapter;", "itinerary-data-layer-internal.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Adapter {
        private final ColumnAdapter<Integer, Long> stopSequenceNumberAdapter;

        public Adapter(ColumnAdapter<Integer, Long> stopSequenceNumberAdapter) {
            Intrinsics.checkNotNullParameter(stopSequenceNumberAdapter, "stopSequenceNumberAdapter");
            this.stopSequenceNumberAdapter = stopSequenceNumberAdapter;
        }

        public final ColumnAdapter<Integer, Long> getStopSequenceNumberAdapter() {
            return this.stopSequenceNumberAdapter;
        }
    }

    public StopPosition(String stopId, int i2) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        this.stopId = stopId;
        this.stopSequenceNumber = i2;
    }

    public static /* synthetic */ StopPosition copy$default(StopPosition stopPosition, String str, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = stopPosition.stopId;
        }
        if ((i3 & 2) != 0) {
            i2 = stopPosition.stopSequenceNumber;
        }
        return stopPosition.copy(str, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getStopSequenceNumber() {
        return this.stopSequenceNumber;
    }

    public final StopPosition copy(String stopId, int stopSequenceNumber) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        return new StopPosition(stopId, stopSequenceNumber);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StopPosition)) {
            return false;
        }
        StopPosition stopPosition = (StopPosition) other;
        return Intrinsics.areEqual(this.stopId, stopPosition.stopId) && this.stopSequenceNumber == stopPosition.stopSequenceNumber;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public final int getStopSequenceNumber() {
        return this.stopSequenceNumber;
    }

    public int hashCode() {
        return Integer.hashCode(this.stopSequenceNumber) + (this.stopId.hashCode() * 31);
    }

    public String toString() {
        return AudioConfigUtil$$ExternalSyntheticOutline0.m(this.stopSequenceNumber, "StopPosition(stopId=", this.stopId, ", stopSequenceNumber=", CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
