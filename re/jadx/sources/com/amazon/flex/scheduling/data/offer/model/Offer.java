package com.amazon.flex.scheduling.data.offer.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.map.models.SchedulingMapCoverage;
import com.amazon.flex.scheduling.shared.models.AccessibilityInfo;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Offer.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\n\u0010*\u001a\u00020+H\u0096\u0080\u0004J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010/\u001a\u00020\tHÆ\u0003J\u0017\u00100\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000bHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0013HÆ\u0003Jo\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÆ\u0001J\u0006\u00105\u001a\u00020\rJ\u0014\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u000109HÖ\u0083\u0004J\n\u0010:\u001a\u00020\rHÖ\u0081\u0004J\u0016\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR(\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)¨\u0006@"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/Offer;", "Landroid/os/Parcelable;", "offerInfo", "Lcom/amazon/flex/scheduling/data/offer/model/OfferInfo;", "priceInfo", "Lcom/amazon/flex/scheduling/data/offer/model/OfferPriceInfo;", "offerRouteInfo", "Lcom/amazon/flex/scheduling/data/offer/model/OfferRouteInfo;", "serviceTypeName", "Lcom/amazon/flex/scheduling/data/offer/model/ServiceTypeName;", "deliveryRequest", "Lkotlin/Pair;", "", "", "accessibilityInfo", "Lcom/amazon/flex/scheduling/shared/models/AccessibilityInfo;", "additionalOfferDetails", "Lcom/amazon/flex/scheduling/data/offer/model/AdditionalOfferDetails;", "mapCoverage", "Lcom/amazon/flex/scheduling/map/models/SchedulingMapCoverage;", "<init>", "(Lcom/amazon/flex/scheduling/data/offer/model/OfferInfo;Lcom/amazon/flex/scheduling/data/offer/model/OfferPriceInfo;Lcom/amazon/flex/scheduling/data/offer/model/OfferRouteInfo;Lcom/amazon/flex/scheduling/data/offer/model/ServiceTypeName;Lkotlin/Pair;Lcom/amazon/flex/scheduling/shared/models/AccessibilityInfo;Lcom/amazon/flex/scheduling/data/offer/model/AdditionalOfferDetails;Lcom/amazon/flex/scheduling/map/models/SchedulingMapCoverage;)V", "getOfferInfo", "()Lcom/amazon/flex/scheduling/data/offer/model/OfferInfo;", "getPriceInfo", "()Lcom/amazon/flex/scheduling/data/offer/model/OfferPriceInfo;", "getOfferRouteInfo", "()Lcom/amazon/flex/scheduling/data/offer/model/OfferRouteInfo;", "getServiceTypeName", "()Lcom/amazon/flex/scheduling/data/offer/model/ServiceTypeName;", "setServiceTypeName", "(Lcom/amazon/flex/scheduling/data/offer/model/ServiceTypeName;)V", "getDeliveryRequest", "()Lkotlin/Pair;", "setDeliveryRequest", "(Lkotlin/Pair;)V", "getAccessibilityInfo", "()Lcom/amazon/flex/scheduling/shared/models/AccessibilityInfo;", "getAdditionalOfferDetails", "()Lcom/amazon/flex/scheduling/data/offer/model/AdditionalOfferDetails;", "getMapCoverage", "()Lcom/amazon/flex/scheduling/map/models/SchedulingMapCoverage;", "toString", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "describeContents", "equals", "", "other", "", "hashCode", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Offer implements Parcelable {
    private final AccessibilityInfo accessibilityInfo;
    private final AdditionalOfferDetails additionalOfferDetails;
    private Pair<Double, Integer> deliveryRequest;
    private final SchedulingMapCoverage mapCoverage;
    private final OfferInfo offerInfo;
    private final OfferRouteInfo offerRouteInfo;
    private final OfferPriceInfo priceInfo;
    private ServiceTypeName serviceTypeName;
    public static final Parcelable.Creator<Offer> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Offer.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<Offer> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Offer createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new Offer(OfferInfo.CREATOR.createFromParcel(parcel), OfferPriceInfo.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : OfferRouteInfo.CREATOR.createFromParcel(parcel), ServiceTypeName.valueOf(parcel.readString()), (Pair) parcel.readSerializable(), parcel.readInt() == 0 ? null : AccessibilityInfo.CREATOR.createFromParcel(parcel), (AdditionalOfferDetails) parcel.readParcelable(Offer.class.getClassLoader()), parcel.readInt() != 0 ? SchedulingMapCoverage.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Offer[] newArray(int i2) {
            return new Offer[i2];
        }
    }

    public Offer(OfferInfo offerInfo, OfferPriceInfo priceInfo, OfferRouteInfo offerRouteInfo, ServiceTypeName serviceTypeName, Pair<Double, Integer> pair, AccessibilityInfo accessibilityInfo, AdditionalOfferDetails additionalOfferDetails, SchedulingMapCoverage schedulingMapCoverage) {
        Intrinsics.checkNotNullParameter(offerInfo, "offerInfo");
        Intrinsics.checkNotNullParameter(priceInfo, "priceInfo");
        Intrinsics.checkNotNullParameter(serviceTypeName, "serviceTypeName");
        this.offerInfo = offerInfo;
        this.priceInfo = priceInfo;
        this.offerRouteInfo = offerRouteInfo;
        this.serviceTypeName = serviceTypeName;
        this.deliveryRequest = pair;
        this.accessibilityInfo = accessibilityInfo;
        this.additionalOfferDetails = additionalOfferDetails;
        this.mapCoverage = schedulingMapCoverage;
    }

    public /* synthetic */ Offer(OfferInfo offerInfo, OfferPriceInfo offerPriceInfo, OfferRouteInfo offerRouteInfo, ServiceTypeName serviceTypeName, Pair pair, AccessibilityInfo accessibilityInfo, AdditionalOfferDetails additionalOfferDetails, SchedulingMapCoverage schedulingMapCoverage, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(offerInfo, offerPriceInfo, (i2 & 4) != 0 ? null : offerRouteInfo, (i2 & 8) != 0 ? ServiceTypeName.UNDEFINED : serviceTypeName, (i2 & 16) != 0 ? null : pair, (i2 & 32) != 0 ? null : accessibilityInfo, (i2 & 64) != 0 ? null : additionalOfferDetails, (i2 & 128) != 0 ? null : schedulingMapCoverage);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Offer copy$default(Offer offer, OfferInfo offerInfo, OfferPriceInfo offerPriceInfo, OfferRouteInfo offerRouteInfo, ServiceTypeName serviceTypeName, Pair pair, AccessibilityInfo accessibilityInfo, AdditionalOfferDetails additionalOfferDetails, SchedulingMapCoverage schedulingMapCoverage, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            offerInfo = offer.offerInfo;
        }
        if ((i2 & 2) != 0) {
            offerPriceInfo = offer.priceInfo;
        }
        if ((i2 & 4) != 0) {
            offerRouteInfo = offer.offerRouteInfo;
        }
        if ((i2 & 8) != 0) {
            serviceTypeName = offer.serviceTypeName;
        }
        if ((i2 & 16) != 0) {
            pair = offer.deliveryRequest;
        }
        if ((i2 & 32) != 0) {
            accessibilityInfo = offer.accessibilityInfo;
        }
        if ((i2 & 64) != 0) {
            additionalOfferDetails = offer.additionalOfferDetails;
        }
        if ((i2 & 128) != 0) {
            schedulingMapCoverage = offer.mapCoverage;
        }
        AdditionalOfferDetails additionalOfferDetails2 = additionalOfferDetails;
        SchedulingMapCoverage schedulingMapCoverage2 = schedulingMapCoverage;
        Pair pair2 = pair;
        AccessibilityInfo accessibilityInfo2 = accessibilityInfo;
        return offer.copy(offerInfo, offerPriceInfo, offerRouteInfo, serviceTypeName, pair2, accessibilityInfo2, additionalOfferDetails2, schedulingMapCoverage2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OfferInfo getOfferInfo() {
        return this.offerInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OfferPriceInfo getPriceInfo() {
        return this.priceInfo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OfferRouteInfo getOfferRouteInfo() {
        return this.offerRouteInfo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ServiceTypeName getServiceTypeName() {
        return this.serviceTypeName;
    }

    public final Pair<Double, Integer> component5() {
        return this.deliveryRequest;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final AccessibilityInfo getAccessibilityInfo() {
        return this.accessibilityInfo;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final AdditionalOfferDetails getAdditionalOfferDetails() {
        return this.additionalOfferDetails;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final SchedulingMapCoverage getMapCoverage() {
        return this.mapCoverage;
    }

    public final Offer copy(OfferInfo offerInfo, OfferPriceInfo priceInfo, OfferRouteInfo offerRouteInfo, ServiceTypeName serviceTypeName, Pair<Double, Integer> deliveryRequest, AccessibilityInfo accessibilityInfo, AdditionalOfferDetails additionalOfferDetails, SchedulingMapCoverage mapCoverage) {
        Intrinsics.checkNotNullParameter(offerInfo, "offerInfo");
        Intrinsics.checkNotNullParameter(priceInfo, "priceInfo");
        Intrinsics.checkNotNullParameter(serviceTypeName, "serviceTypeName");
        return new Offer(offerInfo, priceInfo, offerRouteInfo, serviceTypeName, deliveryRequest, accessibilityInfo, additionalOfferDetails, mapCoverage);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Offer)) {
            return false;
        }
        Offer offer = (Offer) other;
        return Intrinsics.areEqual(this.offerInfo, offer.offerInfo) && Intrinsics.areEqual(this.priceInfo, offer.priceInfo) && Intrinsics.areEqual(this.offerRouteInfo, offer.offerRouteInfo) && this.serviceTypeName == offer.serviceTypeName && Intrinsics.areEqual(this.deliveryRequest, offer.deliveryRequest) && Intrinsics.areEqual(this.accessibilityInfo, offer.accessibilityInfo) && Intrinsics.areEqual(this.additionalOfferDetails, offer.additionalOfferDetails) && Intrinsics.areEqual(this.mapCoverage, offer.mapCoverage);
    }

    public final AccessibilityInfo getAccessibilityInfo() {
        return this.accessibilityInfo;
    }

    public final AdditionalOfferDetails getAdditionalOfferDetails() {
        return this.additionalOfferDetails;
    }

    public final Pair<Double, Integer> getDeliveryRequest() {
        return this.deliveryRequest;
    }

    public final SchedulingMapCoverage getMapCoverage() {
        return this.mapCoverage;
    }

    public final OfferInfo getOfferInfo() {
        return this.offerInfo;
    }

    public final OfferRouteInfo getOfferRouteInfo() {
        return this.offerRouteInfo;
    }

    public final OfferPriceInfo getPriceInfo() {
        return this.priceInfo;
    }

    public final ServiceTypeName getServiceTypeName() {
        return this.serviceTypeName;
    }

    public int hashCode() {
        int iHashCode = (this.priceInfo.hashCode() + (this.offerInfo.hashCode() * 31)) * 31;
        OfferRouteInfo offerRouteInfo = this.offerRouteInfo;
        int iHashCode2 = (this.serviceTypeName.hashCode() + ((iHashCode + (offerRouteInfo == null ? 0 : offerRouteInfo.hashCode())) * 31)) * 31;
        Pair<Double, Integer> pair = this.deliveryRequest;
        int iHashCode3 = (iHashCode2 + (pair == null ? 0 : pair.hashCode())) * 31;
        AccessibilityInfo accessibilityInfo = this.accessibilityInfo;
        int iHashCode4 = (iHashCode3 + (accessibilityInfo == null ? 0 : accessibilityInfo.hashCode())) * 31;
        AdditionalOfferDetails additionalOfferDetails = this.additionalOfferDetails;
        int iHashCode5 = (iHashCode4 + (additionalOfferDetails == null ? 0 : additionalOfferDetails.hashCode())) * 31;
        SchedulingMapCoverage schedulingMapCoverage = this.mapCoverage;
        return iHashCode5 + (schedulingMapCoverage != null ? schedulingMapCoverage.hashCode() : 0);
    }

    public final void setDeliveryRequest(Pair<Double, Integer> pair) {
        this.deliveryRequest = pair;
    }

    public final void setServiceTypeName(ServiceTypeName serviceTypeName) {
        Intrinsics.checkNotNullParameter(serviceTypeName, "<set-?>");
        this.serviceTypeName = serviceTypeName;
    }

    public String toString() {
        return "Offer(details: " + this.offerInfo + ", price: " + this.priceInfo + ", offerRouteInfo: " + this.offerRouteInfo + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.offerInfo.writeToParcel(dest, flags);
        this.priceInfo.writeToParcel(dest, flags);
        OfferRouteInfo offerRouteInfo = this.offerRouteInfo;
        if (offerRouteInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            offerRouteInfo.writeToParcel(dest, flags);
        }
        dest.writeString(this.serviceTypeName.name());
        dest.writeSerializable(this.deliveryRequest);
        AccessibilityInfo accessibilityInfo = this.accessibilityInfo;
        if (accessibilityInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            accessibilityInfo.writeToParcel(dest, flags);
        }
        dest.writeParcelable(this.additionalOfferDetails, flags);
        SchedulingMapCoverage schedulingMapCoverage = this.mapCoverage;
        if (schedulingMapCoverage == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            schedulingMapCoverage.writeToParcel(dest, flags);
        }
    }
}
