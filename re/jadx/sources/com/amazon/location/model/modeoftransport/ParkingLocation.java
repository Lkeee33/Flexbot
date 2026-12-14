package com.amazon.location.model.modeoftransport;

import a.c$$ExternalSyntheticOutline0;
import android.location.Location;
import com.amazon.geo.routingv2.elcamino.modeoftransport.ModeOfTransportSource;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ParkingLocation.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u000bHÆ\u0003J=\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004J\n\u0010#\u001a\u00020\tHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/amazon/location/model/modeoftransport/ParkingLocation;", "", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "Ljava/util/Date;", "location", "Landroid/location/Location;", "source", "Lcom/amazon/geo/routingv2/elcamino/modeoftransport/ModeOfTransportSource;", "uuid", "", "metrics", "Lcom/amazon/location/model/modeoftransport/ParkingProcessingMetrics;", "<init>", "(Ljava/util/Date;Landroid/location/Location;Lcom/amazon/geo/routingv2/elcamino/modeoftransport/ModeOfTransportSource;Ljava/lang/String;Lcom/amazon/location/model/modeoftransport/ParkingProcessingMetrics;)V", "getTimestamp", "()Ljava/util/Date;", "getLocation", "()Landroid/location/Location;", "getSource", "()Lcom/amazon/geo/routingv2/elcamino/modeoftransport/ModeOfTransportSource;", "getUuid", "()Ljava/lang/String;", "getMetrics", "()Lcom/amazon/location/model/modeoftransport/ParkingProcessingMetrics;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ParkingLocation {
    private final Location location;
    private final ParkingProcessingMetrics metrics;
    private final ModeOfTransportSource source;
    private final Date timestamp;
    private final String uuid;

    public ParkingLocation(Date timestamp, Location location, ModeOfTransportSource source, String uuid, ParkingProcessingMetrics parkingProcessingMetrics) {
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.timestamp = timestamp;
        this.location = location;
        this.source = source;
        this.uuid = uuid;
        this.metrics = parkingProcessingMetrics;
    }

    public static /* synthetic */ ParkingLocation copy$default(ParkingLocation parkingLocation, Date date, Location location, ModeOfTransportSource modeOfTransportSource, String str, ParkingProcessingMetrics parkingProcessingMetrics, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            date = parkingLocation.timestamp;
        }
        if ((i2 & 2) != 0) {
            location = parkingLocation.location;
        }
        if ((i2 & 4) != 0) {
            modeOfTransportSource = parkingLocation.source;
        }
        if ((i2 & 8) != 0) {
            str = parkingLocation.uuid;
        }
        if ((i2 & 16) != 0) {
            parkingProcessingMetrics = parkingLocation.metrics;
        }
        ParkingProcessingMetrics parkingProcessingMetrics2 = parkingProcessingMetrics;
        ModeOfTransportSource modeOfTransportSource2 = modeOfTransportSource;
        return parkingLocation.copy(date, location, modeOfTransportSource2, str, parkingProcessingMetrics2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Date getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Location getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ModeOfTransportSource getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ParkingProcessingMetrics getMetrics() {
        return this.metrics;
    }

    public final ParkingLocation copy(Date timestamp, Location location, ModeOfTransportSource source, String uuid, ParkingProcessingMetrics metrics) {
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return new ParkingLocation(timestamp, location, source, uuid, metrics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParkingLocation)) {
            return false;
        }
        ParkingLocation parkingLocation = (ParkingLocation) other;
        return Intrinsics.areEqual(this.timestamp, parkingLocation.timestamp) && Intrinsics.areEqual(this.location, parkingLocation.location) && this.source == parkingLocation.source && Intrinsics.areEqual(this.uuid, parkingLocation.uuid) && Intrinsics.areEqual(this.metrics, parkingLocation.metrics);
    }

    public final Location getLocation() {
        return this.location;
    }

    public final ParkingProcessingMetrics getMetrics() {
        return this.metrics;
    }

    public final ModeOfTransportSource getSource() {
        return this.source;
    }

    public final Date getTimestamp() {
        return this.timestamp;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m((this.source.hashCode() + ((this.location.hashCode() + (this.timestamp.hashCode() * 31)) * 31)) * 31, 31, this.uuid);
        ParkingProcessingMetrics parkingProcessingMetrics = this.metrics;
        return iM + (parkingProcessingMetrics == null ? 0 : parkingProcessingMetrics.hashCode());
    }

    public String toString() {
        return "ParkingLocation(timestamp=" + this.timestamp + ", location=" + this.location + ", source=" + this.source + ", uuid=" + this.uuid + ", metrics=" + this.metrics + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
