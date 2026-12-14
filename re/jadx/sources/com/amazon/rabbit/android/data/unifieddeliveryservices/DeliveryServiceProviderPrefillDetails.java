package com.amazon.rabbit.android.data.unifieddeliveryservices;

import a.C0742g$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.parser.CLElement$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EWastePrefillData.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b*\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B¯\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010\"J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J¶\u0001\u00105\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00106J\u0014\u00107\u001a\u00020\u000f2\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00109\u001a\u00020:HÖ\u0081\u0004J\n\u0010;\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0016R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0016R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0016¨\u0006<"}, d2 = {"Lcom/amazon/rabbit/android/data/unifieddeliveryservices/DeliveryServiceProviderPrefillDetails;", "", "companyName", "", "companyAddress", "Lcom/amazon/rabbit/android/data/unifieddeliveryservices/Address;", "fiscalCode", "transportationNumber", "registrationNumber", "companyGln", "companyContact", "companyMail", "companyTelephone", "companySiret", "companyExemptedOfReceipt", "", "companyDepartment", "companyReceiptNumber", "companyValidityLimit", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/data/unifieddeliveryservices/Address;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCompanyName", "()Ljava/lang/String;", "getCompanyAddress", "()Lcom/amazon/rabbit/android/data/unifieddeliveryservices/Address;", "getFiscalCode", "getTransportationNumber", "getRegistrationNumber", "getCompanyGln", "getCompanyContact", "getCompanyMail", "getCompanyTelephone", "getCompanySiret", "getCompanyExemptedOfReceipt", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCompanyDepartment", "getCompanyReceiptNumber", "getCompanyValidityLimit", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(Ljava/lang/String;Lcom/amazon/rabbit/android/data/unifieddeliveryservices/Address;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/amazon/rabbit/android/data/unifieddeliveryservices/DeliveryServiceProviderPrefillDetails;", "equals", "other", "hashCode", "", "toString", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DeliveryServiceProviderPrefillDetails {
    private final Address companyAddress;
    private final String companyContact;
    private final String companyDepartment;
    private final Boolean companyExemptedOfReceipt;
    private final String companyGln;
    private final String companyMail;
    private final String companyName;
    private final String companyReceiptNumber;
    private final String companySiret;
    private final String companyTelephone;
    private final String companyValidityLimit;
    private final String fiscalCode;
    private final String registrationNumber;
    private final String transportationNumber;

    public DeliveryServiceProviderPrefillDetails() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
    }

    public DeliveryServiceProviderPrefillDetails(String str, Address address, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Boolean bool, String str10, String str11, String str12) {
        this.companyName = str;
        this.companyAddress = address;
        this.fiscalCode = str2;
        this.transportationNumber = str3;
        this.registrationNumber = str4;
        this.companyGln = str5;
        this.companyContact = str6;
        this.companyMail = str7;
        this.companyTelephone = str8;
        this.companySiret = str9;
        this.companyExemptedOfReceipt = bool;
        this.companyDepartment = str10;
        this.companyReceiptNumber = str11;
        this.companyValidityLimit = str12;
    }

    public /* synthetic */ DeliveryServiceProviderPrefillDetails(String str, Address address, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Boolean bool, String str10, String str11, String str12, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : address, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? null : str4, (i2 & 32) != 0 ? null : str5, (i2 & 64) != 0 ? null : str6, (i2 & 128) != 0 ? null : str7, (i2 & 256) != 0 ? null : str8, (i2 & 512) != 0 ? null : str9, (i2 & 1024) != 0 ? null : bool, (i2 & 2048) != 0 ? null : str10, (i2 & 4096) != 0 ? null : str11, (i2 & 8192) != 0 ? null : str12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCompanyName() {
        return this.companyName;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getCompanySiret() {
        return this.companySiret;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Boolean getCompanyExemptedOfReceipt() {
        return this.companyExemptedOfReceipt;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getCompanyDepartment() {
        return this.companyDepartment;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getCompanyReceiptNumber() {
        return this.companyReceiptNumber;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getCompanyValidityLimit() {
        return this.companyValidityLimit;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Address getCompanyAddress() {
        return this.companyAddress;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFiscalCode() {
        return this.fiscalCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTransportationNumber() {
        return this.transportationNumber;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRegistrationNumber() {
        return this.registrationNumber;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCompanyGln() {
        return this.companyGln;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCompanyContact() {
        return this.companyContact;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCompanyMail() {
        return this.companyMail;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getCompanyTelephone() {
        return this.companyTelephone;
    }

    public final DeliveryServiceProviderPrefillDetails copy(String companyName, Address companyAddress, String fiscalCode, String transportationNumber, String registrationNumber, String companyGln, String companyContact, String companyMail, String companyTelephone, String companySiret, Boolean companyExemptedOfReceipt, String companyDepartment, String companyReceiptNumber, String companyValidityLimit) {
        return new DeliveryServiceProviderPrefillDetails(companyName, companyAddress, fiscalCode, transportationNumber, registrationNumber, companyGln, companyContact, companyMail, companyTelephone, companySiret, companyExemptedOfReceipt, companyDepartment, companyReceiptNumber, companyValidityLimit);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeliveryServiceProviderPrefillDetails)) {
            return false;
        }
        DeliveryServiceProviderPrefillDetails deliveryServiceProviderPrefillDetails = (DeliveryServiceProviderPrefillDetails) other;
        return Intrinsics.areEqual(this.companyName, deliveryServiceProviderPrefillDetails.companyName) && Intrinsics.areEqual(this.companyAddress, deliveryServiceProviderPrefillDetails.companyAddress) && Intrinsics.areEqual(this.fiscalCode, deliveryServiceProviderPrefillDetails.fiscalCode) && Intrinsics.areEqual(this.transportationNumber, deliveryServiceProviderPrefillDetails.transportationNumber) && Intrinsics.areEqual(this.registrationNumber, deliveryServiceProviderPrefillDetails.registrationNumber) && Intrinsics.areEqual(this.companyGln, deliveryServiceProviderPrefillDetails.companyGln) && Intrinsics.areEqual(this.companyContact, deliveryServiceProviderPrefillDetails.companyContact) && Intrinsics.areEqual(this.companyMail, deliveryServiceProviderPrefillDetails.companyMail) && Intrinsics.areEqual(this.companyTelephone, deliveryServiceProviderPrefillDetails.companyTelephone) && Intrinsics.areEqual(this.companySiret, deliveryServiceProviderPrefillDetails.companySiret) && Intrinsics.areEqual(this.companyExemptedOfReceipt, deliveryServiceProviderPrefillDetails.companyExemptedOfReceipt) && Intrinsics.areEqual(this.companyDepartment, deliveryServiceProviderPrefillDetails.companyDepartment) && Intrinsics.areEqual(this.companyReceiptNumber, deliveryServiceProviderPrefillDetails.companyReceiptNumber) && Intrinsics.areEqual(this.companyValidityLimit, deliveryServiceProviderPrefillDetails.companyValidityLimit);
    }

    public final Address getCompanyAddress() {
        return this.companyAddress;
    }

    public final String getCompanyContact() {
        return this.companyContact;
    }

    public final String getCompanyDepartment() {
        return this.companyDepartment;
    }

    public final Boolean getCompanyExemptedOfReceipt() {
        return this.companyExemptedOfReceipt;
    }

    public final String getCompanyGln() {
        return this.companyGln;
    }

    public final String getCompanyMail() {
        return this.companyMail;
    }

    public final String getCompanyName() {
        return this.companyName;
    }

    public final String getCompanyReceiptNumber() {
        return this.companyReceiptNumber;
    }

    public final String getCompanySiret() {
        return this.companySiret;
    }

    public final String getCompanyTelephone() {
        return this.companyTelephone;
    }

    public final String getCompanyValidityLimit() {
        return this.companyValidityLimit;
    }

    public final String getFiscalCode() {
        return this.fiscalCode;
    }

    public final String getRegistrationNumber() {
        return this.registrationNumber;
    }

    public final String getTransportationNumber() {
        return this.transportationNumber;
    }

    public int hashCode() {
        String str = this.companyName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Address address = this.companyAddress;
        int iHashCode2 = (iHashCode + (address == null ? 0 : address.hashCode())) * 31;
        String str2 = this.fiscalCode;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.transportationNumber;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.registrationNumber;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.companyGln;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.companyContact;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.companyMail;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.companyTelephone;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.companySiret;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Boolean bool = this.companyExemptedOfReceipt;
        int iHashCode11 = (iHashCode10 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str10 = this.companyDepartment;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.companyReceiptNumber;
        int iHashCode13 = (iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.companyValidityLimit;
        return iHashCode13 + (str12 != null ? str12.hashCode() : 0);
    }

    public String toString() {
        String str = this.companyName;
        Address address = this.companyAddress;
        String str2 = this.fiscalCode;
        String str3 = this.transportationNumber;
        String str4 = this.registrationNumber;
        String str5 = this.companyGln;
        String str6 = this.companyContact;
        String str7 = this.companyMail;
        String str8 = this.companyTelephone;
        String str9 = this.companySiret;
        Boolean bool = this.companyExemptedOfReceipt;
        String str10 = this.companyDepartment;
        String str11 = this.companyReceiptNumber;
        String str12 = this.companyValidityLimit;
        StringBuilder sb = new StringBuilder("DeliveryServiceProviderPrefillDetails(companyName=");
        sb.append(str);
        sb.append(", companyAddress=");
        sb.append(address);
        sb.append(", fiscalCode=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str2, ", transportationNumber=", str3, ", registrationNumber=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str4, ", companyGln=", str5, ", companyContact=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str6, ", companyMail=", str7, ", companyTelephone=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str8, ", companySiret=", str9, ", companyExemptedOfReceipt=");
        CLElement$$ExternalSyntheticOutline0.m(bool, ", companyDepartment=", str10, ", companyReceiptNumber=", sb);
        return C0742g$$ExternalSyntheticOutline0.m(sb, str11, ", companyValidityLimit=", str12, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
