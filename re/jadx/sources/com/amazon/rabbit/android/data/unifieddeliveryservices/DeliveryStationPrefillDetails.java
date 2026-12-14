package com.amazon.rabbit.android.data.unifieddeliveryservices;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EWastePrefillData.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0081\u0001\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0014\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010,\u001a\u00020-HÖ\u0081\u0004J\n\u0010.\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006/"}, d2 = {"Lcom/amazon/rabbit/android/data/unifieddeliveryservices/DeliveryStationPrefillDetails;", "", "registrationNumber", "", "wasteLicensePermit", "Lcom/amazon/rabbit/android/data/unifieddeliveryservices/PermitDetails;", "glnNumber", "stationContact", "stationEmail", "stationTelephone", "stationSiret", "stationProcessingOperation", "stationCap", "stationAddress", "Lcom/amazon/rabbit/android/data/unifieddeliveryservices/Address;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/data/unifieddeliveryservices/PermitDetails;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/data/unifieddeliveryservices/Address;)V", "getRegistrationNumber", "()Ljava/lang/String;", "getWasteLicensePermit", "()Lcom/amazon/rabbit/android/data/unifieddeliveryservices/PermitDetails;", "getGlnNumber", "getStationContact", "getStationEmail", "getStationTelephone", "getStationSiret", "getStationProcessingOperation", "getStationCap", "getStationAddress", "()Lcom/amazon/rabbit/android/data/unifieddeliveryservices/Address;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "", "toString", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DeliveryStationPrefillDetails {
    private final String glnNumber;
    private final String registrationNumber;
    private final Address stationAddress;
    private final String stationCap;
    private final String stationContact;
    private final String stationEmail;
    private final String stationProcessingOperation;
    private final String stationSiret;
    private final String stationTelephone;
    private final PermitDetails wasteLicensePermit;

    public DeliveryStationPrefillDetails() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    public DeliveryStationPrefillDetails(String str, PermitDetails permitDetails, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Address address) {
        this.registrationNumber = str;
        this.wasteLicensePermit = permitDetails;
        this.glnNumber = str2;
        this.stationContact = str3;
        this.stationEmail = str4;
        this.stationTelephone = str5;
        this.stationSiret = str6;
        this.stationProcessingOperation = str7;
        this.stationCap = str8;
        this.stationAddress = address;
    }

    public /* synthetic */ DeliveryStationPrefillDetails(String str, PermitDetails permitDetails, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Address address, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : permitDetails, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? null : str4, (i2 & 32) != 0 ? null : str5, (i2 & 64) != 0 ? null : str6, (i2 & 128) != 0 ? null : str7, (i2 & 256) != 0 ? null : str8, (i2 & 512) != 0 ? null : address);
    }

    public static /* synthetic */ DeliveryStationPrefillDetails copy$default(DeliveryStationPrefillDetails deliveryStationPrefillDetails, String str, PermitDetails permitDetails, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Address address, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = deliveryStationPrefillDetails.registrationNumber;
        }
        if ((i2 & 2) != 0) {
            permitDetails = deliveryStationPrefillDetails.wasteLicensePermit;
        }
        if ((i2 & 4) != 0) {
            str2 = deliveryStationPrefillDetails.glnNumber;
        }
        if ((i2 & 8) != 0) {
            str3 = deliveryStationPrefillDetails.stationContact;
        }
        if ((i2 & 16) != 0) {
            str4 = deliveryStationPrefillDetails.stationEmail;
        }
        if ((i2 & 32) != 0) {
            str5 = deliveryStationPrefillDetails.stationTelephone;
        }
        if ((i2 & 64) != 0) {
            str6 = deliveryStationPrefillDetails.stationSiret;
        }
        if ((i2 & 128) != 0) {
            str7 = deliveryStationPrefillDetails.stationProcessingOperation;
        }
        if ((i2 & 256) != 0) {
            str8 = deliveryStationPrefillDetails.stationCap;
        }
        if ((i2 & 512) != 0) {
            address = deliveryStationPrefillDetails.stationAddress;
        }
        String str9 = str8;
        Address address2 = address;
        String str10 = str6;
        String str11 = str7;
        String str12 = str4;
        String str13 = str5;
        return deliveryStationPrefillDetails.copy(str, permitDetails, str2, str3, str12, str13, str10, str11, str9, address2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRegistrationNumber() {
        return this.registrationNumber;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Address getStationAddress() {
        return this.stationAddress;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PermitDetails getWasteLicensePermit() {
        return this.wasteLicensePermit;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getGlnNumber() {
        return this.glnNumber;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStationContact() {
        return this.stationContact;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStationEmail() {
        return this.stationEmail;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getStationTelephone() {
        return this.stationTelephone;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getStationSiret() {
        return this.stationSiret;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getStationProcessingOperation() {
        return this.stationProcessingOperation;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getStationCap() {
        return this.stationCap;
    }

    public final DeliveryStationPrefillDetails copy(String registrationNumber, PermitDetails wasteLicensePermit, String glnNumber, String stationContact, String stationEmail, String stationTelephone, String stationSiret, String stationProcessingOperation, String stationCap, Address stationAddress) {
        return new DeliveryStationPrefillDetails(registrationNumber, wasteLicensePermit, glnNumber, stationContact, stationEmail, stationTelephone, stationSiret, stationProcessingOperation, stationCap, stationAddress);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeliveryStationPrefillDetails)) {
            return false;
        }
        DeliveryStationPrefillDetails deliveryStationPrefillDetails = (DeliveryStationPrefillDetails) other;
        return Intrinsics.areEqual(this.registrationNumber, deliveryStationPrefillDetails.registrationNumber) && Intrinsics.areEqual(this.wasteLicensePermit, deliveryStationPrefillDetails.wasteLicensePermit) && Intrinsics.areEqual(this.glnNumber, deliveryStationPrefillDetails.glnNumber) && Intrinsics.areEqual(this.stationContact, deliveryStationPrefillDetails.stationContact) && Intrinsics.areEqual(this.stationEmail, deliveryStationPrefillDetails.stationEmail) && Intrinsics.areEqual(this.stationTelephone, deliveryStationPrefillDetails.stationTelephone) && Intrinsics.areEqual(this.stationSiret, deliveryStationPrefillDetails.stationSiret) && Intrinsics.areEqual(this.stationProcessingOperation, deliveryStationPrefillDetails.stationProcessingOperation) && Intrinsics.areEqual(this.stationCap, deliveryStationPrefillDetails.stationCap) && Intrinsics.areEqual(this.stationAddress, deliveryStationPrefillDetails.stationAddress);
    }

    public final String getGlnNumber() {
        return this.glnNumber;
    }

    public final String getRegistrationNumber() {
        return this.registrationNumber;
    }

    public final Address getStationAddress() {
        return this.stationAddress;
    }

    public final String getStationCap() {
        return this.stationCap;
    }

    public final String getStationContact() {
        return this.stationContact;
    }

    public final String getStationEmail() {
        return this.stationEmail;
    }

    public final String getStationProcessingOperation() {
        return this.stationProcessingOperation;
    }

    public final String getStationSiret() {
        return this.stationSiret;
    }

    public final String getStationTelephone() {
        return this.stationTelephone;
    }

    public final PermitDetails getWasteLicensePermit() {
        return this.wasteLicensePermit;
    }

    public int hashCode() {
        String str = this.registrationNumber;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        PermitDetails permitDetails = this.wasteLicensePermit;
        int iHashCode2 = (iHashCode + (permitDetails == null ? 0 : permitDetails.hashCode())) * 31;
        String str2 = this.glnNumber;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.stationContact;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.stationEmail;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.stationTelephone;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.stationSiret;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.stationProcessingOperation;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.stationCap;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Address address = this.stationAddress;
        return iHashCode9 + (address != null ? address.hashCode() : 0);
    }

    public String toString() {
        String str = this.registrationNumber;
        PermitDetails permitDetails = this.wasteLicensePermit;
        String str2 = this.glnNumber;
        String str3 = this.stationContact;
        String str4 = this.stationEmail;
        String str5 = this.stationTelephone;
        String str6 = this.stationSiret;
        String str7 = this.stationProcessingOperation;
        String str8 = this.stationCap;
        Address address = this.stationAddress;
        StringBuilder sb = new StringBuilder("DeliveryStationPrefillDetails(registrationNumber=");
        sb.append(str);
        sb.append(", wasteLicensePermit=");
        sb.append(permitDetails);
        sb.append(", glnNumber=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str2, ", stationContact=", str3, ", stationEmail=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str4, ", stationTelephone=", str5, ", stationSiret=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str6, ", stationProcessingOperation=", str7, ", stationCap=");
        sb.append(str8);
        sb.append(", stationAddress=");
        sb.append(address);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
