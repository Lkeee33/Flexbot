package com.amazon.lastmile.incidentreport.models;

import a.F$$ExternalSyntheticOutline0;
import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline1;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IncidentReportStopInfo.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/amazon/lastmile/incidentreport/models/IncidentReportStopInfo;", "Lcom/amazon/lastmile/incidentreport/models/IncidentReportLocationInput;", "stopId", "", "stopNumber", "", PlaceEnrichmentDaoImpl.COL_PLACE_ADDRESS, "Lcom/amazon/lastmile/incidentreport/models/IncidentAddress;", "geocode", "Lcom/amazon/lastmile/incidentreport/models/LatLng;", "<init>", "(Ljava/lang/String;ILcom/amazon/lastmile/incidentreport/models/IncidentAddress;Lcom/amazon/lastmile/incidentreport/models/LatLng;)V", "getStopId", "()Ljava/lang/String;", "getStopNumber", "()I", "getAddress", "()Lcom/amazon/lastmile/incidentreport/models/IncidentAddress;", "getGeocode", "()Lcom/amazon/lastmile/incidentreport/models/LatLng;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "incident-report-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class IncidentReportStopInfo implements IncidentReportLocationInput {
    public static final int $stable = 8;
    private final IncidentAddress address;
    private final LatLng geocode;
    private final String stopId;
    private final int stopNumber;

    public IncidentReportStopInfo(String stopId, int i2, IncidentAddress address, LatLng geocode) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(geocode, "geocode");
        this.stopId = stopId;
        this.stopNumber = i2;
        this.address = address;
        this.geocode = geocode;
    }

    public static /* synthetic */ IncidentReportStopInfo copy$default(IncidentReportStopInfo incidentReportStopInfo, String str, int i2, IncidentAddress incidentAddress, LatLng latLng, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = incidentReportStopInfo.stopId;
        }
        if ((i3 & 2) != 0) {
            i2 = incidentReportStopInfo.stopNumber;
        }
        if ((i3 & 4) != 0) {
            incidentAddress = incidentReportStopInfo.address;
        }
        if ((i3 & 8) != 0) {
            latLng = incidentReportStopInfo.geocode;
        }
        return incidentReportStopInfo.copy(str, i2, incidentAddress, latLng);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getStopNumber() {
        return this.stopNumber;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final IncidentAddress getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LatLng getGeocode() {
        return this.geocode;
    }

    public final IncidentReportStopInfo copy(String stopId, int stopNumber, IncidentAddress address, LatLng geocode) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(geocode, "geocode");
        return new IncidentReportStopInfo(stopId, stopNumber, address, geocode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IncidentReportStopInfo)) {
            return false;
        }
        IncidentReportStopInfo incidentReportStopInfo = (IncidentReportStopInfo) other;
        return Intrinsics.areEqual(this.stopId, incidentReportStopInfo.stopId) && this.stopNumber == incidentReportStopInfo.stopNumber && Intrinsics.areEqual(this.address, incidentReportStopInfo.address) && Intrinsics.areEqual(this.geocode, incidentReportStopInfo.geocode);
    }

    public final IncidentAddress getAddress() {
        return this.address;
    }

    public final LatLng getGeocode() {
        return this.geocode;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public final int getStopNumber() {
        return this.stopNumber;
    }

    public int hashCode() {
        return this.geocode.hashCode() + ((this.address.hashCode() + F$$ExternalSyntheticOutline0.m(this.stopNumber, this.stopId.hashCode() * 31, 31)) * 31);
    }

    public String toString() {
        String str = this.stopId;
        int i2 = this.stopNumber;
        IncidentAddress incidentAddress = this.address;
        LatLng latLng = this.geocode;
        StringBuilder sbM = AudioConfigUtil$$ExternalSyntheticOutline1.m(i2, "IncidentReportStopInfo(stopId=", str, ", stopNumber=", ", address=");
        sbM.append(incidentAddress);
        sbM.append(", geocode=");
        sbM.append(latLng);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
