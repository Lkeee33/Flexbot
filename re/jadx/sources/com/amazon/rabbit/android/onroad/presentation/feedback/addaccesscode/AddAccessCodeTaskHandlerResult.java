package com.amazon.rabbit.android.onroad.presentation.feedback.addaccesscode;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.lastmile.itinerary.models.AddressIdType;
import com.amazon.rabbit.android.data.feedback.dao.FeedbackDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AddAccessCodeTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\r\u0010\u0010\u001a\u00060\u0005j\u0002`\u0006HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J+\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\b\u0002\u0010\u0004\u001a\u00060\u0005j\u0002`\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/feedback/addaccesscode/AddAccessCodeTaskHandlerResult;", "", "addressId", "", FeedbackDaoConstants.COL_ADDRESS_ID_TYPE, "Lcom/amazon/lastmile/itinerary/models/AddressIdType;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/AddressIdType;", FeedbackDaoConstants.COL_ACCESS_CODE, "<init>", "(Ljava/lang/String;Lcom/amazon/lastmile/itinerary/models/AddressIdType;Ljava/lang/String;)V", "getAddressId", "()Ljava/lang/String;", "getAddressIdType", "()Lcom/amazon/lastmile/itinerary/models/AddressIdType;", "getAccessCode", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AddAccessCodeTaskHandlerResult {
    private final String accessCode;
    private final String addressId;
    private final AddressIdType addressIdType;

    public AddAccessCodeTaskHandlerResult(String addressId, AddressIdType addressIdType, String accessCode) {
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(addressIdType, "addressIdType");
        Intrinsics.checkNotNullParameter(accessCode, "accessCode");
        this.addressId = addressId;
        this.addressIdType = addressIdType;
        this.accessCode = accessCode;
    }

    public static /* synthetic */ AddAccessCodeTaskHandlerResult copy$default(AddAccessCodeTaskHandlerResult addAccessCodeTaskHandlerResult, String str, AddressIdType addressIdType, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = addAccessCodeTaskHandlerResult.addressId;
        }
        if ((i2 & 2) != 0) {
            addressIdType = addAccessCodeTaskHandlerResult.addressIdType;
        }
        if ((i2 & 4) != 0) {
            str2 = addAccessCodeTaskHandlerResult.accessCode;
        }
        return addAccessCodeTaskHandlerResult.copy(str, addressIdType, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AddressIdType getAddressIdType() {
        return this.addressIdType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAccessCode() {
        return this.accessCode;
    }

    public final AddAccessCodeTaskHandlerResult copy(String addressId, AddressIdType addressIdType, String accessCode) {
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(addressIdType, "addressIdType");
        Intrinsics.checkNotNullParameter(accessCode, "accessCode");
        return new AddAccessCodeTaskHandlerResult(addressId, addressIdType, accessCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddAccessCodeTaskHandlerResult)) {
            return false;
        }
        AddAccessCodeTaskHandlerResult addAccessCodeTaskHandlerResult = (AddAccessCodeTaskHandlerResult) other;
        return Intrinsics.areEqual(this.addressId, addAccessCodeTaskHandlerResult.addressId) && this.addressIdType == addAccessCodeTaskHandlerResult.addressIdType && Intrinsics.areEqual(this.accessCode, addAccessCodeTaskHandlerResult.accessCode);
    }

    public final String getAccessCode() {
        return this.accessCode;
    }

    public final String getAddressId() {
        return this.addressId;
    }

    public final AddressIdType getAddressIdType() {
        return this.addressIdType;
    }

    public int hashCode() {
        return this.accessCode.hashCode() + ((this.addressIdType.hashCode() + (this.addressId.hashCode() * 31)) * 31);
    }

    public String toString() {
        String str = this.addressId;
        AddressIdType addressIdType = this.addressIdType;
        String str2 = this.accessCode;
        StringBuilder sb = new StringBuilder("AddAccessCodeTaskHandlerResult(addressId=");
        sb.append(str);
        sb.append(", addressIdType=");
        sb.append(addressIdType);
        sb.append(", accessCode=");
        return G$$ExternalSyntheticOutline0.m(sb, str2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
