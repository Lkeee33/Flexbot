package com.amazon.rabbit.geostudio.models;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RabbitGeoStudioLaunchMetadata.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010 \u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0016Jn\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\"J\u0014\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010&\u001a\u00020'HÖ\u0081\u0004J\n\u0010(\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0018\u0010\u0016¨\u0006)"}, d2 = {"Lcom/amazon/rabbit/geostudio/models/RabbitGeoStudioAddress;", "", "addressId", "", "displayAddress", "city", "state", "country", "zipcode", "latitude", "", "longitude", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;)V", "getAddressId", "()Ljava/lang/String;", "getDisplayAddress", "getCity", "getState", "getCountry", "getZipcode", "getLatitude", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLongitude", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;)Lcom/amazon/rabbit/geostudio/models/RabbitGeoStudioAddress;", "equals", "", "other", "hashCode", "", "toString", "RabbitGeoStudioIntegrationAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RabbitGeoStudioAddress {
    private final String addressId;
    private final String city;
    private final String country;
    private final String displayAddress;
    private final Double latitude;
    private final Double longitude;
    private final String state;
    private final String zipcode;

    public RabbitGeoStudioAddress() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public RabbitGeoStudioAddress(String str, String str2, String str3, String str4, String str5, String str6, Double d2, Double d3) {
        this.addressId = str;
        this.displayAddress = str2;
        this.city = str3;
        this.state = str4;
        this.country = str5;
        this.zipcode = str6;
        this.latitude = d2;
        this.longitude = d3;
    }

    public /* synthetic */ RabbitGeoStudioAddress(String str, String str2, String str3, String str4, String str5, String str6, Double d2, Double d3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? null : str6, (i2 & 64) != 0 ? null : d2, (i2 & 128) != 0 ? null : d3);
    }

    public static /* synthetic */ RabbitGeoStudioAddress copy$default(RabbitGeoStudioAddress rabbitGeoStudioAddress, String str, String str2, String str3, String str4, String str5, String str6, Double d2, Double d3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = rabbitGeoStudioAddress.addressId;
        }
        if ((i2 & 2) != 0) {
            str2 = rabbitGeoStudioAddress.displayAddress;
        }
        if ((i2 & 4) != 0) {
            str3 = rabbitGeoStudioAddress.city;
        }
        if ((i2 & 8) != 0) {
            str4 = rabbitGeoStudioAddress.state;
        }
        if ((i2 & 16) != 0) {
            str5 = rabbitGeoStudioAddress.country;
        }
        if ((i2 & 32) != 0) {
            str6 = rabbitGeoStudioAddress.zipcode;
        }
        if ((i2 & 64) != 0) {
            d2 = rabbitGeoStudioAddress.latitude;
        }
        if ((i2 & 128) != 0) {
            d3 = rabbitGeoStudioAddress.longitude;
        }
        Double d4 = d2;
        Double d5 = d3;
        String str7 = str5;
        String str8 = str6;
        return rabbitGeoStudioAddress.copy(str, str2, str3, str4, str7, str8, d4, d5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayAddress() {
        return this.displayAddress;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCity() {
        return this.city;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCountry() {
        return this.country;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getZipcode() {
        return this.zipcode;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Double getLongitude() {
        return this.longitude;
    }

    public final RabbitGeoStudioAddress copy(String addressId, String displayAddress, String city, String state, String country, String zipcode, Double latitude, Double longitude) {
        return new RabbitGeoStudioAddress(addressId, displayAddress, city, state, country, zipcode, latitude, longitude);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RabbitGeoStudioAddress)) {
            return false;
        }
        RabbitGeoStudioAddress rabbitGeoStudioAddress = (RabbitGeoStudioAddress) other;
        return Intrinsics.areEqual(this.addressId, rabbitGeoStudioAddress.addressId) && Intrinsics.areEqual(this.displayAddress, rabbitGeoStudioAddress.displayAddress) && Intrinsics.areEqual(this.city, rabbitGeoStudioAddress.city) && Intrinsics.areEqual(this.state, rabbitGeoStudioAddress.state) && Intrinsics.areEqual(this.country, rabbitGeoStudioAddress.country) && Intrinsics.areEqual(this.zipcode, rabbitGeoStudioAddress.zipcode) && Intrinsics.areEqual((Object) this.latitude, (Object) rabbitGeoStudioAddress.latitude) && Intrinsics.areEqual((Object) this.longitude, (Object) rabbitGeoStudioAddress.longitude);
    }

    public final String getAddressId() {
        return this.addressId;
    }

    public final String getCity() {
        return this.city;
    }

    public final String getCountry() {
        return this.country;
    }

    public final String getDisplayAddress() {
        return this.displayAddress;
    }

    public final Double getLatitude() {
        return this.latitude;
    }

    public final Double getLongitude() {
        return this.longitude;
    }

    public final String getState() {
        return this.state;
    }

    public final String getZipcode() {
        return this.zipcode;
    }

    public int hashCode() {
        String str = this.addressId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.displayAddress;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.city;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.state;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.country;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.zipcode;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Double d2 = this.latitude;
        int iHashCode7 = (iHashCode6 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.longitude;
        return iHashCode7 + (d3 != null ? d3.hashCode() : 0);
    }

    public String toString() {
        String str = this.addressId;
        String str2 = this.displayAddress;
        String str3 = this.city;
        String str4 = this.state;
        String str5 = this.country;
        String str6 = this.zipcode;
        Double d2 = this.latitude;
        Double d3 = this.longitude;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("RabbitGeoStudioAddress(addressId=", str, ", displayAddress=", str2, ", city=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", state=", str4, ", country=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", zipcode=", str6, ", latitude=");
        sbM.append(d2);
        sbM.append(", longitude=");
        sbM.append(d3);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
