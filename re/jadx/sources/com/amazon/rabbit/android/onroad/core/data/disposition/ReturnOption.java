package com.amazon.rabbit.android.onroad.core.data.disposition;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.lastmile.itinerary.models.FulfillmentReason;
import com.amazon.rabbit.android.data.ptrs.model.ItemReasonCode;
import com.amazon.rabbit.android.data.ptrs.model.ItemStatusCode;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.reason.ReturnMenuReason;
import com.amazon.rabbit.itinerarycontract.tr.TransportObjectReason;
import com.amazon.rabbit.itinerarycontract.tr.TransportObjectState;

/* JADX INFO: loaded from: classes8.dex */
public class ReturnOption extends BaseDispositionOption {
    public static final Parcelable.Creator<ReturnOption> CREATOR = new Parcelable.Creator<ReturnOption>() { // from class: com.amazon.rabbit.android.onroad.core.data.disposition.ReturnOption.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ReturnOption createFromParcel(Parcel parcel) {
            return new ReturnOption(parcel, 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ReturnOption[] newArray(int i2) {
            return new ReturnOption[i2];
        }
    };
    public static final String TAG = "ReturnOption";
    public boolean canOperateOnOrder;
    public boolean canOperateOnPackages;
    public boolean isPhotoRequired;
    public boolean isValidForGroupReturn;
    public boolean requireCustomerPresence;
    public boolean requireOTP;
    public ReturnMenuReason returnMenuReason;
    public boolean showInMenu;

    public ReturnOption() {
        this.returnMenuReason = null;
        this.showInMenu = true;
        this.requireCustomerPresence = false;
        this.isValidForGroupReturn = true;
        this.canOperateOnOrder = false;
        this.canOperateOnPackages = false;
        this.requireOTP = false;
        this.isPhotoRequired = false;
    }

    private ReturnOption(Parcel parcel) {
        this.returnMenuReason = null;
        this.showInMenu = true;
        this.requireCustomerPresence = false;
        this.isValidForGroupReturn = true;
        this.canOperateOnOrder = false;
        this.canOperateOnPackages = false;
        this.requireOTP = false;
        this.isPhotoRequired = false;
        this.returnMenuReason = ReturnMenuReason.valueOf(parcel.readString());
        this.itemStatusCode = ItemStatusCode.valueOf(parcel.readString());
        this.itemReasonCode = ItemReasonCode.valueOf(parcel.readString());
        this.reasonCode = TransportObjectReason.valueOf(parcel.readString());
        this.statusCode = TransportObjectState.valueOf(parcel.readString());
        boolean[] zArr = new boolean[7];
        parcel.readBooleanArray(zArr);
        this.showInMenu = zArr[0];
        this.requireCustomerPresence = zArr[1];
        this.isValidForGroupReturn = zArr[2];
        this.canOperateOnOrder = zArr[3];
        this.canOperateOnPackages = zArr[4];
        this.requireOTP = zArr[5];
        this.isPhotoRequired = zArr[6];
        parcel.readStringList(this.hideForTrInstructions);
        parcel.readStringList(this.showForTrInstructions);
        parcel.readStringList(this.hideForTrClientIds);
        parcel.readStringList(this.showForTrClientIds);
        parcel.readStringList(this.showForOperationAttributes);
        String string = parcel.readString();
        if (string != null) {
            this.pickupReasonCodeForExchange = TransportObjectReason.valueOf(string);
        } else {
            this.pickupReasonCodeForExchange = null;
        }
        String string2 = parcel.readString();
        if (string2 != null) {
            this.fulfillmentReasonCode = FulfillmentReason.valueOf(string2);
        } else {
            this.fulfillmentReasonCode = null;
        }
    }

    public /* synthetic */ ReturnOption(Parcel parcel, int i2) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.amazon.rabbit.android.onroad.core.data.disposition.BaseDispositionOption
    public String toString() {
        StringBuilder sb = new StringBuilder("ReturnOption(returnMenuReason=");
        sb.append(this.returnMenuReason);
        sb.append(", showInMenu=");
        sb.append(this.showInMenu);
        sb.append(", requireCustomerPresence=");
        sb.append(this.requireCustomerPresence);
        sb.append(", isValidForGroupReturn=");
        sb.append(this.isValidForGroupReturn);
        sb.append(", canOperateOnOrder=");
        sb.append(this.canOperateOnOrder);
        sb.append(", canOperateOnPackages=");
        sb.append(this.canOperateOnPackages);
        sb.append(", fulfillmentReasonCode=");
        sb.append(this.fulfillmentReasonCode);
        sb.append(", requireOTP=");
        sb.append(this.requireOTP);
        sb.append(", isPhotoRequired=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, this.isPhotoRequired, CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.returnMenuReason.name());
        parcel.writeString(this.itemStatusCode.name());
        parcel.writeString(this.itemReasonCode.name());
        parcel.writeString(this.reasonCode.name());
        parcel.writeString(this.statusCode.name());
        parcel.writeBooleanArray(new boolean[]{this.showInMenu, this.requireCustomerPresence, this.isValidForGroupReturn, this.canOperateOnOrder, this.canOperateOnPackages, this.requireOTP, this.isPhotoRequired});
        parcel.writeStringList(this.hideForTrInstructions);
        parcel.writeStringList(this.showForTrInstructions);
        parcel.writeStringList(this.hideForTrClientIds);
        parcel.writeStringList(this.showForTrClientIds);
        parcel.writeStringList(this.showForOperationAttributes);
        TransportObjectReason transportObjectReason = this.pickupReasonCodeForExchange;
        if (transportObjectReason != null) {
            parcel.writeString(transportObjectReason.name());
        } else {
            parcel.writeString(null);
        }
        FulfillmentReason fulfillmentReason = this.fulfillmentReasonCode;
        if (fulfillmentReason != null) {
            parcel.writeString(fulfillmentReason.name());
        } else {
            parcel.writeString(null);
        }
    }
}
