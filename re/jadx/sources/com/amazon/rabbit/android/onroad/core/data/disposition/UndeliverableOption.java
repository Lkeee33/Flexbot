package com.amazon.rabbit.android.onroad.core.data.disposition;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.lastmile.itinerary.models.FulfillmentReason;
import com.amazon.rabbit.android.data.ptrs.model.ItemReasonCode;
import com.amazon.rabbit.android.data.ptrs.model.ItemStatusCode;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.itinerarycontract.tr.TransportObjectReason;
import com.amazon.rabbit.itinerarycontract.tr.TransportObjectState;

/* JADX INFO: loaded from: classes8.dex */
public class UndeliverableOption extends BaseDispositionOption {
    public static final Parcelable.Creator<UndeliverableOption> CREATOR = new Parcelable.Creator<UndeliverableOption>() { // from class: com.amazon.rabbit.android.onroad.core.data.disposition.UndeliverableOption.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UndeliverableOption createFromParcel(Parcel parcel) {
            return new UndeliverableOption(parcel, 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UndeliverableOption[] newArray(int i2) {
            return new UndeliverableOption[i2];
        }
    };
    public boolean availableOutsideGeofence;
    public boolean isPhotoRequired;
    public boolean showOption;

    public UndeliverableOption() {
        this.showOption = true;
        this.isPhotoRequired = false;
    }

    private UndeliverableOption(Parcel parcel) {
        this.showOption = true;
        this.isPhotoRequired = false;
        this.statusCode = TransportObjectState.valueOf(parcel.readString());
        this.reasonCode = TransportObjectReason.valueOf(parcel.readString());
        this.itemStatusCode = ItemStatusCode.valueOf(parcel.readString());
        this.itemReasonCode = ItemReasonCode.valueOf(parcel.readString());
        parcel.readStringList(this.hideForTrInstructions);
        parcel.readStringList(this.showForTrInstructions);
        parcel.readStringList(this.hideForTrClientIds);
        parcel.readStringList(this.showForTrClientIds);
        parcel.readStringList(this.showForOperationAttributes);
        this.availableOutsideGeofence = parcel.readByte() != 0;
        this.showOption = parcel.readByte() != 0;
        String string = parcel.readString();
        if (string != null) {
            this.pickupReasonCodeForExchange = TransportObjectReason.valueOf(string);
        } else {
            this.pickupReasonCodeForExchange = null;
        }
        parcel.readStringList(this.reasonCodeInstructions);
        String string2 = parcel.readString();
        if (string2 != null) {
            this.fulfillmentReasonCode = FulfillmentReason.valueOf(string2);
        } else {
            this.fulfillmentReasonCode = null;
        }
        this.isPhotoRequired = parcel.readByte() != 0;
    }

    public /* synthetic */ UndeliverableOption(Parcel parcel, int i2) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.amazon.rabbit.android.onroad.core.data.disposition.BaseDispositionOption
    public String toString() {
        StringBuilder sb = new StringBuilder("UndeliverableOption(super=");
        sb.append(super.toString());
        sb.append(", availableOutsideGeofence=");
        sb.append(this.availableOutsideGeofence);
        sb.append(", showOption=");
        sb.append(this.showOption);
        sb.append(", isPhotoRequired=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, this.isPhotoRequired, CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.statusCode.name());
        parcel.writeString(this.reasonCode.name());
        parcel.writeString(this.itemStatusCode.name());
        parcel.writeString(this.itemReasonCode.name());
        parcel.writeStringList(this.hideForTrInstructions);
        parcel.writeStringList(this.showForTrInstructions);
        parcel.writeStringList(this.hideForTrClientIds);
        parcel.writeStringList(this.showForTrClientIds);
        parcel.writeStringList(this.showForOperationAttributes);
        parcel.writeByte(this.availableOutsideGeofence ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.showOption ? (byte) 1 : (byte) 0);
        TransportObjectReason transportObjectReason = this.pickupReasonCodeForExchange;
        if (transportObjectReason != null) {
            parcel.writeString(transportObjectReason.name());
        } else {
            parcel.writeString(null);
        }
        parcel.writeStringList(this.reasonCodeInstructions);
        FulfillmentReason fulfillmentReason = this.fulfillmentReasonCode;
        if (fulfillmentReason != null) {
            parcel.writeString(fulfillmentReason.name());
        } else {
            parcel.writeString(null);
        }
        parcel.writeByte(this.isPhotoRequired ? (byte) 1 : (byte) 0);
    }
}
