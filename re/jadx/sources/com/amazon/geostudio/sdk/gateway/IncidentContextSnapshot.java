package com.amazon.geostudio.sdk.gateway;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import com.amazon.rabbit.widgets.homescreen.navigation.Workflow;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: IncidentContextSnapshot.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 ?2\u00020\u0001:\u0001?Bc\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u0010\u00106\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0002\u0010'J|\u00107\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÀ\u0001¢\u0006\u0004\b8\u00109J\u0014\u0010:\u001a\u00020*2\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010<\u001a\u00020=HÖ\u0081\u0004J\n\u0010>\u001a\u00020\tHÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\n\n\u0002\u0010(\u001a\u0004\b&\u0010'R\u0011\u0010)\u001a\u00020*8F¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0011\u0010-\u001a\u00020*8F¢\u0006\u0006\u001a\u0004\b-\u0010,¨\u0006@"}, d2 = {"Lcom/amazon/geostudio/sdk/gateway/IncidentContextSnapshot;", "", "location", "Lcom/amazon/geostudio/sdk/gateway/IncidentReporterLocation;", "currentAddress", "Lcom/amazon/geostudio/sdk/gateway/IncidentReporterAddress;", Workflow.CURRENT_STOP, "Lcom/amazon/geostudio/sdk/gateway/StopSelectionStop;", "reporterPhoneNumber", "", "transporter", "Lcom/amazon/geostudio/sdk/gateway/IncidentReporterTransporter;", "route", "Lcom/amazon/geostudio/sdk/gateway/IncidentReporterRoute;", "vehicle", "Lcom/amazon/geostudio/sdk/gateway/IncidentReporterVehicle;", RabbitGeoStudioLaunchContext.PARAM_APP, "Lcom/amazon/geostudio/sdk/gateway/IncidentReporterApp;", "incidentTimestampMillis", "", "<init>", "(Lcom/amazon/geostudio/sdk/gateway/IncidentReporterLocation;Lcom/amazon/geostudio/sdk/gateway/IncidentReporterAddress;Lcom/amazon/geostudio/sdk/gateway/StopSelectionStop;Ljava/lang/String;Lcom/amazon/geostudio/sdk/gateway/IncidentReporterTransporter;Lcom/amazon/geostudio/sdk/gateway/IncidentReporterRoute;Lcom/amazon/geostudio/sdk/gateway/IncidentReporterVehicle;Lcom/amazon/geostudio/sdk/gateway/IncidentReporterApp;Ljava/lang/Long;)V", "getLocation", "()Lcom/amazon/geostudio/sdk/gateway/IncidentReporterLocation;", "getCurrentAddress", "()Lcom/amazon/geostudio/sdk/gateway/IncidentReporterAddress;", "getCurrentStop", "()Lcom/amazon/geostudio/sdk/gateway/StopSelectionStop;", "getReporterPhoneNumber", "()Ljava/lang/String;", "getTransporter", "()Lcom/amazon/geostudio/sdk/gateway/IncidentReporterTransporter;", "getRoute", "()Lcom/amazon/geostudio/sdk/gateway/IncidentReporterRoute;", "getVehicle", "()Lcom/amazon/geostudio/sdk/gateway/IncidentReporterVehicle;", "getApp", "()Lcom/amazon/geostudio/sdk/gateway/IncidentReporterApp;", "getIncidentTimestampMillis", "()Ljava/lang/Long;", "Ljava/lang/Long;", "fillsContract", "", "getFillsContract", "()Z", "isEmpty", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "copy$GeoStudioAndroidSDK_release", "(Lcom/amazon/geostudio/sdk/gateway/IncidentReporterLocation;Lcom/amazon/geostudio/sdk/gateway/IncidentReporterAddress;Lcom/amazon/geostudio/sdk/gateway/StopSelectionStop;Ljava/lang/String;Lcom/amazon/geostudio/sdk/gateway/IncidentReporterTransporter;Lcom/amazon/geostudio/sdk/gateway/IncidentReporterRoute;Lcom/amazon/geostudio/sdk/gateway/IncidentReporterVehicle;Lcom/amazon/geostudio/sdk/gateway/IncidentReporterApp;Ljava/lang/Long;)Lcom/amazon/geostudio/sdk/gateway/IncidentContextSnapshot;", "equals", "other", "hashCode", "", "toString", "Companion", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class IncidentContextSnapshot {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final IncidentReporterApp app;
    private final IncidentReporterAddress currentAddress;
    private final StopSelectionStop currentStop;
    private final Long incidentTimestampMillis;
    private final IncidentReporterLocation location;
    private final String reporterPhoneNumber;
    private final IncidentReporterRoute route;
    private final IncidentReporterTransporter transporter;
    private final IncidentReporterVehicle vehicle;

    /* JADX INFO: compiled from: IncidentContextSnapshot.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jw\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0002\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/amazon/geostudio/sdk/gateway/IncidentContextSnapshot$Companion;", "", "<init>", "()V", "of", "Lcom/amazon/geostudio/sdk/gateway/IncidentContextSnapshot;", "location", "Lcom/amazon/geostudio/sdk/gateway/IncidentReporterLocation;", "currentAddress", "Lcom/amazon/geostudio/sdk/gateway/IncidentReporterAddress;", Workflow.CURRENT_STOP, "Lcom/amazon/geostudio/sdk/gateway/StopSelectionStop;", "reporterPhoneNumber", "", "transporter", "Lcom/amazon/geostudio/sdk/gateway/IncidentReporterTransporter;", "route", "Lcom/amazon/geostudio/sdk/gateway/IncidentReporterRoute;", "vehicle", "Lcom/amazon/geostudio/sdk/gateway/IncidentReporterVehicle;", RabbitGeoStudioLaunchContext.PARAM_APP, "Lcom/amazon/geostudio/sdk/gateway/IncidentReporterApp;", "incidentTimestampMillis", "", "(Lcom/amazon/geostudio/sdk/gateway/IncidentReporterLocation;Lcom/amazon/geostudio/sdk/gateway/IncidentReporterAddress;Lcom/amazon/geostudio/sdk/gateway/StopSelectionStop;Ljava/lang/String;Lcom/amazon/geostudio/sdk/gateway/IncidentReporterTransporter;Lcom/amazon/geostudio/sdk/gateway/IncidentReporterRoute;Lcom/amazon/geostudio/sdk/gateway/IncidentReporterVehicle;Lcom/amazon/geostudio/sdk/gateway/IncidentReporterApp;Ljava/lang/Long;)Lcom/amazon/geostudio/sdk/gateway/IncidentContextSnapshot;", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ IncidentContextSnapshot of$default(Companion companion, IncidentReporterLocation incidentReporterLocation, IncidentReporterAddress incidentReporterAddress, StopSelectionStop stopSelectionStop, String str, IncidentReporterTransporter incidentReporterTransporter, IncidentReporterRoute incidentReporterRoute, IncidentReporterVehicle incidentReporterVehicle, IncidentReporterApp incidentReporterApp, Long l2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                incidentReporterLocation = null;
            }
            if ((i2 & 2) != 0) {
                incidentReporterAddress = null;
            }
            if ((i2 & 4) != 0) {
                stopSelectionStop = null;
            }
            if ((i2 & 8) != 0) {
                str = null;
            }
            if ((i2 & 16) != 0) {
                incidentReporterTransporter = null;
            }
            if ((i2 & 32) != 0) {
                incidentReporterRoute = null;
            }
            if ((i2 & 64) != 0) {
                incidentReporterVehicle = null;
            }
            if ((i2 & 128) != 0) {
                incidentReporterApp = null;
            }
            if ((i2 & 256) != 0) {
                l2 = null;
            }
            return companion.of(incidentReporterLocation, incidentReporterAddress, stopSelectionStop, str, incidentReporterTransporter, incidentReporterRoute, incidentReporterVehicle, incidentReporterApp, l2);
        }

        public final IncidentContextSnapshot of(IncidentReporterLocation location, IncidentReporterAddress currentAddress, StopSelectionStop currentStop, String reporterPhoneNumber, IncidentReporterTransporter transporter, IncidentReporterRoute route, IncidentReporterVehicle vehicle, IncidentReporterApp app2, Long incidentTimestampMillis) {
            String string;
            return new IncidentContextSnapshot(location, currentAddress, currentStop, (reporterPhoneNumber == null || (string = StringsKt__StringsKt.trim((CharSequence) reporterPhoneNumber).toString()) == null || string.length() <= 0) ? null : string, transporter, route, vehicle, app2, incidentTimestampMillis);
        }
    }

    public IncidentContextSnapshot(IncidentReporterLocation incidentReporterLocation, IncidentReporterAddress incidentReporterAddress, StopSelectionStop stopSelectionStop, String str, IncidentReporterTransporter incidentReporterTransporter, IncidentReporterRoute incidentReporterRoute, IncidentReporterVehicle incidentReporterVehicle, IncidentReporterApp incidentReporterApp, Long l2) {
        this.location = incidentReporterLocation;
        this.currentAddress = incidentReporterAddress;
        this.currentStop = stopSelectionStop;
        this.reporterPhoneNumber = str;
        this.transporter = incidentReporterTransporter;
        this.route = incidentReporterRoute;
        this.vehicle = incidentReporterVehicle;
        this.app = incidentReporterApp;
        this.incidentTimestampMillis = l2;
    }

    public static /* synthetic */ IncidentContextSnapshot copy$GeoStudioAndroidSDK_release$default(IncidentContextSnapshot incidentContextSnapshot, IncidentReporterLocation incidentReporterLocation, IncidentReporterAddress incidentReporterAddress, StopSelectionStop stopSelectionStop, String str, IncidentReporterTransporter incidentReporterTransporter, IncidentReporterRoute incidentReporterRoute, IncidentReporterVehicle incidentReporterVehicle, IncidentReporterApp incidentReporterApp, Long l2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            incidentReporterLocation = incidentContextSnapshot.location;
        }
        if ((i2 & 2) != 0) {
            incidentReporterAddress = incidentContextSnapshot.currentAddress;
        }
        if ((i2 & 4) != 0) {
            stopSelectionStop = incidentContextSnapshot.currentStop;
        }
        if ((i2 & 8) != 0) {
            str = incidentContextSnapshot.reporterPhoneNumber;
        }
        if ((i2 & 16) != 0) {
            incidentReporterTransporter = incidentContextSnapshot.transporter;
        }
        if ((i2 & 32) != 0) {
            incidentReporterRoute = incidentContextSnapshot.route;
        }
        if ((i2 & 64) != 0) {
            incidentReporterVehicle = incidentContextSnapshot.vehicle;
        }
        if ((i2 & 128) != 0) {
            incidentReporterApp = incidentContextSnapshot.app;
        }
        if ((i2 & 256) != 0) {
            l2 = incidentContextSnapshot.incidentTimestampMillis;
        }
        IncidentReporterApp incidentReporterApp2 = incidentReporterApp;
        Long l3 = l2;
        IncidentReporterRoute incidentReporterRoute2 = incidentReporterRoute;
        IncidentReporterVehicle incidentReporterVehicle2 = incidentReporterVehicle;
        IncidentReporterTransporter incidentReporterTransporter2 = incidentReporterTransporter;
        StopSelectionStop stopSelectionStop2 = stopSelectionStop;
        return incidentContextSnapshot.copy$GeoStudioAndroidSDK_release(incidentReporterLocation, incidentReporterAddress, stopSelectionStop2, str, incidentReporterTransporter2, incidentReporterRoute2, incidentReporterVehicle2, incidentReporterApp2, l3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final IncidentReporterLocation getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final IncidentReporterAddress getCurrentAddress() {
        return this.currentAddress;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final StopSelectionStop getCurrentStop() {
        return this.currentStop;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getReporterPhoneNumber() {
        return this.reporterPhoneNumber;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final IncidentReporterTransporter getTransporter() {
        return this.transporter;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final IncidentReporterRoute getRoute() {
        return this.route;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final IncidentReporterVehicle getVehicle() {
        return this.vehicle;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final IncidentReporterApp getApp() {
        return this.app;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Long getIncidentTimestampMillis() {
        return this.incidentTimestampMillis;
    }

    public final IncidentContextSnapshot copy$GeoStudioAndroidSDK_release(IncidentReporterLocation location, IncidentReporterAddress currentAddress, StopSelectionStop currentStop, String reporterPhoneNumber, IncidentReporterTransporter transporter, IncidentReporterRoute route, IncidentReporterVehicle vehicle, IncidentReporterApp app2, Long incidentTimestampMillis) {
        return new IncidentContextSnapshot(location, currentAddress, currentStop, reporterPhoneNumber, transporter, route, vehicle, app2, incidentTimestampMillis);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IncidentContextSnapshot)) {
            return false;
        }
        IncidentContextSnapshot incidentContextSnapshot = (IncidentContextSnapshot) other;
        return Intrinsics.areEqual(this.location, incidentContextSnapshot.location) && Intrinsics.areEqual(this.currentAddress, incidentContextSnapshot.currentAddress) && Intrinsics.areEqual(this.currentStop, incidentContextSnapshot.currentStop) && Intrinsics.areEqual(this.reporterPhoneNumber, incidentContextSnapshot.reporterPhoneNumber) && Intrinsics.areEqual(this.transporter, incidentContextSnapshot.transporter) && Intrinsics.areEqual(this.route, incidentContextSnapshot.route) && Intrinsics.areEqual(this.vehicle, incidentContextSnapshot.vehicle) && Intrinsics.areEqual(this.app, incidentContextSnapshot.app) && Intrinsics.areEqual(this.incidentTimestampMillis, incidentContextSnapshot.incidentTimestampMillis);
    }

    public final IncidentReporterApp getApp() {
        return this.app;
    }

    public final IncidentReporterAddress getCurrentAddress() {
        return this.currentAddress;
    }

    public final StopSelectionStop getCurrentStop() {
        return this.currentStop;
    }

    public final boolean getFillsContract() {
        if (this.location == null) {
            return false;
        }
        IncidentReporterTransporter incidentReporterTransporter = this.transporter;
        return (incidentReporterTransporter != null ? incidentReporterTransporter.getTransporterType() : null) != null;
    }

    public final Long getIncidentTimestampMillis() {
        return this.incidentTimestampMillis;
    }

    public final IncidentReporterLocation getLocation() {
        return this.location;
    }

    public final String getReporterPhoneNumber() {
        return this.reporterPhoneNumber;
    }

    public final IncidentReporterRoute getRoute() {
        return this.route;
    }

    public final IncidentReporterTransporter getTransporter() {
        return this.transporter;
    }

    public final IncidentReporterVehicle getVehicle() {
        return this.vehicle;
    }

    public int hashCode() {
        IncidentReporterLocation incidentReporterLocation = this.location;
        int iHashCode = (incidentReporterLocation == null ? 0 : incidentReporterLocation.hashCode()) * 31;
        IncidentReporterAddress incidentReporterAddress = this.currentAddress;
        int iHashCode2 = (iHashCode + (incidentReporterAddress == null ? 0 : incidentReporterAddress.hashCode())) * 31;
        StopSelectionStop stopSelectionStop = this.currentStop;
        int iHashCode3 = (iHashCode2 + (stopSelectionStop == null ? 0 : stopSelectionStop.hashCode())) * 31;
        String str = this.reporterPhoneNumber;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        IncidentReporterTransporter incidentReporterTransporter = this.transporter;
        int iHashCode5 = (iHashCode4 + (incidentReporterTransporter == null ? 0 : incidentReporterTransporter.hashCode())) * 31;
        IncidentReporterRoute incidentReporterRoute = this.route;
        int iHashCode6 = (iHashCode5 + (incidentReporterRoute == null ? 0 : incidentReporterRoute.hashCode())) * 31;
        IncidentReporterVehicle incidentReporterVehicle = this.vehicle;
        int iHashCode7 = (iHashCode6 + (incidentReporterVehicle == null ? 0 : incidentReporterVehicle.hashCode())) * 31;
        IncidentReporterApp incidentReporterApp = this.app;
        int iHashCode8 = (iHashCode7 + (incidentReporterApp == null ? 0 : incidentReporterApp.hashCode())) * 31;
        Long l2 = this.incidentTimestampMillis;
        return iHashCode8 + (l2 != null ? l2.hashCode() : 0);
    }

    public final boolean isEmpty() {
        return this.location == null && this.currentAddress == null && this.currentStop == null && this.reporterPhoneNumber == null && this.transporter == null && this.route == null && this.vehicle == null && this.app == null;
    }

    public String toString() {
        IncidentReporterLocation incidentReporterLocation = this.location;
        IncidentReporterAddress incidentReporterAddress = this.currentAddress;
        StopSelectionStop stopSelectionStop = this.currentStop;
        String str = this.reporterPhoneNumber;
        IncidentReporterTransporter incidentReporterTransporter = this.transporter;
        IncidentReporterRoute incidentReporterRoute = this.route;
        IncidentReporterVehicle incidentReporterVehicle = this.vehicle;
        IncidentReporterApp incidentReporterApp = this.app;
        Long l2 = this.incidentTimestampMillis;
        StringBuilder sb = new StringBuilder("IncidentContextSnapshot(location=");
        sb.append(incidentReporterLocation);
        sb.append(", currentAddress=");
        sb.append(incidentReporterAddress);
        sb.append(", currentStop=");
        sb.append(stopSelectionStop);
        sb.append(", reporterPhoneNumber=");
        sb.append(str);
        sb.append(", transporter=");
        sb.append(incidentReporterTransporter);
        sb.append(", route=");
        sb.append(incidentReporterRoute);
        sb.append(", vehicle=");
        sb.append(incidentReporterVehicle);
        sb.append(", app=");
        sb.append(incidentReporterApp);
        sb.append(", incidentTimestampMillis=");
        return j$a$$ExternalSyntheticOutline0.m(sb, l2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
