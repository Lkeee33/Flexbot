package com.withpersona.sdk2.inquiry.ui.network;

import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AddressDetailsResponse.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@kotlin.Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/ui/network/LocationData;", "", "ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LocationData {

    @Json(name = "address_business_name")
    public final String addressBusinessName;

    @Json(name = "address_city")
    public final String addressCity;

    @Json(name = "address_country_code")
    public final String addressCountryCode;

    @Json(name = "address_postal_code")
    public final String addressPostalCode;

    @Json(name = "address_street_1")
    public final String addressStreet1;

    @Json(name = "address_street_2")
    public final String addressStreet2;

    @Json(name = "address_subdivision")
    public final String addressSubdivision;
    public final String id;

    public LocationData(String id, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.addressStreet1 = str;
        this.addressStreet2 = str2;
        this.addressCity = str3;
        this.addressSubdivision = str4;
        this.addressPostalCode = str5;
        this.addressCountryCode = str6;
        this.addressBusinessName = str7;
    }

    public /* synthetic */ LocationData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? null : str6, (i2 & 64) != 0 ? null : str7, (i2 & 128) != 0 ? null : str8);
    }
}
