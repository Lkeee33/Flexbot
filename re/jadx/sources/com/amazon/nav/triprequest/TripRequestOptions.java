package com.amazon.nav.triprequest;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.nav.HashCodeUtil;
import com.amazon.nav.transporter.Transporter;
import com.amazon.nav.wayfinding.WayfindingMode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TripRequestOptions.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 O2\u00020\u0001:\u0001OB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\u000e\u00107\u001a\u00020\u00002\u0006\u00108\u001a\u00020\"J\u0014\u00109\u001a\u00020\u00002\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\"0;J\u0014\u0010<\u001a\u00020\u00002\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\"0;J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010>\u001a\u00020\bJ\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010?\u001a\u00020\fJ\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010@\u001a\u00020\fJ\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010A\u001a\u00020\fJ\u000e\u0010\u0014\u001a\u00020\u00002\u0006\u0010B\u001a\u00020\fJ\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010C\u001a\u00020\fJ\u000e\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\fJ\u000e\u0010\u001e\u001a\u00020\u00002\u0006\u0010D\u001a\u00020\fJ\u000e\u0010\u001b\u001a\u00020\u00002\u0006\u0010E\u001a\u00020\u001aJ\u000e\u0010+\u001a\u00020\u00002\u0006\u0010+\u001a\u00020,J\u000e\u00101\u001a\u00020\u00002\u0006\u00101\u001a\u000202J\b\u0010F\u001a\u00020GH\u0016J\u0018\u0010H\u001a\u00020I2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010J\u001a\u00020GH\u0016J\u0014\u0010K\u001a\u00020\f2\b\u0010L\u001a\u0004\u0018\u00010MH\u0096\u0082\u0004J\n\u0010N\u001a\u00020GH\u0096\u0080\u0004R\"\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u001e\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u001e\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u001e\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u001e\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000fR\u001e\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0007\u001a\u00020\u001a@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001e\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u000fR*\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\"0!j\b\u0012\u0004\u0012\u00020\"`#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R*\u0010(\u001a\u0012\u0012\u0004\u0012\u00020\"0!j\b\u0012\u0004\u0012\u00020\"`#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'R\u001a\u0010+\u001a\u00020,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001a\u00101\u001a\u000202X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u0006P"}, d2 = {"Lcom/amazon/nav/triprequest/TripRequestOptions;", "Landroid/os/Parcelable;", "<init>", "()V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "value", "Lcom/amazon/nav/transporter/Transporter;", "transporter", "getTransporter", "()Lcom/amazon/nav/transporter/Transporter;", "", "avoidTolls", "getAvoidTolls", "()Z", "avoidHighways", "getAvoidHighways", "avoidFerries", "getAvoidFerries", "hovEnabled", "getHovEnabled", "trafficAware", "getTrafficAware", "offlineRoutingEnabled", "getOfflineRoutingEnabled", "", "hybridOfflineDelay", "getHybridOfflineDelay", "()D", "manualRouteRetry", "getManualRouteRetry", "waypoints", "Ljava/util/ArrayList;", "Lcom/amazon/nav/triprequest/TripWaypoint;", "Lkotlin/collections/ArrayList;", "getWaypoints", "()Ljava/util/ArrayList;", "setWaypoints", "(Ljava/util/ArrayList;)V", "remainingWaypoints", "getRemainingWaypoints", "setRemainingWaypoints", "wayfindingMode", "Lcom/amazon/nav/wayfinding/WayfindingMode;", "getWayfindingMode", "()Lcom/amazon/nav/wayfinding/WayfindingMode;", "setWayfindingMode", "(Lcom/amazon/nav/wayfinding/WayfindingMode;)V", "transportationMode", "Lcom/amazon/nav/triprequest/TransportationMode;", "getTransportationMode", "()Lcom/amazon/nav/triprequest/TransportationMode;", "setTransportationMode", "(Lcom/amazon/nav/triprequest/TransportationMode;)V", "addWaypoint", "waypoint", "addWaypoints", "additionalWaypoints", "", "addRemainingWaypoints", "remWaypoints", "transporterParam", "avoidTollsParam", "avoidHighwaysParam", "avoidFerriesParam", "hovEnabledParam", "trafficAwareParam", "isManualRetry", "hybridModeDelay", "describeContents", "", "writeToParcel", "", "flags", "equals", "other", "", "hashCode", "CREATOR", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TripRequestOptions implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private boolean avoidFerries;
    private boolean avoidHighways;
    private boolean avoidTolls;
    private boolean hovEnabled;
    private double hybridOfflineDelay;
    private boolean manualRouteRetry;
    private boolean offlineRoutingEnabled;
    private ArrayList<TripWaypoint> remainingWaypoints;
    private boolean trafficAware;
    private TransportationMode transportationMode;
    private Transporter transporter;
    private WayfindingMode wayfindingMode;
    private ArrayList<TripWaypoint> waypoints;

    /* JADX INFO: renamed from: com.amazon.nav.triprequest.TripRequestOptions$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TripRequestOptions.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/amazon/nav/triprequest/TripRequestOptions$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/amazon/nav/triprequest/TripRequestOptions;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", MetricsConfigurationConstants.SIZE_KEY, "", "(I)[Lcom/amazon/nav/triprequest/TripRequestOptions;", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<TripRequestOptions> {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TripRequestOptions createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new TripRequestOptions(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TripRequestOptions[] newArray(int size) {
            return new TripRequestOptions[size];
        }
    }

    public TripRequestOptions() {
        this.waypoints = new ArrayList<>();
        this.remainingWaypoints = new ArrayList<>();
        this.wayfindingMode = WayfindingMode.TURN_BY_TURN;
        this.transportationMode = TransportationMode.DRIVE;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TripRequestOptions(Parcel parcel) {
        WayfindingMode wayfindingModeValueOf;
        TransportationMode transportationModeValueOf;
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.readList(this.waypoints, TripWaypoint.class.getClassLoader());
        String string = parcel.readString();
        this.transportationMode = (string == null || (transportationModeValueOf = TransportationMode.valueOf(string)) == null) ? TransportationMode.DRIVE : transportationModeValueOf;
        String string2 = parcel.readString();
        this.wayfindingMode = (string2 == null || (wayfindingModeValueOf = WayfindingMode.valueOf(string2)) == null) ? WayfindingMode.TURN_BY_TURN : wayfindingModeValueOf;
        this.avoidTolls = parcel.readByte() != 0;
        this.avoidHighways = parcel.readByte() != 0;
        this.avoidFerries = parcel.readByte() != 0;
        this.hovEnabled = parcel.readByte() != 0;
        this.trafficAware = parcel.readByte() != 0;
        this.offlineRoutingEnabled = parcel.readByte() != 0;
        this.manualRouteRetry = parcel.readByte() != 0;
        this.hybridOfflineDelay = 0.0d;
        parcel.readList(this.remainingWaypoints, TripWaypoint.class.getClassLoader());
        this.transporter = (Transporter) parcel.readParcelable(Transporter.class.getClassLoader());
    }

    public final TripRequestOptions addRemainingWaypoints(List<TripWaypoint> remWaypoints) {
        Intrinsics.checkNotNullParameter(remWaypoints, "remWaypoints");
        this.remainingWaypoints.addAll(remWaypoints);
        return this;
    }

    public final TripRequestOptions addWaypoint(TripWaypoint waypoint) {
        Intrinsics.checkNotNullParameter(waypoint, "waypoint");
        this.waypoints.add(waypoint);
        return this;
    }

    public final TripRequestOptions addWaypoints(List<TripWaypoint> additionalWaypoints) {
        Intrinsics.checkNotNullParameter(additionalWaypoints, "additionalWaypoints");
        this.waypoints.addAll(additionalWaypoints);
        return this;
    }

    public final TripRequestOptions avoidFerries(boolean avoidFerriesParam) {
        this.avoidFerries = avoidFerriesParam;
        return this;
    }

    public final TripRequestOptions avoidHighways(boolean avoidHighwaysParam) {
        this.avoidHighways = avoidHighwaysParam;
        return this;
    }

    public final TripRequestOptions avoidTolls(boolean avoidTollsParam) {
        this.avoidTolls = avoidTollsParam;
        return this;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(TripRequestOptions.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.nav.triprequest.TripRequestOptions");
        TripRequestOptions tripRequestOptions = (TripRequestOptions) other;
        return Intrinsics.areEqual(this.waypoints, tripRequestOptions.waypoints) && this.transportationMode == tripRequestOptions.transportationMode && this.wayfindingMode == tripRequestOptions.wayfindingMode && this.avoidTolls == tripRequestOptions.avoidTolls && this.avoidHighways == tripRequestOptions.avoidHighways && this.avoidFerries == tripRequestOptions.avoidFerries && this.hovEnabled == tripRequestOptions.hovEnabled && this.trafficAware == tripRequestOptions.trafficAware && this.offlineRoutingEnabled == tripRequestOptions.offlineRoutingEnabled && this.manualRouteRetry == tripRequestOptions.manualRouteRetry && Double.valueOf(this.hybridOfflineDelay).equals(Double.valueOf(tripRequestOptions.hybridOfflineDelay)) && Intrinsics.areEqual(this.transporter, tripRequestOptions.transporter);
    }

    public final boolean getAvoidFerries() {
        return this.avoidFerries;
    }

    public final boolean getAvoidHighways() {
        return this.avoidHighways;
    }

    public final boolean getAvoidTolls() {
        return this.avoidTolls;
    }

    public final boolean getHovEnabled() {
        return this.hovEnabled;
    }

    public final double getHybridOfflineDelay() {
        return this.hybridOfflineDelay;
    }

    public final boolean getManualRouteRetry() {
        return this.manualRouteRetry;
    }

    public final boolean getOfflineRoutingEnabled() {
        return this.offlineRoutingEnabled;
    }

    public final ArrayList<TripWaypoint> getRemainingWaypoints() {
        return this.remainingWaypoints;
    }

    public final boolean getTrafficAware() {
        return this.trafficAware;
    }

    public final TransportationMode getTransportationMode() {
        return this.transportationMode;
    }

    public final Transporter getTransporter() {
        return this.transporter;
    }

    public final WayfindingMode getWayfindingMode() {
        return this.wayfindingMode;
    }

    public final ArrayList<TripWaypoint> getWaypoints() {
        return this.waypoints;
    }

    public int hashCode() {
        HashCodeUtil.Companion companion = HashCodeUtil.INSTANCE;
        int iHashCode = (((((((((((((companion.hashCode(this.wayfindingMode) + ((companion.hashCode(this.transportationMode) + ((companion.hashCode(this.waypoints) + 31) * 31)) * 31)) * 31) + (this.avoidTolls ? 1231 : 1237)) * 31) + (this.avoidHighways ? 1231 : 1237)) * 31) + (this.avoidFerries ? 1231 : 1237)) * 31) + (this.hovEnabled ? 1231 : 1237)) * 31) + (this.trafficAware ? 1231 : 1237)) * 31) + (this.offlineRoutingEnabled ? 1231 : 1237)) * 31;
        int i2 = this.manualRouteRetry ? 1231 : 1237;
        return companion.hashCode(this.transporter) + ((companion.hashCode(Double.valueOf(this.hybridOfflineDelay)) + ((iHashCode + i2) * 31)) * 31);
    }

    public final TripRequestOptions hovEnabled(boolean hovEnabledParam) {
        this.hovEnabled = hovEnabledParam;
        return this;
    }

    public final TripRequestOptions hybridOfflineDelay(double hybridModeDelay) {
        this.hybridOfflineDelay = hybridModeDelay;
        return this;
    }

    public final TripRequestOptions manualRouteRetry(boolean isManualRetry) {
        this.manualRouteRetry = isManualRetry;
        return this;
    }

    public final TripRequestOptions offlineRoutingEnabled(boolean offlineRoutingEnabled) {
        this.offlineRoutingEnabled = offlineRoutingEnabled;
        return this;
    }

    public final void setRemainingWaypoints(ArrayList<TripWaypoint> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.remainingWaypoints = arrayList;
    }

    public final void setTransportationMode(TransportationMode transportationMode) {
        Intrinsics.checkNotNullParameter(transportationMode, "<set-?>");
        this.transportationMode = transportationMode;
    }

    public final void setWayfindingMode(WayfindingMode wayfindingMode) {
        Intrinsics.checkNotNullParameter(wayfindingMode, "<set-?>");
        this.wayfindingMode = wayfindingMode;
    }

    public final void setWaypoints(ArrayList<TripWaypoint> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.waypoints = arrayList;
    }

    public final TripRequestOptions trafficAware(boolean trafficAwareParam) {
        this.trafficAware = trafficAwareParam;
        return this;
    }

    public final TripRequestOptions transportationMode(TransportationMode transportationMode) {
        Intrinsics.checkNotNullParameter(transportationMode, "transportationMode");
        this.transportationMode = transportationMode;
        return this;
    }

    public final TripRequestOptions transporter(Transporter transporterParam) {
        Intrinsics.checkNotNullParameter(transporterParam, "transporterParam");
        this.transporter = transporterParam;
        return this;
    }

    public final TripRequestOptions wayfindingMode(WayfindingMode wayfindingMode) {
        Intrinsics.checkNotNullParameter(wayfindingMode, "wayfindingMode");
        this.wayfindingMode = wayfindingMode;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeList(this.waypoints);
        parcel.writeSerializable(this.transportationMode);
        parcel.writeString(this.wayfindingMode.name());
        parcel.writeByte(this.avoidTolls ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.avoidHighways ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.avoidFerries ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.hovEnabled ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.trafficAware ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.offlineRoutingEnabled ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.manualRouteRetry ? (byte) 1 : (byte) 0);
        parcel.writeValue(Double.valueOf(this.hybridOfflineDelay));
        parcel.writeList(this.remainingWaypoints);
        parcel.writeParcelable(this.transporter, flags);
    }
}
