package com.amazon.rabbit.android.guidance.unabletodeliver.enrich.bric;

import com.amazon.driversafety.telematics.event.Event$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.instruction.client.kotlin.CarouselGuidance;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnrichUnableToDeliverGuidanceContract.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0016J\t\u0010\u001f\u001a\u00020\u000bHÆ\u0003JR\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001¢\u0006\u0002\u0010!J\u0014\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010%\u001a\u00020\tHÖ\u0081\u0004J\n\u0010&\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006'"}, d2 = {"Lcom/amazon/rabbit/android/guidance/unabletodeliver/enrich/bric/EnrichUnableToDeliverGuidanceContract;", "", PlaceEnrichmentDaoImpl.COL_PLACE_ADDRESS, "", "deliveryNotes", "deliveryLatitude", "", "deliveryLongitude", "deliveryOrdinal", "", "carouselGuidance", "Lcom/amazon/rabbit/instruction/client/kotlin/CarouselGuidance;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;Lcom/amazon/rabbit/instruction/client/kotlin/CarouselGuidance;)V", "getAddress", "()Ljava/lang/String;", "getDeliveryNotes", "getDeliveryLatitude", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getDeliveryLongitude", "getDeliveryOrdinal", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCarouselGuidance", "()Lcom/amazon/rabbit/instruction/client/kotlin/CarouselGuidance;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;Lcom/amazon/rabbit/instruction/client/kotlin/CarouselGuidance;)Lcom/amazon/rabbit/android/guidance/unabletodeliver/enrich/bric/EnrichUnableToDeliverGuidanceContract;", "equals", "", "other", "hashCode", "toString", "RabbitAndroidGuidance_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EnrichUnableToDeliverGuidanceContract {
    private final String address;
    private final CarouselGuidance carouselGuidance;
    private final Double deliveryLatitude;
    private final Double deliveryLongitude;
    private final String deliveryNotes;
    private final Integer deliveryOrdinal;

    public EnrichUnableToDeliverGuidanceContract(String address, String str, Double d2, Double d3, Integer num, CarouselGuidance carouselGuidance) {
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(carouselGuidance, "carouselGuidance");
        this.address = address;
        this.deliveryNotes = str;
        this.deliveryLatitude = d2;
        this.deliveryLongitude = d3;
        this.deliveryOrdinal = num;
        this.carouselGuidance = carouselGuidance;
    }

    public static /* synthetic */ EnrichUnableToDeliverGuidanceContract copy$default(EnrichUnableToDeliverGuidanceContract enrichUnableToDeliverGuidanceContract, String str, String str2, Double d2, Double d3, Integer num, CarouselGuidance carouselGuidance, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = enrichUnableToDeliverGuidanceContract.address;
        }
        if ((i2 & 2) != 0) {
            str2 = enrichUnableToDeliverGuidanceContract.deliveryNotes;
        }
        if ((i2 & 4) != 0) {
            d2 = enrichUnableToDeliverGuidanceContract.deliveryLatitude;
        }
        if ((i2 & 8) != 0) {
            d3 = enrichUnableToDeliverGuidanceContract.deliveryLongitude;
        }
        if ((i2 & 16) != 0) {
            num = enrichUnableToDeliverGuidanceContract.deliveryOrdinal;
        }
        if ((i2 & 32) != 0) {
            carouselGuidance = enrichUnableToDeliverGuidanceContract.carouselGuidance;
        }
        Integer num2 = num;
        CarouselGuidance carouselGuidance2 = carouselGuidance;
        return enrichUnableToDeliverGuidanceContract.copy(str, str2, d2, d3, num2, carouselGuidance2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeliveryNotes() {
        return this.deliveryNotes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getDeliveryLatitude() {
        return this.deliveryLatitude;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getDeliveryLongitude() {
        return this.deliveryLongitude;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getDeliveryOrdinal() {
        return this.deliveryOrdinal;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CarouselGuidance getCarouselGuidance() {
        return this.carouselGuidance;
    }

    public final EnrichUnableToDeliverGuidanceContract copy(String address, String deliveryNotes, Double deliveryLatitude, Double deliveryLongitude, Integer deliveryOrdinal, CarouselGuidance carouselGuidance) {
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(carouselGuidance, "carouselGuidance");
        return new EnrichUnableToDeliverGuidanceContract(address, deliveryNotes, deliveryLatitude, deliveryLongitude, deliveryOrdinal, carouselGuidance);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EnrichUnableToDeliverGuidanceContract)) {
            return false;
        }
        EnrichUnableToDeliverGuidanceContract enrichUnableToDeliverGuidanceContract = (EnrichUnableToDeliverGuidanceContract) other;
        return Intrinsics.areEqual(this.address, enrichUnableToDeliverGuidanceContract.address) && Intrinsics.areEqual(this.deliveryNotes, enrichUnableToDeliverGuidanceContract.deliveryNotes) && Intrinsics.areEqual((Object) this.deliveryLatitude, (Object) enrichUnableToDeliverGuidanceContract.deliveryLatitude) && Intrinsics.areEqual((Object) this.deliveryLongitude, (Object) enrichUnableToDeliverGuidanceContract.deliveryLongitude) && Intrinsics.areEqual(this.deliveryOrdinal, enrichUnableToDeliverGuidanceContract.deliveryOrdinal) && Intrinsics.areEqual(this.carouselGuidance, enrichUnableToDeliverGuidanceContract.carouselGuidance);
    }

    public final String getAddress() {
        return this.address;
    }

    public final CarouselGuidance getCarouselGuidance() {
        return this.carouselGuidance;
    }

    public final Double getDeliveryLatitude() {
        return this.deliveryLatitude;
    }

    public final Double getDeliveryLongitude() {
        return this.deliveryLongitude;
    }

    public final String getDeliveryNotes() {
        return this.deliveryNotes;
    }

    public final Integer getDeliveryOrdinal() {
        return this.deliveryOrdinal;
    }

    public int hashCode() {
        int iHashCode = this.address.hashCode() * 31;
        String str = this.deliveryNotes;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Double d2 = this.deliveryLatitude;
        int iHashCode3 = (iHashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.deliveryLongitude;
        int iHashCode4 = (iHashCode3 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Integer num = this.deliveryOrdinal;
        return this.carouselGuidance.hashCode() + ((iHashCode4 + (num != null ? num.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.address;
        String str2 = this.deliveryNotes;
        Double d2 = this.deliveryLatitude;
        Double d3 = this.deliveryLongitude;
        Integer num = this.deliveryOrdinal;
        CarouselGuidance carouselGuidance = this.carouselGuidance;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("EnrichUnableToDeliverGuidanceContract(address=", str, ", deliveryNotes=", str2, ", deliveryLatitude=");
        Event$$ExternalSyntheticOutline0.m(sbM, d2, ", deliveryLongitude=", d3, ", deliveryOrdinal=");
        sbM.append(num);
        sbM.append(", carouselGuidance=");
        sbM.append(carouselGuidance);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
