package com.amazon.rabbit.android.onroad.core.data.disposition;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.itinerarycontract.tr.TransportObjectReason;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class UnPickupableOption extends BaseDispositionOption {
    public static final Parcelable.Creator<UnPickupableOption> CREATOR = new Parcelable.Creator<UnPickupableOption>() { // from class: com.amazon.rabbit.android.onroad.core.data.disposition.UnPickupableOption.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UnPickupableOption createFromParcel(Parcel parcel) {
            return new UnPickupableOption(parcel, 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UnPickupableOption[] newArray(int i2) {
            return new UnPickupableOption[i2];
        }
    };
    public static final String TAG = "UnPickupableOption";
    public boolean allowSelectAll;
    public boolean availableOutsideGeofence;
    public List<String> hideForTrPickupInstruction;
    public boolean isItemVerificationOption;
    public boolean isTerminal;
    public List<String> showForOperationLevels;
    public List<String> showForTrPickupInstruction;

    public UnPickupableOption() {
        this.showForOperationLevels = new ArrayList();
        this.showForTrPickupInstruction = new ArrayList();
        this.hideForTrPickupInstruction = new ArrayList();
        this.isTerminal = false;
        this.isItemVerificationOption = false;
        this.allowSelectAll = false;
        this.availableOutsideGeofence = false;
    }

    private UnPickupableOption(Parcel parcel) {
        this.showForOperationLevels = new ArrayList();
        this.showForTrPickupInstruction = new ArrayList();
        this.hideForTrPickupInstruction = new ArrayList();
        this.isTerminal = false;
        this.isItemVerificationOption = false;
        this.allowSelectAll = false;
        this.availableOutsideGeofence = false;
        this.reasonCode = TransportObjectReason.valueOf(parcel.readString());
        parcel.readStringList(this.showForOperationLevels);
        parcel.readStringList(this.showForTrPickupInstruction);
        parcel.readStringList(this.hideForTrInstructions);
        parcel.readStringList(this.showForTrInstructions);
        parcel.readStringList(this.hideForTrClientIds);
        parcel.readStringList(this.showForTrClientIds);
        parcel.readStringList(this.showForOperationAttributes);
        this.isTerminal = parcel.readByte() != 0;
        this.isItemVerificationOption = parcel.readByte() != 0;
        this.allowSelectAll = parcel.readByte() != 0;
        this.availableOutsideGeofence = parcel.readByte() != 0;
    }

    public /* synthetic */ UnPickupableOption(Parcel parcel, int i2) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.amazon.rabbit.android.onroad.core.data.disposition.BaseDispositionOption
    public String toString() {
        StringBuilder sb = new StringBuilder("UnPickupableOption(super=");
        sb.append(super.toString());
        sb.append(", showForOperationLevels=");
        sb.append(this.showForOperationLevels);
        sb.append(", showForTrPickupInstruction=");
        sb.append(this.showForTrPickupInstruction);
        sb.append(", hideForTrPickupInstruction=");
        sb.append(this.hideForTrPickupInstruction);
        sb.append(", isTerminal=");
        sb.append(this.isTerminal);
        sb.append(", isItemVerificationOption=");
        sb.append(this.isItemVerificationOption);
        sb.append(", allowSelectAll=");
        sb.append(this.allowSelectAll);
        sb.append(", availableOutsideGeofence=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, this.availableOutsideGeofence, CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.reasonCode.name());
        parcel.writeStringList(this.showForOperationLevels);
        parcel.writeStringList(this.showForTrPickupInstruction);
        parcel.writeStringList(this.hideForTrInstructions);
        parcel.writeStringList(this.showForTrInstructions);
        parcel.writeStringList(this.hideForTrClientIds);
        parcel.writeStringList(this.showForTrClientIds);
        parcel.writeStringList(this.showForOperationAttributes);
        parcel.writeByte(this.isTerminal ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isItemVerificationOption ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.allowSelectAll ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.availableOutsideGeofence ? (byte) 1 : (byte) 0);
    }
}
