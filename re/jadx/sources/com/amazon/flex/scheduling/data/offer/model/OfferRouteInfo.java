package com.amazon.flex.scheduling.data.offer.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.forwardnode.business.metrics.ForwardNodeMetricsHelper;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Offer.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003JK\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u001d\u001a\u00020\u001eJ\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0083\u0004J\n\u0010#\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010$\u001a\u00020\nHÖ\u0081\u0004J\u0016\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u001eR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000f¨\u0006*"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/OfferRouteInfo;", "Landroid/os/Parcelable;", "travelDistanceInfo", "Lcom/amazon/flex/scheduling/data/offer/model/TravelDistanceInfo;", ForwardNodeMetricsHelper.ForwardNodeUiElement.PACKAGE_INFO, "Lcom/amazon/flex/scheduling/data/offer/model/PackageInfo;", "estimatedTravelToStation", "Lcom/amazon/flex/scheduling/data/offer/model/EstimatedTravelToStation;", "routePostalCodes", "", "", "stemInTravelDistance", "<init>", "(Lcom/amazon/flex/scheduling/data/offer/model/TravelDistanceInfo;Lcom/amazon/flex/scheduling/data/offer/model/PackageInfo;Lcom/amazon/flex/scheduling/data/offer/model/EstimatedTravelToStation;Ljava/util/List;Lcom/amazon/flex/scheduling/data/offer/model/TravelDistanceInfo;)V", "getTravelDistanceInfo", "()Lcom/amazon/flex/scheduling/data/offer/model/TravelDistanceInfo;", "getPackageInfo", "()Lcom/amazon/flex/scheduling/data/offer/model/PackageInfo;", "getEstimatedTravelToStation", "()Lcom/amazon/flex/scheduling/data/offer/model/EstimatedTravelToStation;", "getRoutePostalCodes", "()Ljava/util/List;", "getStemInTravelDistance", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OfferRouteInfo implements Parcelable {
    private final EstimatedTravelToStation estimatedTravelToStation;
    private final PackageInfo packageInfo;
    private final List<String> routePostalCodes;
    private final TravelDistanceInfo stemInTravelDistance;
    private final TravelDistanceInfo travelDistanceInfo;
    public static final Parcelable.Creator<OfferRouteInfo> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Offer.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OfferRouteInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OfferRouteInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OfferRouteInfo(parcel.readInt() == 0 ? null : TravelDistanceInfo.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : PackageInfo.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : EstimatedTravelToStation.CREATOR.createFromParcel(parcel), parcel.createStringArrayList(), parcel.readInt() != 0 ? TravelDistanceInfo.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OfferRouteInfo[] newArray(int i2) {
            return new OfferRouteInfo[i2];
        }
    }

    public OfferRouteInfo() {
        this(null, null, null, null, null, 31, null);
    }

    public OfferRouteInfo(TravelDistanceInfo travelDistanceInfo, PackageInfo packageInfo, EstimatedTravelToStation estimatedTravelToStation, List<String> list, TravelDistanceInfo travelDistanceInfo2) {
        this.travelDistanceInfo = travelDistanceInfo;
        this.packageInfo = packageInfo;
        this.estimatedTravelToStation = estimatedTravelToStation;
        this.routePostalCodes = list;
        this.stemInTravelDistance = travelDistanceInfo2;
    }

    public /* synthetic */ OfferRouteInfo(TravelDistanceInfo travelDistanceInfo, PackageInfo packageInfo, EstimatedTravelToStation estimatedTravelToStation, List list, TravelDistanceInfo travelDistanceInfo2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : travelDistanceInfo, (i2 & 2) != 0 ? null : packageInfo, (i2 & 4) != 0 ? null : estimatedTravelToStation, (i2 & 8) != 0 ? null : list, (i2 & 16) != 0 ? null : travelDistanceInfo2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OfferRouteInfo copy$default(OfferRouteInfo offerRouteInfo, TravelDistanceInfo travelDistanceInfo, PackageInfo packageInfo, EstimatedTravelToStation estimatedTravelToStation, List list, TravelDistanceInfo travelDistanceInfo2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            travelDistanceInfo = offerRouteInfo.travelDistanceInfo;
        }
        if ((i2 & 2) != 0) {
            packageInfo = offerRouteInfo.packageInfo;
        }
        if ((i2 & 4) != 0) {
            estimatedTravelToStation = offerRouteInfo.estimatedTravelToStation;
        }
        if ((i2 & 8) != 0) {
            list = offerRouteInfo.routePostalCodes;
        }
        if ((i2 & 16) != 0) {
            travelDistanceInfo2 = offerRouteInfo.stemInTravelDistance;
        }
        TravelDistanceInfo travelDistanceInfo3 = travelDistanceInfo2;
        EstimatedTravelToStation estimatedTravelToStation2 = estimatedTravelToStation;
        return offerRouteInfo.copy(travelDistanceInfo, packageInfo, estimatedTravelToStation2, list, travelDistanceInfo3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TravelDistanceInfo getTravelDistanceInfo() {
        return this.travelDistanceInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PackageInfo getPackageInfo() {
        return this.packageInfo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final EstimatedTravelToStation getEstimatedTravelToStation() {
        return this.estimatedTravelToStation;
    }

    public final List<String> component4() {
        return this.routePostalCodes;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TravelDistanceInfo getStemInTravelDistance() {
        return this.stemInTravelDistance;
    }

    public final OfferRouteInfo copy(TravelDistanceInfo travelDistanceInfo, PackageInfo packageInfo, EstimatedTravelToStation estimatedTravelToStation, List<String> routePostalCodes, TravelDistanceInfo stemInTravelDistance) {
        return new OfferRouteInfo(travelDistanceInfo, packageInfo, estimatedTravelToStation, routePostalCodes, stemInTravelDistance);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfferRouteInfo)) {
            return false;
        }
        OfferRouteInfo offerRouteInfo = (OfferRouteInfo) other;
        return Intrinsics.areEqual(this.travelDistanceInfo, offerRouteInfo.travelDistanceInfo) && Intrinsics.areEqual(this.packageInfo, offerRouteInfo.packageInfo) && Intrinsics.areEqual(this.estimatedTravelToStation, offerRouteInfo.estimatedTravelToStation) && Intrinsics.areEqual(this.routePostalCodes, offerRouteInfo.routePostalCodes) && Intrinsics.areEqual(this.stemInTravelDistance, offerRouteInfo.stemInTravelDistance);
    }

    public final EstimatedTravelToStation getEstimatedTravelToStation() {
        return this.estimatedTravelToStation;
    }

    public final PackageInfo getPackageInfo() {
        return this.packageInfo;
    }

    public final List<String> getRoutePostalCodes() {
        return this.routePostalCodes;
    }

    public final TravelDistanceInfo getStemInTravelDistance() {
        return this.stemInTravelDistance;
    }

    public final TravelDistanceInfo getTravelDistanceInfo() {
        return this.travelDistanceInfo;
    }

    public int hashCode() {
        TravelDistanceInfo travelDistanceInfo = this.travelDistanceInfo;
        int iHashCode = (travelDistanceInfo == null ? 0 : travelDistanceInfo.hashCode()) * 31;
        PackageInfo packageInfo = this.packageInfo;
        int iHashCode2 = (iHashCode + (packageInfo == null ? 0 : packageInfo.hashCode())) * 31;
        EstimatedTravelToStation estimatedTravelToStation = this.estimatedTravelToStation;
        int iHashCode3 = (iHashCode2 + (estimatedTravelToStation == null ? 0 : estimatedTravelToStation.hashCode())) * 31;
        List<String> list = this.routePostalCodes;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        TravelDistanceInfo travelDistanceInfo2 = this.stemInTravelDistance;
        return iHashCode4 + (travelDistanceInfo2 != null ? travelDistanceInfo2.hashCode() : 0);
    }

    public String toString() {
        return "OfferRouteInfo(travelDistanceInfo=" + this.travelDistanceInfo + ", packageInfo=" + this.packageInfo + ", estimatedTravelToStation=" + this.estimatedTravelToStation + ", routePostalCodes=" + this.routePostalCodes + ", stemInTravelDistance=" + this.stemInTravelDistance + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        TravelDistanceInfo travelDistanceInfo = this.travelDistanceInfo;
        if (travelDistanceInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            travelDistanceInfo.writeToParcel(dest, flags);
        }
        PackageInfo packageInfo = this.packageInfo;
        if (packageInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            packageInfo.writeToParcel(dest, flags);
        }
        EstimatedTravelToStation estimatedTravelToStation = this.estimatedTravelToStation;
        if (estimatedTravelToStation == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            estimatedTravelToStation.writeToParcel(dest, flags);
        }
        dest.writeStringList(this.routePostalCodes);
        TravelDistanceInfo travelDistanceInfo2 = this.stemInTravelDistance;
        if (travelDistanceInfo2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            travelDistanceInfo2.writeToParcel(dest, flags);
        }
    }
}
