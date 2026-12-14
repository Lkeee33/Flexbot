package com.amazon.geo.routingv2.elcamino.modeoftransport;

import android.location.Location;
import com.amazon.eva.core.internal.config.ConfigurationConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModeOfTransportState.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003J3\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/amazon/geo/routingv2/elcamino/modeoftransport/ModeOfTransportState;", "", ConfigurationConstants.AttrKeys.mode, "Lcom/amazon/geo/routingv2/elcamino/modeoftransport/ModeOfTransport;", "source", "Lcom/amazon/geo/routingv2/elcamino/modeoftransport/ModeOfTransportSource;", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "Ljava/util/Date;", "location", "Landroid/location/Location;", "<init>", "(Lcom/amazon/geo/routingv2/elcamino/modeoftransport/ModeOfTransport;Lcom/amazon/geo/routingv2/elcamino/modeoftransport/ModeOfTransportSource;Ljava/util/Date;Landroid/location/Location;)V", "(Lcom/amazon/geo/routingv2/elcamino/modeoftransport/ModeOfTransport;Lcom/amazon/geo/routingv2/elcamino/modeoftransport/ModeOfTransportSource;Landroid/location/Location;)V", "getMode", "()Lcom/amazon/geo/routingv2/elcamino/modeoftransport/ModeOfTransport;", "getSource", "()Lcom/amazon/geo/routingv2/elcamino/modeoftransport/ModeOfTransportSource;", "getTimestamp", "()Ljava/util/Date;", "getLocation", "()Landroid/location/Location;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ModeOfTransportState {
    private final Location location;
    private final ModeOfTransport mode;
    private final ModeOfTransportSource source;
    private final Date timestamp;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ModeOfTransportState(ModeOfTransport mode, ModeOfTransportSource source, Location location) {
        this(mode, source, new Date(), location);
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(source, "source");
    }

    public ModeOfTransportState(ModeOfTransport mode, ModeOfTransportSource source, Date timestamp, Location location) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        this.mode = mode;
        this.source = source;
        this.timestamp = timestamp;
        this.location = location;
    }

    public static /* synthetic */ ModeOfTransportState copy$default(ModeOfTransportState modeOfTransportState, ModeOfTransport modeOfTransport, ModeOfTransportSource modeOfTransportSource, Date date, Location location, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            modeOfTransport = modeOfTransportState.mode;
        }
        if ((i2 & 2) != 0) {
            modeOfTransportSource = modeOfTransportState.source;
        }
        if ((i2 & 4) != 0) {
            date = modeOfTransportState.timestamp;
        }
        if ((i2 & 8) != 0) {
            location = modeOfTransportState.location;
        }
        return modeOfTransportState.copy(modeOfTransport, modeOfTransportSource, date, location);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ModeOfTransport getMode() {
        return this.mode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ModeOfTransportSource getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Date getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Location getLocation() {
        return this.location;
    }

    public final ModeOfTransportState copy(ModeOfTransport mode, ModeOfTransportSource source, Date timestamp, Location location) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        return new ModeOfTransportState(mode, source, timestamp, location);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModeOfTransportState)) {
            return false;
        }
        ModeOfTransportState modeOfTransportState = (ModeOfTransportState) other;
        return this.mode == modeOfTransportState.mode && this.source == modeOfTransportState.source && Intrinsics.areEqual(this.timestamp, modeOfTransportState.timestamp) && Intrinsics.areEqual(this.location, modeOfTransportState.location);
    }

    public final Location getLocation() {
        return this.location;
    }

    public final ModeOfTransport getMode() {
        return this.mode;
    }

    public final ModeOfTransportSource getSource() {
        return this.source;
    }

    public final Date getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        int iHashCode = (this.timestamp.hashCode() + ((this.source.hashCode() + (this.mode.hashCode() * 31)) * 31)) * 31;
        Location location = this.location;
        return iHashCode + (location == null ? 0 : location.hashCode());
    }

    public String toString() {
        return "ModeOfTransportState(mode=" + this.mode + ", source=" + this.source + ", timestamp=" + this.timestamp + ", location=" + this.location + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
