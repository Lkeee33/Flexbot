package com.amazon.rabbit.android.shared.deliveryinstructionfeedback;

import a.B$$ExternalSyntheticOutline0;
import a.D$$ExternalSyntheticOutline0;
import a.V$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.data.feedback.dao.FeedbackDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.core.Extras;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.LocalTime;

/* JADX INFO: compiled from: LoopAttributes.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003Ja\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0083\u0004J\n\u0010$\u001a\u00020%HÖ\u0081\u0004J\n\u0010&\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011¨\u0006'"}, d2 = {"Lcom/amazon/rabbit/android/shared/deliveryinstructionfeedback/LoopAttributes;", "Ljava/io/Serializable;", PlaceEnrichmentDaoImpl.COL_PLACE_ADDRESS, "", PlaceEnrichmentDaoImpl.COL_PLACE_ACCESS_CODES, "", FeedbackDaoConstants.COL_ADDRESS_TYPE, Extras.INSTANT_OFFER_START_TIME, "Lorg/joda/time/LocalTime;", "endTime", "businessHours", "deliveryNotes", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lorg/joda/time/LocalTime;Lorg/joda/time/LocalTime;Ljava/lang/String;Ljava/util/List;)V", "getAddress", "()Ljava/lang/String;", "getAccessCodes", "()Ljava/util/List;", "getAddressType", "getStartTime", "()Lorg/joda/time/LocalTime;", "getEndTime", "getBusinessHours", "getDeliveryNotes", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LoopAttributes implements Serializable {
    public static final int $stable = 8;
    private final List<String> accessCodes;
    private final String address;
    private final String addressType;
    private final String businessHours;
    private final List<String> deliveryNotes;
    private final LocalTime endTime;
    private final LocalTime startTime;

    public LoopAttributes(String address, List<String> accessCodes, String addressType, LocalTime localTime, LocalTime localTime2, String str, List<String> deliveryNotes) {
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(accessCodes, "accessCodes");
        Intrinsics.checkNotNullParameter(addressType, "addressType");
        Intrinsics.checkNotNullParameter(deliveryNotes, "deliveryNotes");
        this.address = address;
        this.accessCodes = accessCodes;
        this.addressType = addressType;
        this.startTime = localTime;
        this.endTime = localTime2;
        this.businessHours = str;
        this.deliveryNotes = deliveryNotes;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LoopAttributes copy$default(LoopAttributes loopAttributes, String str, List list, String str2, LocalTime localTime, LocalTime localTime2, String str3, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = loopAttributes.address;
        }
        if ((i2 & 2) != 0) {
            list = loopAttributes.accessCodes;
        }
        if ((i2 & 4) != 0) {
            str2 = loopAttributes.addressType;
        }
        if ((i2 & 8) != 0) {
            localTime = loopAttributes.startTime;
        }
        if ((i2 & 16) != 0) {
            localTime2 = loopAttributes.endTime;
        }
        if ((i2 & 32) != 0) {
            str3 = loopAttributes.businessHours;
        }
        if ((i2 & 64) != 0) {
            list2 = loopAttributes.deliveryNotes;
        }
        String str4 = str3;
        List list3 = list2;
        LocalTime localTime3 = localTime2;
        String str5 = str2;
        return loopAttributes.copy(str, list, str5, localTime, localTime3, str4, list3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    public final List<String> component2() {
        return this.accessCodes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAddressType() {
        return this.addressType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LocalTime getStartTime() {
        return this.startTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LocalTime getEndTime() {
        return this.endTime;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBusinessHours() {
        return this.businessHours;
    }

    public final List<String> component7() {
        return this.deliveryNotes;
    }

    public final LoopAttributes copy(String address, List<String> accessCodes, String addressType, LocalTime startTime, LocalTime endTime, String businessHours, List<String> deliveryNotes) {
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(accessCodes, "accessCodes");
        Intrinsics.checkNotNullParameter(addressType, "addressType");
        Intrinsics.checkNotNullParameter(deliveryNotes, "deliveryNotes");
        return new LoopAttributes(address, accessCodes, addressType, startTime, endTime, businessHours, deliveryNotes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoopAttributes)) {
            return false;
        }
        LoopAttributes loopAttributes = (LoopAttributes) other;
        return Intrinsics.areEqual(this.address, loopAttributes.address) && Intrinsics.areEqual(this.accessCodes, loopAttributes.accessCodes) && Intrinsics.areEqual(this.addressType, loopAttributes.addressType) && Intrinsics.areEqual(this.startTime, loopAttributes.startTime) && Intrinsics.areEqual(this.endTime, loopAttributes.endTime) && Intrinsics.areEqual(this.businessHours, loopAttributes.businessHours) && Intrinsics.areEqual(this.deliveryNotes, loopAttributes.deliveryNotes);
    }

    public final List<String> getAccessCodes() {
        return this.accessCodes;
    }

    public final String getAddress() {
        return this.address;
    }

    public final String getAddressType() {
        return this.addressType;
    }

    public final String getBusinessHours() {
        return this.businessHours;
    }

    public final List<String> getDeliveryNotes() {
        return this.deliveryNotes;
    }

    public final LocalTime getEndTime() {
        return this.endTime;
    }

    public final LocalTime getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m(this.address.hashCode() * 31, 31, this.accessCodes), 31, this.addressType);
        LocalTime localTime = this.startTime;
        int iHashCode = (iM + (localTime == null ? 0 : localTime.hashCode())) * 31;
        LocalTime localTime2 = this.endTime;
        int iHashCode2 = (iHashCode + (localTime2 == null ? 0 : localTime2.hashCode())) * 31;
        String str = this.businessHours;
        return this.deliveryNotes.hashCode() + ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.address;
        List<String> list = this.accessCodes;
        String str2 = this.addressType;
        LocalTime localTime = this.startTime;
        LocalTime localTime2 = this.endTime;
        String str3 = this.businessHours;
        List<String> list2 = this.deliveryNotes;
        StringBuilder sbM = V$$ExternalSyntheticOutline0.m("LoopAttributes(address=", str, ", accessCodes=", ", addressType=", list);
        sbM.append(str2);
        sbM.append(", startTime=");
        sbM.append(localTime);
        sbM.append(", endTime=");
        sbM.append(localTime2);
        sbM.append(", businessHours=");
        sbM.append(str3);
        sbM.append(", deliveryNotes=");
        return D$$ExternalSyntheticOutline0.m(sbM, list2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
