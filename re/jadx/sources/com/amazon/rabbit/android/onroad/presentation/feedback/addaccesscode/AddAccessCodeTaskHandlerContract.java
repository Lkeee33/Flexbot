package com.amazon.rabbit.android.onroad.presentation.feedback.addaccesscode;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.lastmile.itinerary.models.AddressIdType;
import com.amazon.rabbit.android.data.feedback.dao.FeedbackDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.collectsingletextentry.CollectSingleTextEntryContract;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AddAccessCodeTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\u0010\u0006\u001a\u00060\u0007j\u0002`\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\r\u0010\u0013\u001a\u00060\u0007j\u0002`\bHÆ\u0003J+\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\f\b\u0002\u0010\u0006\u001a\u00060\u0007j\u0002`\bHÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0006\u001a\u00060\u0007j\u0002`\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/feedback/addaccesscode/AddAccessCodeTaskHandlerContract;", "", "resources", "Lcom/amazon/rabbit/android/presentation/collectsingletextentry/CollectSingleTextEntryContract;", "addressId", "", FeedbackDaoConstants.COL_ADDRESS_ID_TYPE, "Lcom/amazon/lastmile/itinerary/models/AddressIdType;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/AddressIdType;", "<init>", "(Lcom/amazon/rabbit/android/presentation/collectsingletextentry/CollectSingleTextEntryContract;Ljava/lang/String;Lcom/amazon/lastmile/itinerary/models/AddressIdType;)V", "getResources", "()Lcom/amazon/rabbit/android/presentation/collectsingletextentry/CollectSingleTextEntryContract;", "getAddressId", "()Ljava/lang/String;", "getAddressIdType", "()Lcom/amazon/lastmile/itinerary/models/AddressIdType;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AddAccessCodeTaskHandlerContract {
    private final String addressId;
    private final AddressIdType addressIdType;
    private final CollectSingleTextEntryContract resources;

    public AddAccessCodeTaskHandlerContract(CollectSingleTextEntryContract resources, String addressId, AddressIdType addressIdType) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(addressIdType, "addressIdType");
        this.resources = resources;
        this.addressId = addressId;
        this.addressIdType = addressIdType;
    }

    public static /* synthetic */ AddAccessCodeTaskHandlerContract copy$default(AddAccessCodeTaskHandlerContract addAccessCodeTaskHandlerContract, CollectSingleTextEntryContract collectSingleTextEntryContract, String str, AddressIdType addressIdType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            collectSingleTextEntryContract = addAccessCodeTaskHandlerContract.resources;
        }
        if ((i2 & 2) != 0) {
            str = addAccessCodeTaskHandlerContract.addressId;
        }
        if ((i2 & 4) != 0) {
            addressIdType = addAccessCodeTaskHandlerContract.addressIdType;
        }
        return addAccessCodeTaskHandlerContract.copy(collectSingleTextEntryContract, str, addressIdType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CollectSingleTextEntryContract getResources() {
        return this.resources;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AddressIdType getAddressIdType() {
        return this.addressIdType;
    }

    public final AddAccessCodeTaskHandlerContract copy(CollectSingleTextEntryContract resources, String addressId, AddressIdType addressIdType) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(addressIdType, "addressIdType");
        return new AddAccessCodeTaskHandlerContract(resources, addressId, addressIdType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddAccessCodeTaskHandlerContract)) {
            return false;
        }
        AddAccessCodeTaskHandlerContract addAccessCodeTaskHandlerContract = (AddAccessCodeTaskHandlerContract) other;
        return Intrinsics.areEqual(this.resources, addAccessCodeTaskHandlerContract.resources) && Intrinsics.areEqual(this.addressId, addAccessCodeTaskHandlerContract.addressId) && this.addressIdType == addAccessCodeTaskHandlerContract.addressIdType;
    }

    public final String getAddressId() {
        return this.addressId;
    }

    public final AddressIdType getAddressIdType() {
        return this.addressIdType;
    }

    public final CollectSingleTextEntryContract getResources() {
        return this.resources;
    }

    public int hashCode() {
        return this.addressIdType.hashCode() + c$$ExternalSyntheticOutline0.m(this.resources.hashCode() * 31, 31, this.addressId);
    }

    public String toString() {
        return "AddAccessCodeTaskHandlerContract(resources=" + this.resources + ", addressId=" + this.addressId + ", addressIdType=" + this.addressIdType + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
