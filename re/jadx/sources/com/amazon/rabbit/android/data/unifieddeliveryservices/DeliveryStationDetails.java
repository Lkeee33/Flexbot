package com.amazon.rabbit.android.data.unifieddeliveryservices;

import a.G$$ExternalSyntheticOutline0;
import androidx.autofill.HintConstants;
import com.amazon.rabbit.android.data.deg.EnrichmentsDaoConstants;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TransportationWasteForm.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b5\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BÏ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\t\u00100\u001a\u00020\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u00105\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\"J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003JØ\u0001\u0010A\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010BJ\u0014\u0010C\u001a\u00020\u000b2\b\u0010D\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010E\u001a\u00020FHÖ\u0081\u0004J\n\u0010G\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010#\u001a\u0004\b\n\u0010\"R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001bR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001bR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001bR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b)\u0010(R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b*\u0010(R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b+\u0010(R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001bR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001bR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001bR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001b¨\u0006H"}, d2 = {"Lcom/amazon/rabbit/android/data/unifieddeliveryservices/DeliveryStationDetails;", "", EnrichmentsDaoConstants.COL_SHIPPERPACKAGESTATIONCODE, "", PlaceEnrichmentDaoImpl.COL_PLACE_ADDRESS, "Lcom/amazon/rabbit/android/data/unifieddeliveryservices/Address;", "emailAddress", HintConstants.AUTOFILL_HINT_PHONE_NUMBER, "smDetails", "Lcom/amazon/rabbit/android/data/unifieddeliveryservices/StationManagerDetails;", "isLocalAuthority", "", "glnNumber", "waybillNumber", "registrationNumber", "wasteLicensePermit", "Lcom/amazon/rabbit/android/data/unifieddeliveryservices/PermitDetails;", "registeredWasteCarrierPermit", "holderOfWasteLicenseOrPermit", "professionalCollectorTransporterPermit", "stationContact", "processingOperation", "cap", "stationSiret", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/data/unifieddeliveryservices/Address;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/data/unifieddeliveryservices/StationManagerDetails;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/data/unifieddeliveryservices/PermitDetails;Lcom/amazon/rabbit/android/data/unifieddeliveryservices/PermitDetails;Lcom/amazon/rabbit/android/data/unifieddeliveryservices/PermitDetails;Lcom/amazon/rabbit/android/data/unifieddeliveryservices/PermitDetails;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getStationCode", "()Ljava/lang/String;", "getAddress", "()Lcom/amazon/rabbit/android/data/unifieddeliveryservices/Address;", "getEmailAddress", "getPhoneNumber", "getSmDetails", "()Lcom/amazon/rabbit/android/data/unifieddeliveryservices/StationManagerDetails;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getGlnNumber", "getWaybillNumber", "getRegistrationNumber", "getWasteLicensePermit", "()Lcom/amazon/rabbit/android/data/unifieddeliveryservices/PermitDetails;", "getRegisteredWasteCarrierPermit", "getHolderOfWasteLicenseOrPermit", "getProfessionalCollectorTransporterPermit", "getStationContact", "getProcessingOperation", "getCap", "getStationSiret", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "(Ljava/lang/String;Lcom/amazon/rabbit/android/data/unifieddeliveryservices/Address;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/data/unifieddeliveryservices/StationManagerDetails;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/data/unifieddeliveryservices/PermitDetails;Lcom/amazon/rabbit/android/data/unifieddeliveryservices/PermitDetails;Lcom/amazon/rabbit/android/data/unifieddeliveryservices/PermitDetails;Lcom/amazon/rabbit/android/data/unifieddeliveryservices/PermitDetails;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/amazon/rabbit/android/data/unifieddeliveryservices/DeliveryStationDetails;", "equals", "other", "hashCode", "", "toString", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DeliveryStationDetails {
    private final Address address;
    private final String cap;
    private final String emailAddress;
    private final String glnNumber;
    private final PermitDetails holderOfWasteLicenseOrPermit;
    private final Boolean isLocalAuthority;
    private final String phoneNumber;
    private final String processingOperation;
    private final PermitDetails professionalCollectorTransporterPermit;
    private final PermitDetails registeredWasteCarrierPermit;
    private final String registrationNumber;
    private final StationManagerDetails smDetails;
    private final String stationCode;
    private final String stationContact;
    private final String stationSiret;
    private final PermitDetails wasteLicensePermit;
    private final String waybillNumber;

    public DeliveryStationDetails(String stationCode, Address address, String str, String str2, StationManagerDetails stationManagerDetails, Boolean bool, String str3, String str4, String str5, PermitDetails permitDetails, PermitDetails permitDetails2, PermitDetails permitDetails3, PermitDetails permitDetails4, String str6, String str7, String str8, String str9) {
        Intrinsics.checkNotNullParameter(stationCode, "stationCode");
        this.stationCode = stationCode;
        this.address = address;
        this.emailAddress = str;
        this.phoneNumber = str2;
        this.smDetails = stationManagerDetails;
        this.isLocalAuthority = bool;
        this.glnNumber = str3;
        this.waybillNumber = str4;
        this.registrationNumber = str5;
        this.wasteLicensePermit = permitDetails;
        this.registeredWasteCarrierPermit = permitDetails2;
        this.holderOfWasteLicenseOrPermit = permitDetails3;
        this.professionalCollectorTransporterPermit = permitDetails4;
        this.stationContact = str6;
        this.processingOperation = str7;
        this.cap = str8;
        this.stationSiret = str9;
    }

    public /* synthetic */ DeliveryStationDetails(String str, Address address, String str2, String str3, StationManagerDetails stationManagerDetails, Boolean bool, String str4, String str5, String str6, PermitDetails permitDetails, PermitDetails permitDetails2, PermitDetails permitDetails3, PermitDetails permitDetails4, String str7, String str8, String str9, String str10, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : address, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? null : stationManagerDetails, (i2 & 32) != 0 ? null : bool, (i2 & 64) != 0 ? null : str4, (i2 & 128) != 0 ? null : str5, (i2 & 256) != 0 ? null : str6, (i2 & 512) != 0 ? null : permitDetails, (i2 & 1024) != 0 ? null : permitDetails2, (i2 & 2048) != 0 ? null : permitDetails3, (i2 & 4096) != 0 ? null : permitDetails4, (i2 & 8192) != 0 ? null : str7, (i2 & 16384) != 0 ? null : str8, (i2 & 32768) != 0 ? null : str9, (i2 & 65536) != 0 ? null : str10);
    }

    public static /* synthetic */ DeliveryStationDetails copy$default(DeliveryStationDetails deliveryStationDetails, String str, Address address, String str2, String str3, StationManagerDetails stationManagerDetails, Boolean bool, String str4, String str5, String str6, PermitDetails permitDetails, PermitDetails permitDetails2, PermitDetails permitDetails3, PermitDetails permitDetails4, String str7, String str8, String str9, String str10, int i2, Object obj) {
        String str11;
        String str12;
        String str13 = (i2 & 1) != 0 ? deliveryStationDetails.stationCode : str;
        Address address2 = (i2 & 2) != 0 ? deliveryStationDetails.address : address;
        String str14 = (i2 & 4) != 0 ? deliveryStationDetails.emailAddress : str2;
        String str15 = (i2 & 8) != 0 ? deliveryStationDetails.phoneNumber : str3;
        StationManagerDetails stationManagerDetails2 = (i2 & 16) != 0 ? deliveryStationDetails.smDetails : stationManagerDetails;
        Boolean bool2 = (i2 & 32) != 0 ? deliveryStationDetails.isLocalAuthority : bool;
        String str16 = (i2 & 64) != 0 ? deliveryStationDetails.glnNumber : str4;
        String str17 = (i2 & 128) != 0 ? deliveryStationDetails.waybillNumber : str5;
        String str18 = (i2 & 256) != 0 ? deliveryStationDetails.registrationNumber : str6;
        PermitDetails permitDetails5 = (i2 & 512) != 0 ? deliveryStationDetails.wasteLicensePermit : permitDetails;
        PermitDetails permitDetails6 = (i2 & 1024) != 0 ? deliveryStationDetails.registeredWasteCarrierPermit : permitDetails2;
        PermitDetails permitDetails7 = (i2 & 2048) != 0 ? deliveryStationDetails.holderOfWasteLicenseOrPermit : permitDetails3;
        PermitDetails permitDetails8 = (i2 & 4096) != 0 ? deliveryStationDetails.professionalCollectorTransporterPermit : permitDetails4;
        String str19 = (i2 & 8192) != 0 ? deliveryStationDetails.stationContact : str7;
        String str20 = str13;
        String str21 = (i2 & 16384) != 0 ? deliveryStationDetails.processingOperation : str8;
        String str22 = (i2 & 32768) != 0 ? deliveryStationDetails.cap : str9;
        if ((i2 & 65536) != 0) {
            str12 = str22;
            str11 = deliveryStationDetails.stationSiret;
        } else {
            str11 = str10;
            str12 = str22;
        }
        return deliveryStationDetails.copy(str20, address2, str14, str15, stationManagerDetails2, bool2, str16, str17, str18, permitDetails5, permitDetails6, permitDetails7, permitDetails8, str19, str21, str12, str11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStationCode() {
        return this.stationCode;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final PermitDetails getWasteLicensePermit() {
        return this.wasteLicensePermit;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final PermitDetails getRegisteredWasteCarrierPermit() {
        return this.registeredWasteCarrierPermit;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final PermitDetails getHolderOfWasteLicenseOrPermit() {
        return this.holderOfWasteLicenseOrPermit;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final PermitDetails getProfessionalCollectorTransporterPermit() {
        return this.professionalCollectorTransporterPermit;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getStationContact() {
        return this.stationContact;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getProcessingOperation() {
        return this.processingOperation;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getCap() {
        return this.cap;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getStationSiret() {
        return this.stationSiret;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Address getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEmailAddress() {
        return this.emailAddress;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final StationManagerDetails getSmDetails() {
        return this.smDetails;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getIsLocalAuthority() {
        return this.isLocalAuthority;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getGlnNumber() {
        return this.glnNumber;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getWaybillNumber() {
        return this.waybillNumber;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getRegistrationNumber() {
        return this.registrationNumber;
    }

    public final DeliveryStationDetails copy(String stationCode, Address address, String emailAddress, String phoneNumber, StationManagerDetails smDetails, Boolean isLocalAuthority, String glnNumber, String waybillNumber, String registrationNumber, PermitDetails wasteLicensePermit, PermitDetails registeredWasteCarrierPermit, PermitDetails holderOfWasteLicenseOrPermit, PermitDetails professionalCollectorTransporterPermit, String stationContact, String processingOperation, String cap, String stationSiret) {
        Intrinsics.checkNotNullParameter(stationCode, "stationCode");
        return new DeliveryStationDetails(stationCode, address, emailAddress, phoneNumber, smDetails, isLocalAuthority, glnNumber, waybillNumber, registrationNumber, wasteLicensePermit, registeredWasteCarrierPermit, holderOfWasteLicenseOrPermit, professionalCollectorTransporterPermit, stationContact, processingOperation, cap, stationSiret);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeliveryStationDetails)) {
            return false;
        }
        DeliveryStationDetails deliveryStationDetails = (DeliveryStationDetails) other;
        return Intrinsics.areEqual(this.stationCode, deliveryStationDetails.stationCode) && Intrinsics.areEqual(this.address, deliveryStationDetails.address) && Intrinsics.areEqual(this.emailAddress, deliveryStationDetails.emailAddress) && Intrinsics.areEqual(this.phoneNumber, deliveryStationDetails.phoneNumber) && Intrinsics.areEqual(this.smDetails, deliveryStationDetails.smDetails) && Intrinsics.areEqual(this.isLocalAuthority, deliveryStationDetails.isLocalAuthority) && Intrinsics.areEqual(this.glnNumber, deliveryStationDetails.glnNumber) && Intrinsics.areEqual(this.waybillNumber, deliveryStationDetails.waybillNumber) && Intrinsics.areEqual(this.registrationNumber, deliveryStationDetails.registrationNumber) && Intrinsics.areEqual(this.wasteLicensePermit, deliveryStationDetails.wasteLicensePermit) && Intrinsics.areEqual(this.registeredWasteCarrierPermit, deliveryStationDetails.registeredWasteCarrierPermit) && Intrinsics.areEqual(this.holderOfWasteLicenseOrPermit, deliveryStationDetails.holderOfWasteLicenseOrPermit) && Intrinsics.areEqual(this.professionalCollectorTransporterPermit, deliveryStationDetails.professionalCollectorTransporterPermit) && Intrinsics.areEqual(this.stationContact, deliveryStationDetails.stationContact) && Intrinsics.areEqual(this.processingOperation, deliveryStationDetails.processingOperation) && Intrinsics.areEqual(this.cap, deliveryStationDetails.cap) && Intrinsics.areEqual(this.stationSiret, deliveryStationDetails.stationSiret);
    }

    public final Address getAddress() {
        return this.address;
    }

    public final String getCap() {
        return this.cap;
    }

    public final String getEmailAddress() {
        return this.emailAddress;
    }

    public final String getGlnNumber() {
        return this.glnNumber;
    }

    public final PermitDetails getHolderOfWasteLicenseOrPermit() {
        return this.holderOfWasteLicenseOrPermit;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final String getProcessingOperation() {
        return this.processingOperation;
    }

    public final PermitDetails getProfessionalCollectorTransporterPermit() {
        return this.professionalCollectorTransporterPermit;
    }

    public final PermitDetails getRegisteredWasteCarrierPermit() {
        return this.registeredWasteCarrierPermit;
    }

    public final String getRegistrationNumber() {
        return this.registrationNumber;
    }

    public final StationManagerDetails getSmDetails() {
        return this.smDetails;
    }

    public final String getStationCode() {
        return this.stationCode;
    }

    public final String getStationContact() {
        return this.stationContact;
    }

    public final String getStationSiret() {
        return this.stationSiret;
    }

    public final PermitDetails getWasteLicensePermit() {
        return this.wasteLicensePermit;
    }

    public final String getWaybillNumber() {
        return this.waybillNumber;
    }

    public int hashCode() {
        int iHashCode = this.stationCode.hashCode() * 31;
        Address address = this.address;
        int iHashCode2 = (iHashCode + (address == null ? 0 : address.hashCode())) * 31;
        String str = this.emailAddress;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.phoneNumber;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        StationManagerDetails stationManagerDetails = this.smDetails;
        int iHashCode5 = (iHashCode4 + (stationManagerDetails == null ? 0 : stationManagerDetails.hashCode())) * 31;
        Boolean bool = this.isLocalAuthority;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.glnNumber;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.waybillNumber;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.registrationNumber;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        PermitDetails permitDetails = this.wasteLicensePermit;
        int iHashCode10 = (iHashCode9 + (permitDetails == null ? 0 : permitDetails.hashCode())) * 31;
        PermitDetails permitDetails2 = this.registeredWasteCarrierPermit;
        int iHashCode11 = (iHashCode10 + (permitDetails2 == null ? 0 : permitDetails2.hashCode())) * 31;
        PermitDetails permitDetails3 = this.holderOfWasteLicenseOrPermit;
        int iHashCode12 = (iHashCode11 + (permitDetails3 == null ? 0 : permitDetails3.hashCode())) * 31;
        PermitDetails permitDetails4 = this.professionalCollectorTransporterPermit;
        int iHashCode13 = (iHashCode12 + (permitDetails4 == null ? 0 : permitDetails4.hashCode())) * 31;
        String str6 = this.stationContact;
        int iHashCode14 = (iHashCode13 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.processingOperation;
        int iHashCode15 = (iHashCode14 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.cap;
        int iHashCode16 = (iHashCode15 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.stationSiret;
        return iHashCode16 + (str9 != null ? str9.hashCode() : 0);
    }

    public final Boolean isLocalAuthority() {
        return this.isLocalAuthority;
    }

    public String toString() {
        String str = this.stationCode;
        Address address = this.address;
        String str2 = this.emailAddress;
        String str3 = this.phoneNumber;
        StationManagerDetails stationManagerDetails = this.smDetails;
        Boolean bool = this.isLocalAuthority;
        String str4 = this.glnNumber;
        String str5 = this.waybillNumber;
        String str6 = this.registrationNumber;
        PermitDetails permitDetails = this.wasteLicensePermit;
        PermitDetails permitDetails2 = this.registeredWasteCarrierPermit;
        PermitDetails permitDetails3 = this.holderOfWasteLicenseOrPermit;
        PermitDetails permitDetails4 = this.professionalCollectorTransporterPermit;
        String str7 = this.stationContact;
        String str8 = this.processingOperation;
        String str9 = this.cap;
        String str10 = this.stationSiret;
        StringBuilder sb = new StringBuilder("DeliveryStationDetails(stationCode=");
        sb.append(str);
        sb.append(", address=");
        sb.append(address);
        sb.append(", emailAddress=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str2, ", phoneNumber=", str3, ", smDetails=");
        sb.append(stationManagerDetails);
        sb.append(", isLocalAuthority=");
        sb.append(bool);
        sb.append(", glnNumber=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str4, ", waybillNumber=", str5, ", registrationNumber=");
        sb.append(str6);
        sb.append(", wasteLicensePermit=");
        sb.append(permitDetails);
        sb.append(", registeredWasteCarrierPermit=");
        sb.append(permitDetails2);
        sb.append(", holderOfWasteLicenseOrPermit=");
        sb.append(permitDetails3);
        sb.append(", professionalCollectorTransporterPermit=");
        sb.append(permitDetails4);
        sb.append(", stationContact=");
        sb.append(str7);
        sb.append(", processingOperation=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str8, ", cap=", str9, ", stationSiret=");
        return G$$ExternalSyntheticOutline0.m(sb, str10, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
