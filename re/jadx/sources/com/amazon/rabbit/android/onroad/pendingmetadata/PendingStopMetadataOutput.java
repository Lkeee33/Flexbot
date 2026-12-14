package com.amazon.rabbit.android.onroad.pendingmetadata;

import com.amazon.lastmile.itinerary.models.Address;
import com.amazon.lastmile.itinerary.models.CompositeGraphLocation;
import com.amazon.lastmile.itinerary.models.Geocode;
import com.amazon.lastmile.itinerary.models.Stop;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PendingStopMetadataContract.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u0015\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\nHÆ\u0003J7\u0010\u0019\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/android/onroad/pendingmetadata/PendingStopMetadataOutput;", "", "stop", "Lcom/amazon/lastmile/itinerary/models/Stop;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/Stop;", PlaceEnrichmentDaoImpl.COL_PLACE_ADDRESS, "Lcom/amazon/lastmile/itinerary/models/Address;", "sideOfStreetData", "Lcom/amazon/lastmile/itinerary/models/CompositeGraphLocation;", "doorStepGeocode", "Lcom/amazon/lastmile/itinerary/models/Geocode;", "<init>", "(Lcom/amazon/lastmile/itinerary/models/Stop;Lcom/amazon/lastmile/itinerary/models/Address;Lcom/amazon/lastmile/itinerary/models/CompositeGraphLocation;Lcom/amazon/lastmile/itinerary/models/Geocode;)V", "getStop", "()Lcom/amazon/lastmile/itinerary/models/Stop;", "getAddress", "()Lcom/amazon/lastmile/itinerary/models/Address;", "getSideOfStreetData", "()Lcom/amazon/lastmile/itinerary/models/CompositeGraphLocation;", "getDoorStepGeocode", "()Lcom/amazon/lastmile/itinerary/models/Geocode;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PendingStopMetadataOutput {
    private final Address address;
    private final Geocode doorStepGeocode;
    private final CompositeGraphLocation sideOfStreetData;
    private final Stop stop;

    public PendingStopMetadataOutput(Stop stop, Address address, CompositeGraphLocation compositeGraphLocation, Geocode doorStepGeocode) {
        Intrinsics.checkNotNullParameter(stop, "stop");
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(doorStepGeocode, "doorStepGeocode");
        this.stop = stop;
        this.address = address;
        this.sideOfStreetData = compositeGraphLocation;
        this.doorStepGeocode = doorStepGeocode;
    }

    public static /* synthetic */ PendingStopMetadataOutput copy$default(PendingStopMetadataOutput pendingStopMetadataOutput, Stop stop, Address address, CompositeGraphLocation compositeGraphLocation, Geocode geocode, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            stop = pendingStopMetadataOutput.stop;
        }
        if ((i2 & 2) != 0) {
            address = pendingStopMetadataOutput.address;
        }
        if ((i2 & 4) != 0) {
            compositeGraphLocation = pendingStopMetadataOutput.sideOfStreetData;
        }
        if ((i2 & 8) != 0) {
            geocode = pendingStopMetadataOutput.doorStepGeocode;
        }
        return pendingStopMetadataOutput.copy(stop, address, compositeGraphLocation, geocode);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Stop getStop() {
        return this.stop;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Address getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CompositeGraphLocation getSideOfStreetData() {
        return this.sideOfStreetData;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Geocode getDoorStepGeocode() {
        return this.doorStepGeocode;
    }

    public final PendingStopMetadataOutput copy(Stop stop, Address address, CompositeGraphLocation sideOfStreetData, Geocode doorStepGeocode) {
        Intrinsics.checkNotNullParameter(stop, "stop");
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(doorStepGeocode, "doorStepGeocode");
        return new PendingStopMetadataOutput(stop, address, sideOfStreetData, doorStepGeocode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PendingStopMetadataOutput)) {
            return false;
        }
        PendingStopMetadataOutput pendingStopMetadataOutput = (PendingStopMetadataOutput) other;
        return Intrinsics.areEqual(this.stop, pendingStopMetadataOutput.stop) && Intrinsics.areEqual(this.address, pendingStopMetadataOutput.address) && Intrinsics.areEqual(this.sideOfStreetData, pendingStopMetadataOutput.sideOfStreetData) && Intrinsics.areEqual(this.doorStepGeocode, pendingStopMetadataOutput.doorStepGeocode);
    }

    public final Address getAddress() {
        return this.address;
    }

    public final Geocode getDoorStepGeocode() {
        return this.doorStepGeocode;
    }

    public final CompositeGraphLocation getSideOfStreetData() {
        return this.sideOfStreetData;
    }

    public final Stop getStop() {
        return this.stop;
    }

    public int hashCode() {
        int iHashCode = (this.address.hashCode() + (this.stop.hashCode() * 31)) * 31;
        CompositeGraphLocation compositeGraphLocation = this.sideOfStreetData;
        return this.doorStepGeocode.hashCode() + ((iHashCode + (compositeGraphLocation == null ? 0 : compositeGraphLocation.hashCode())) * 31);
    }

    public String toString() {
        return "PendingStopMetadataOutput(stop=" + this.stop + ", address=" + this.address + ", sideOfStreetData=" + this.sideOfStreetData + ", doorStepGeocode=" + this.doorStepGeocode + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
