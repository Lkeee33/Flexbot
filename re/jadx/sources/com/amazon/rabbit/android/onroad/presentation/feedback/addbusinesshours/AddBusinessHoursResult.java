package com.amazon.rabbit.android.onroad.presentation.feedback.addbusinesshours;

import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import com.amazon.lastmile.itinerary.models.AddressIdType;
import com.amazon.lastmile.itinerary.models.BusinessHours;
import com.amazon.lastmile.itinerary.models.Day;
import com.amazon.rabbit.android.data.feedback.dao.FeedbackDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AddBusinessHoursContract.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006\u0012\u001a\u0010\u0007\u001a\u0016\u0012\b\u0012\u00060\tj\u0002`\n\u0012\b\u0012\u00060\u000bj\u0002`\f0\b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\r\u0010\u0016\u001a\u00060\u0005j\u0002`\u0006HÆ\u0003J\u001d\u0010\u0017\u001a\u0016\u0012\b\u0012\u00060\tj\u0002`\n\u0012\b\u0012\u00060\u000bj\u0002`\f0\bHÆ\u0003J?\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\b\u0002\u0010\u0004\u001a\u00060\u0005j\u0002`\u00062\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\b\u0012\u00060\tj\u0002`\n\u0012\b\u0012\u00060\u000bj\u0002`\f0\bHÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R%\u0010\u0007\u001a\u0016\u0012\b\u0012\u00060\tj\u0002`\n\u0012\b\u0012\u00060\u000bj\u0002`\f0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/feedback/addbusinesshours/AddBusinessHoursResult;", "", "addressId", "", FeedbackDaoConstants.COL_ADDRESS_ID_TYPE, "Lcom/amazon/lastmile/itinerary/models/AddressIdType;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/AddressIdType;", "businessHours", "", "Lcom/amazon/lastmile/itinerary/models/Day;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/Day;", "Lcom/amazon/lastmile/itinerary/models/BusinessHours;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/BusinessHours;", "<init>", "(Ljava/lang/String;Lcom/amazon/lastmile/itinerary/models/AddressIdType;Ljava/util/Map;)V", "getAddressId", "()Ljava/lang/String;", "getAddressIdType", "()Lcom/amazon/lastmile/itinerary/models/AddressIdType;", "getBusinessHours", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AddBusinessHoursResult {
    private final String addressId;
    private final AddressIdType addressIdType;
    private final Map<Day, BusinessHours> businessHours;

    public AddBusinessHoursResult(String addressId, AddressIdType addressIdType, Map<Day, BusinessHours> businessHours) {
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(addressIdType, "addressIdType");
        Intrinsics.checkNotNullParameter(businessHours, "businessHours");
        this.addressId = addressId;
        this.addressIdType = addressIdType;
        this.businessHours = businessHours;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AddBusinessHoursResult copy$default(AddBusinessHoursResult addBusinessHoursResult, String str, AddressIdType addressIdType, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = addBusinessHoursResult.addressId;
        }
        if ((i2 & 2) != 0) {
            addressIdType = addBusinessHoursResult.addressIdType;
        }
        if ((i2 & 4) != 0) {
            map = addBusinessHoursResult.businessHours;
        }
        return addBusinessHoursResult.copy(str, addressIdType, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AddressIdType getAddressIdType() {
        return this.addressIdType;
    }

    public final Map<Day, BusinessHours> component3() {
        return this.businessHours;
    }

    public final AddBusinessHoursResult copy(String addressId, AddressIdType addressIdType, Map<Day, BusinessHours> businessHours) {
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(addressIdType, "addressIdType");
        Intrinsics.checkNotNullParameter(businessHours, "businessHours");
        return new AddBusinessHoursResult(addressId, addressIdType, businessHours);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddBusinessHoursResult)) {
            return false;
        }
        AddBusinessHoursResult addBusinessHoursResult = (AddBusinessHoursResult) other;
        return Intrinsics.areEqual(this.addressId, addBusinessHoursResult.addressId) && this.addressIdType == addBusinessHoursResult.addressIdType && Intrinsics.areEqual(this.businessHours, addBusinessHoursResult.businessHours);
    }

    public final String getAddressId() {
        return this.addressId;
    }

    public final AddressIdType getAddressIdType() {
        return this.addressIdType;
    }

    public final Map<Day, BusinessHours> getBusinessHours() {
        return this.businessHours;
    }

    public int hashCode() {
        return this.businessHours.hashCode() + ((this.addressIdType.hashCode() + (this.addressId.hashCode() * 31)) * 31);
    }

    public String toString() {
        String str = this.addressId;
        AddressIdType addressIdType = this.addressIdType;
        Map<Day, BusinessHours> map = this.businessHours;
        StringBuilder sb = new StringBuilder("AddBusinessHoursResult(addressId=");
        sb.append(str);
        sb.append(", addressIdType=");
        sb.append(addressIdType);
        sb.append(", businessHours=");
        return AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, map, sb);
    }
}
