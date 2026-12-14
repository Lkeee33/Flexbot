package com.amazon.rabbit.android.data.feedback.model;

import a.Q$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.feedback.dao.FeedbackDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AddressIdentifier.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/data/feedback/model/AddressIdentifier;", "", "addressId", "", FeedbackDaoConstants.COL_ADDRESS_ID_TYPE, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAddressId", "()Ljava/lang/String;", "getAddressIdType", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AddressIdentifier {
    public static final int $stable = 0;
    private final String addressId;
    private final String addressIdType;

    public AddressIdentifier(String str, String str2) {
        this.addressId = str;
        this.addressIdType = str2;
    }

    public static /* synthetic */ AddressIdentifier copy$default(AddressIdentifier addressIdentifier, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = addressIdentifier.addressId;
        }
        if ((i2 & 2) != 0) {
            str2 = addressIdentifier.addressIdType;
        }
        return addressIdentifier.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAddressIdType() {
        return this.addressIdType;
    }

    public final AddressIdentifier copy(String addressId, String addressIdType) {
        return new AddressIdentifier(addressId, addressIdType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddressIdentifier)) {
            return false;
        }
        AddressIdentifier addressIdentifier = (AddressIdentifier) other;
        return Intrinsics.areEqual(this.addressId, addressIdentifier.addressId) && Intrinsics.areEqual(this.addressIdType, addressIdentifier.addressIdType);
    }

    public final String getAddressId() {
        return this.addressId;
    }

    public final String getAddressIdType() {
        return this.addressIdType;
    }

    public int hashCode() {
        String str = this.addressId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.addressIdType;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("AddressIdentifier(addressId=", this.addressId, ", addressIdType=", this.addressIdType, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
