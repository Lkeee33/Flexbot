package com.amazon.rabbit.android.guidance;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.driversafety.telematics.event.Event$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.wayfinding.overview.WayfindingOverviewFirstTimeHelper;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UnableToDeliverGuidanceHelper.kt */
/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0016J\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003JR\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001¢\u0006\u0002\u0010 J\u0014\u0010!\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020\tHÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0018¨\u0006%"}, d2 = {"Lcom/amazon/rabbit/android/guidance/UnableToDeliverGuidanceInput;", "", PlaceEnrichmentDaoImpl.COL_PLACE_ADDRESS, "", "deliveryNotes", "deliveryLatitude", "", "deliveryLongitude", "deliveryOrdinal", "", WayfindingOverviewFirstTimeHelper.STOP_ARRIVAL_GUIDANCE_KEY_IS_TRAINING_ENABLED, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;Z)V", "getAddress", "()Ljava/lang/String;", "getDeliveryNotes", "getDeliveryLatitude", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getDeliveryLongitude", "getDeliveryOrdinal", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;Z)Lcom/amazon/rabbit/android/guidance/UnableToDeliverGuidanceInput;", "equals", "other", "hashCode", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UnableToDeliverGuidanceInput {
    public static final int $stable = 0;
    private final String address;
    private final Double deliveryLatitude;
    private final Double deliveryLongitude;
    private final String deliveryNotes;
    private final Integer deliveryOrdinal;
    private final boolean isTrainingEnabled;

    public UnableToDeliverGuidanceInput(String address, String str, Double d2, Double d3, Integer num, boolean z2) {
        Intrinsics.checkNotNullParameter(address, "address");
        this.address = address;
        this.deliveryNotes = str;
        this.deliveryLatitude = d2;
        this.deliveryLongitude = d3;
        this.deliveryOrdinal = num;
        this.isTrainingEnabled = z2;
    }

    public /* synthetic */ UnableToDeliverGuidanceInput(String str, String str2, Double d2, Double d3, Integer num, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, d2, d3, num, (i2 & 32) != 0 ? false : z2);
    }

    public static /* synthetic */ UnableToDeliverGuidanceInput copy$default(UnableToDeliverGuidanceInput unableToDeliverGuidanceInput, String str, String str2, Double d2, Double d3, Integer num, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = unableToDeliverGuidanceInput.address;
        }
        if ((i2 & 2) != 0) {
            str2 = unableToDeliverGuidanceInput.deliveryNotes;
        }
        if ((i2 & 4) != 0) {
            d2 = unableToDeliverGuidanceInput.deliveryLatitude;
        }
        if ((i2 & 8) != 0) {
            d3 = unableToDeliverGuidanceInput.deliveryLongitude;
        }
        if ((i2 & 16) != 0) {
            num = unableToDeliverGuidanceInput.deliveryOrdinal;
        }
        if ((i2 & 32) != 0) {
            z2 = unableToDeliverGuidanceInput.isTrainingEnabled;
        }
        Integer num2 = num;
        boolean z3 = z2;
        return unableToDeliverGuidanceInput.copy(str, str2, d2, d3, num2, z3);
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
    public final boolean getIsTrainingEnabled() {
        return this.isTrainingEnabled;
    }

    public final UnableToDeliverGuidanceInput copy(String address, String deliveryNotes, Double deliveryLatitude, Double deliveryLongitude, Integer deliveryOrdinal, boolean isTrainingEnabled) {
        Intrinsics.checkNotNullParameter(address, "address");
        return new UnableToDeliverGuidanceInput(address, deliveryNotes, deliveryLatitude, deliveryLongitude, deliveryOrdinal, isTrainingEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UnableToDeliverGuidanceInput)) {
            return false;
        }
        UnableToDeliverGuidanceInput unableToDeliverGuidanceInput = (UnableToDeliverGuidanceInput) other;
        return Intrinsics.areEqual(this.address, unableToDeliverGuidanceInput.address) && Intrinsics.areEqual(this.deliveryNotes, unableToDeliverGuidanceInput.deliveryNotes) && Intrinsics.areEqual((Object) this.deliveryLatitude, (Object) unableToDeliverGuidanceInput.deliveryLatitude) && Intrinsics.areEqual((Object) this.deliveryLongitude, (Object) unableToDeliverGuidanceInput.deliveryLongitude) && Intrinsics.areEqual(this.deliveryOrdinal, unableToDeliverGuidanceInput.deliveryOrdinal) && this.isTrainingEnabled == unableToDeliverGuidanceInput.isTrainingEnabled;
    }

    public final String getAddress() {
        return this.address;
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
        return Boolean.hashCode(this.isTrainingEnabled) + ((iHashCode4 + (num != null ? num.hashCode() : 0)) * 31);
    }

    public final boolean isTrainingEnabled() {
        return this.isTrainingEnabled;
    }

    public String toString() {
        String str = this.address;
        String str2 = this.deliveryNotes;
        Double d2 = this.deliveryLatitude;
        Double d3 = this.deliveryLongitude;
        Integer num = this.deliveryOrdinal;
        boolean z2 = this.isTrainingEnabled;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("UnableToDeliverGuidanceInput(address=", str, ", deliveryNotes=", str2, ", deliveryLatitude=");
        Event$$ExternalSyntheticOutline0.m(sbM, d2, ", deliveryLongitude=", d3, ", deliveryOrdinal=");
        sbM.append(num);
        sbM.append(", isTrainingEnabled=");
        sbM.append(z2);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
