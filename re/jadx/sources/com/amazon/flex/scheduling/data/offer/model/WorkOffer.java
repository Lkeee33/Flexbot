package com.amazon.flex.scheduling.data.offer.model;

import a.F$$ExternalSyntheticOutline1;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.internal.StabilityInferred;
import aws.sdk.kotlin.services.comprehend.serde.DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.core.Extras;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Offer.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0014\u0015B-\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013\u0082\u0001\u0002\u0016\u0017¨\u0006\u0018"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/WorkOffer;", "Landroid/os/Parcelable;", Extras.INSTANT_OFFER_ID, "", "expirationTimeInSeconds", "", "weightInfo", "Lcom/amazon/flex/scheduling/data/offer/model/WeightInfo;", "distanceInfo", "Lcom/amazon/flex/scheduling/data/offer/model/DistanceInfo;", "<init>", "(Ljava/lang/String;JLcom/amazon/flex/scheduling/data/offer/model/WeightInfo;Lcom/amazon/flex/scheduling/data/offer/model/DistanceInfo;)V", "getOfferId", "()Ljava/lang/String;", "getExpirationTimeInSeconds", "()J", "getWeightInfo", "()Lcom/amazon/flex/scheduling/data/offer/model/WeightInfo;", "getDistanceInfo", "()Lcom/amazon/flex/scheduling/data/offer/model/DistanceInfo;", "RouteOffer", "RouteAcknowledgement", "Lcom/amazon/flex/scheduling/data/offer/model/WorkOffer$RouteAcknowledgement;", "Lcom/amazon/flex/scheduling/data/offer/model/WorkOffer$RouteOffer;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class WorkOffer implements Parcelable {
    public static final int $stable = 0;
    private final DistanceInfo distanceInfo;
    private final long expirationTimeInSeconds;
    private final String offerId;
    private final WeightInfo weightInfo;

    /* JADX INFO: compiled from: Offer.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J5\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0006\u0010\u0019\u001a\u00020\u001aJ\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001aR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006&"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/WorkOffer$RouteAcknowledgement;", "Lcom/amazon/flex/scheduling/data/offer/model/WorkOffer;", Extras.INSTANT_OFFER_ID, "", "expirationTimeInSeconds", "", "weightInfo", "Lcom/amazon/flex/scheduling/data/offer/model/WeightInfo;", "distanceInfo", "Lcom/amazon/flex/scheduling/data/offer/model/DistanceInfo;", "<init>", "(Ljava/lang/String;JLcom/amazon/flex/scheduling/data/offer/model/WeightInfo;Lcom/amazon/flex/scheduling/data/offer/model/DistanceInfo;)V", "getOfferId", "()Ljava/lang/String;", "getExpirationTimeInSeconds", "()J", "getWeightInfo", "()Lcom/amazon/flex/scheduling/data/offer/model/WeightInfo;", "getDistanceInfo", "()Lcom/amazon/flex/scheduling/data/offer/model/DistanceInfo;", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RouteAcknowledgement extends WorkOffer {
        public static final int $stable = 0;
        public static final Parcelable.Creator<RouteAcknowledgement> CREATOR = new Creator();
        private final DistanceInfo distanceInfo;
        private final long expirationTimeInSeconds;
        private final String offerId;
        private final WeightInfo weightInfo;

        /* JADX INFO: compiled from: Offer.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<RouteAcknowledgement> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteAcknowledgement createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new RouteAcknowledgement(parcel.readString(), parcel.readLong(), parcel.readInt() == 0 ? null : WeightInfo.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? DistanceInfo.CREATOR.createFromParcel(parcel) : null);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteAcknowledgement[] newArray(int i2) {
                return new RouteAcknowledgement[i2];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RouteAcknowledgement(String offerId, long j2, WeightInfo weightInfo, DistanceInfo distanceInfo) {
            super(offerId, j2, weightInfo, distanceInfo, null);
            Intrinsics.checkNotNullParameter(offerId, "offerId");
            this.offerId = offerId;
            this.expirationTimeInSeconds = j2;
            this.weightInfo = weightInfo;
            this.distanceInfo = distanceInfo;
        }

        public static /* synthetic */ RouteAcknowledgement copy$default(RouteAcknowledgement routeAcknowledgement, String str, long j2, WeightInfo weightInfo, DistanceInfo distanceInfo, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = routeAcknowledgement.offerId;
            }
            if ((i2 & 2) != 0) {
                j2 = routeAcknowledgement.expirationTimeInSeconds;
            }
            if ((i2 & 4) != 0) {
                weightInfo = routeAcknowledgement.weightInfo;
            }
            if ((i2 & 8) != 0) {
                distanceInfo = routeAcknowledgement.distanceInfo;
            }
            return routeAcknowledgement.copy(str, j2, weightInfo, distanceInfo);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getOfferId() {
            return this.offerId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getExpirationTimeInSeconds() {
            return this.expirationTimeInSeconds;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final WeightInfo getWeightInfo() {
            return this.weightInfo;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final DistanceInfo getDistanceInfo() {
            return this.distanceInfo;
        }

        public final RouteAcknowledgement copy(String offerId, long expirationTimeInSeconds, WeightInfo weightInfo, DistanceInfo distanceInfo) {
            Intrinsics.checkNotNullParameter(offerId, "offerId");
            return new RouteAcknowledgement(offerId, expirationTimeInSeconds, weightInfo, distanceInfo);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RouteAcknowledgement)) {
                return false;
            }
            RouteAcknowledgement routeAcknowledgement = (RouteAcknowledgement) other;
            return Intrinsics.areEqual(this.offerId, routeAcknowledgement.offerId) && this.expirationTimeInSeconds == routeAcknowledgement.expirationTimeInSeconds && Intrinsics.areEqual(this.weightInfo, routeAcknowledgement.weightInfo) && Intrinsics.areEqual(this.distanceInfo, routeAcknowledgement.distanceInfo);
        }

        @Override // com.amazon.flex.scheduling.data.offer.model.WorkOffer
        public DistanceInfo getDistanceInfo() {
            return this.distanceInfo;
        }

        @Override // com.amazon.flex.scheduling.data.offer.model.WorkOffer
        public long getExpirationTimeInSeconds() {
            return this.expirationTimeInSeconds;
        }

        @Override // com.amazon.flex.scheduling.data.offer.model.WorkOffer
        public String getOfferId() {
            return this.offerId;
        }

        @Override // com.amazon.flex.scheduling.data.offer.model.WorkOffer
        public WeightInfo getWeightInfo() {
            return this.weightInfo;
        }

        public int hashCode() {
            int iM = F$$ExternalSyntheticOutline1.m(this.offerId.hashCode() * 31, 31, this.expirationTimeInSeconds);
            WeightInfo weightInfo = this.weightInfo;
            int iHashCode = (iM + (weightInfo == null ? 0 : weightInfo.hashCode())) * 31;
            DistanceInfo distanceInfo = this.distanceInfo;
            return iHashCode + (distanceInfo != null ? distanceInfo.hashCode() : 0);
        }

        public String toString() {
            String str = this.offerId;
            long j2 = this.expirationTimeInSeconds;
            WeightInfo weightInfo = this.weightInfo;
            DistanceInfo distanceInfo = this.distanceInfo;
            StringBuilder sbM = DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0.m(j2, "RouteAcknowledgement(offerId=", str, ", expirationTimeInSeconds=");
            sbM.append(", weightInfo=");
            sbM.append(weightInfo);
            sbM.append(", distanceInfo=");
            sbM.append(distanceInfo);
            sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sbM.toString();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.offerId);
            dest.writeLong(this.expirationTimeInSeconds);
            WeightInfo weightInfo = this.weightInfo;
            if (weightInfo == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                weightInfo.writeToParcel(dest, flags);
            }
            DistanceInfo distanceInfo = this.distanceInfo;
            if (distanceInfo == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                distanceInfo.writeToParcel(dest, flags);
            }
        }
    }

    /* JADX INFO: compiled from: Offer.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010!\u001a\u00020\rHÆ\u0003JK\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0006\u0010#\u001a\u00020$J\u0014\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0083\u0004J\n\u0010)\u001a\u00020$HÖ\u0081\u0004J\n\u0010*\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020$R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u00060"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/WorkOffer$RouteOffer;", "Lcom/amazon/flex/scheduling/data/offer/model/WorkOffer;", Extras.INSTANT_OFFER_ID, "", "expirationTimeInSeconds", "", "weightInfo", "Lcom/amazon/flex/scheduling/data/offer/model/WeightInfo;", "distanceInfo", "Lcom/amazon/flex/scheduling/data/offer/model/DistanceInfo;", "pricingIncentiveInfo", "Lcom/amazon/flex/scheduling/data/offer/model/PricingIncentiveInfo;", "totalPrice", "Lcom/amazon/flex/scheduling/data/offer/model/Price;", "<init>", "(Ljava/lang/String;JLcom/amazon/flex/scheduling/data/offer/model/WeightInfo;Lcom/amazon/flex/scheduling/data/offer/model/DistanceInfo;Lcom/amazon/flex/scheduling/data/offer/model/PricingIncentiveInfo;Lcom/amazon/flex/scheduling/data/offer/model/Price;)V", "getOfferId", "()Ljava/lang/String;", "getExpirationTimeInSeconds", "()J", "getWeightInfo", "()Lcom/amazon/flex/scheduling/data/offer/model/WeightInfo;", "getDistanceInfo", "()Lcom/amazon/flex/scheduling/data/offer/model/DistanceInfo;", "getPricingIncentiveInfo", "()Lcom/amazon/flex/scheduling/data/offer/model/PricingIncentiveInfo;", "getTotalPrice", "()Lcom/amazon/flex/scheduling/data/offer/model/Price;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RouteOffer extends WorkOffer {
        private final DistanceInfo distanceInfo;
        private final long expirationTimeInSeconds;
        private final String offerId;
        private final PricingIncentiveInfo pricingIncentiveInfo;
        private final Price totalPrice;
        private final WeightInfo weightInfo;
        public static final Parcelable.Creator<RouteOffer> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: Offer.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<RouteOffer> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteOffer createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new RouteOffer(parcel.readString(), parcel.readLong(), parcel.readInt() == 0 ? null : WeightInfo.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : DistanceInfo.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? PricingIncentiveInfo.CREATOR.createFromParcel(parcel) : null, Price.CREATOR.createFromParcel(parcel));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteOffer[] newArray(int i2) {
                return new RouteOffer[i2];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RouteOffer(String offerId, long j2, WeightInfo weightInfo, DistanceInfo distanceInfo, PricingIncentiveInfo pricingIncentiveInfo, Price totalPrice) {
            super(offerId, j2, weightInfo, distanceInfo, null);
            Intrinsics.checkNotNullParameter(offerId, "offerId");
            Intrinsics.checkNotNullParameter(totalPrice, "totalPrice");
            this.offerId = offerId;
            this.expirationTimeInSeconds = j2;
            this.weightInfo = weightInfo;
            this.distanceInfo = distanceInfo;
            this.pricingIncentiveInfo = pricingIncentiveInfo;
            this.totalPrice = totalPrice;
        }

        public static /* synthetic */ RouteOffer copy$default(RouteOffer routeOffer, String str, long j2, WeightInfo weightInfo, DistanceInfo distanceInfo, PricingIncentiveInfo pricingIncentiveInfo, Price price, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = routeOffer.offerId;
            }
            if ((i2 & 2) != 0) {
                j2 = routeOffer.expirationTimeInSeconds;
            }
            if ((i2 & 4) != 0) {
                weightInfo = routeOffer.weightInfo;
            }
            if ((i2 & 8) != 0) {
                distanceInfo = routeOffer.distanceInfo;
            }
            if ((i2 & 16) != 0) {
                pricingIncentiveInfo = routeOffer.pricingIncentiveInfo;
            }
            if ((i2 & 32) != 0) {
                price = routeOffer.totalPrice;
            }
            return routeOffer.copy(str, j2, weightInfo, distanceInfo, pricingIncentiveInfo, price);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getOfferId() {
            return this.offerId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getExpirationTimeInSeconds() {
            return this.expirationTimeInSeconds;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final WeightInfo getWeightInfo() {
            return this.weightInfo;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final DistanceInfo getDistanceInfo() {
            return this.distanceInfo;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final PricingIncentiveInfo getPricingIncentiveInfo() {
            return this.pricingIncentiveInfo;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Price getTotalPrice() {
            return this.totalPrice;
        }

        public final RouteOffer copy(String offerId, long expirationTimeInSeconds, WeightInfo weightInfo, DistanceInfo distanceInfo, PricingIncentiveInfo pricingIncentiveInfo, Price totalPrice) {
            Intrinsics.checkNotNullParameter(offerId, "offerId");
            Intrinsics.checkNotNullParameter(totalPrice, "totalPrice");
            return new RouteOffer(offerId, expirationTimeInSeconds, weightInfo, distanceInfo, pricingIncentiveInfo, totalPrice);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RouteOffer)) {
                return false;
            }
            RouteOffer routeOffer = (RouteOffer) other;
            return Intrinsics.areEqual(this.offerId, routeOffer.offerId) && this.expirationTimeInSeconds == routeOffer.expirationTimeInSeconds && Intrinsics.areEqual(this.weightInfo, routeOffer.weightInfo) && Intrinsics.areEqual(this.distanceInfo, routeOffer.distanceInfo) && Intrinsics.areEqual(this.pricingIncentiveInfo, routeOffer.pricingIncentiveInfo) && Intrinsics.areEqual(this.totalPrice, routeOffer.totalPrice);
        }

        @Override // com.amazon.flex.scheduling.data.offer.model.WorkOffer
        public DistanceInfo getDistanceInfo() {
            return this.distanceInfo;
        }

        @Override // com.amazon.flex.scheduling.data.offer.model.WorkOffer
        public long getExpirationTimeInSeconds() {
            return this.expirationTimeInSeconds;
        }

        @Override // com.amazon.flex.scheduling.data.offer.model.WorkOffer
        public String getOfferId() {
            return this.offerId;
        }

        public final PricingIncentiveInfo getPricingIncentiveInfo() {
            return this.pricingIncentiveInfo;
        }

        public final Price getTotalPrice() {
            return this.totalPrice;
        }

        @Override // com.amazon.flex.scheduling.data.offer.model.WorkOffer
        public WeightInfo getWeightInfo() {
            return this.weightInfo;
        }

        public int hashCode() {
            int iM = F$$ExternalSyntheticOutline1.m(this.offerId.hashCode() * 31, 31, this.expirationTimeInSeconds);
            WeightInfo weightInfo = this.weightInfo;
            int iHashCode = (iM + (weightInfo == null ? 0 : weightInfo.hashCode())) * 31;
            DistanceInfo distanceInfo = this.distanceInfo;
            int iHashCode2 = (iHashCode + (distanceInfo == null ? 0 : distanceInfo.hashCode())) * 31;
            PricingIncentiveInfo pricingIncentiveInfo = this.pricingIncentiveInfo;
            return this.totalPrice.hashCode() + ((iHashCode2 + (pricingIncentiveInfo != null ? pricingIncentiveInfo.hashCode() : 0)) * 31);
        }

        public String toString() {
            String str = this.offerId;
            long j2 = this.expirationTimeInSeconds;
            WeightInfo weightInfo = this.weightInfo;
            DistanceInfo distanceInfo = this.distanceInfo;
            PricingIncentiveInfo pricingIncentiveInfo = this.pricingIncentiveInfo;
            Price price = this.totalPrice;
            StringBuilder sbM = DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0.m(j2, "RouteOffer(offerId=", str, ", expirationTimeInSeconds=");
            sbM.append(", weightInfo=");
            sbM.append(weightInfo);
            sbM.append(", distanceInfo=");
            sbM.append(distanceInfo);
            sbM.append(", pricingIncentiveInfo=");
            sbM.append(pricingIncentiveInfo);
            sbM.append(", totalPrice=");
            sbM.append(price);
            sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sbM.toString();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.offerId);
            dest.writeLong(this.expirationTimeInSeconds);
            WeightInfo weightInfo = this.weightInfo;
            if (weightInfo == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                weightInfo.writeToParcel(dest, flags);
            }
            DistanceInfo distanceInfo = this.distanceInfo;
            if (distanceInfo == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                distanceInfo.writeToParcel(dest, flags);
            }
            PricingIncentiveInfo pricingIncentiveInfo = this.pricingIncentiveInfo;
            if (pricingIncentiveInfo == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                pricingIncentiveInfo.writeToParcel(dest, flags);
            }
            this.totalPrice.writeToParcel(dest, flags);
        }
    }

    private WorkOffer(String str, long j2, WeightInfo weightInfo, DistanceInfo distanceInfo) {
        this.offerId = str;
        this.expirationTimeInSeconds = j2;
        this.weightInfo = weightInfo;
        this.distanceInfo = distanceInfo;
    }

    public /* synthetic */ WorkOffer(String str, long j2, WeightInfo weightInfo, DistanceInfo distanceInfo, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j2, weightInfo, distanceInfo);
    }

    public DistanceInfo getDistanceInfo() {
        return this.distanceInfo;
    }

    public long getExpirationTimeInSeconds() {
        return this.expirationTimeInSeconds;
    }

    public String getOfferId() {
        return this.offerId;
    }

    public WeightInfo getWeightInfo() {
        return this.weightInfo;
    }
}
