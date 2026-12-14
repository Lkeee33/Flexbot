package com.amazon.lmmaps.poisearch;

import a.G$$ExternalSyntheticOutline0;
import androidx.annotation.Keep;
import androidx.autofill.HintConstants;
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.driversafety.telematics.event.Event$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CdaService.kt */
/* JADX INFO: loaded from: classes25.dex */
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\bK\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0081\b\u0018\u00002\u00020\u0001Bû\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b$\u0010%J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010P\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010.J\u0010\u0010Q\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010.J\u0010\u0010R\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010.J\u0010\u0010S\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010.J\u000b\u0010T\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010U\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010.J\u0010\u0010V\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010.J\u000b\u0010W\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010Z\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010.J\u000b\u0010[\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010e\u001a\u0004\u0018\u00010 HÆ\u0003¢\u0006\u0002\u0010EJ\u0010\u0010f\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010.J\u0010\u0010g\u001a\u0004\u0018\u00010 HÆ\u0003¢\u0006\u0002\u0010EJ\u000b\u0010h\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0082\u0003\u0010i\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010jJ\u0014\u0010k\u001a\u00020l2\b\u0010m\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010n\u001a\u00020 HÖ\u0081\u0004J\n\u0010o\u001a\u00020\u0003HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010'R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010'R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010'R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010'R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010/\u001a\u0004\b-\u0010.R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010/\u001a\u0004\b0\u0010.R\u0015\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010/\u001a\u0004\b1\u0010.R\u0015\u0010\r\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010/\u001a\u0004\b2\u0010.R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010'R\u001a\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010/\u001a\u0004\b4\u0010.R\u001a\u0010\u0010\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010/\u001a\u0004\b5\u0010.R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010'R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u0010'R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010'R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010/\u001a\u0004\b9\u0010.R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010'R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u0010'R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u0010'R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u0010'R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u0010'R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b?\u0010'R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b@\u0010'R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bA\u0010'R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bB\u0010'R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bC\u0010'R\u0015\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\n\n\u0002\u0010F\u001a\u0004\bD\u0010ER\u0015\u0010!\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010/\u001a\u0004\bG\u0010.R\u0015\u0010\"\u001a\u0004\u0018\u00010 ¢\u0006\n\n\u0002\u0010F\u001a\u0004\bH\u0010ER\u0013\u0010#\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bI\u0010'¨\u0006p"}, d2 = {"Lcom/amazon/lmmaps/poisearch/CdaFuelStation;", "", "address1", "", "address2", "amenities", "brandName", "city", "country", "discountPriceCng", "", "discountPriceDiesel", "discountPriceGas", "drivingDistanceInMeters", "hours", "latitude", "longitude", HintConstants.AUTOFILL_HINT_PHONE_NUMBER, HintConstants.AUTOFILL_HINT_POSTAL_CODE, "productTypesAtSite", "retailPriceCng", "retailPriceDiesel", "retailPriceGas", "netGasPrice", "gasPriceDate", "netDieselPrice", "dieselPriceDate", "siteName", "siteNum", "state", "requestUuid", "travelTimeInSeconds", "", "detourDistanceInMeters", "detourTimeInSeconds", "lastUpdatedDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;)V", "getAddress1", "()Ljava/lang/String;", "getAddress2", "getAmenities", "getBrandName", "getCity", "getCountry", "getDiscountPriceCng", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getDiscountPriceDiesel", "getDiscountPriceGas", "getDrivingDistanceInMeters", "getHours", "getLatitude", "getLongitude", "getPhoneNumber", "getPostalCode", "getProductTypesAtSite", "getRetailPriceCng", "getRetailPriceDiesel", "getRetailPriceGas", "getNetGasPrice", "getGasPriceDate", "getNetDieselPrice", "getDieselPriceDate", "getSiteName", "getSiteNum", "getState", "getRequestUuid", "getTravelTimeInSeconds", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDetourDistanceInMeters", "getDetourTimeInSeconds", "getLastUpdatedDate", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;)Lcom/amazon/lmmaps/poisearch/CdaFuelStation;", "equals", "", "other", "hashCode", "toString", "LMMapsPoiSearch-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CdaFuelStation {

    @SerializedName("merchantAddress")
    private final String address1;
    private final String address2;
    private final String amenities;

    @SerializedName("merchantName")
    private final String brandName;

    @SerializedName("merchantCity")
    private final String city;
    private final String country;
    private final Double detourDistanceInMeters;
    private final Integer detourTimeInSeconds;
    private final String dieselPriceDate;
    private final Double discountPriceCng;
    private final Double discountPriceDiesel;
    private final Double discountPriceGas;
    private final Double drivingDistanceInMeters;
    private final String gasPriceDate;
    private final String hours;
    private final String lastUpdatedDate;

    @SerializedName("lat")
    private final Double latitude;

    @SerializedName("lon")
    private final Double longitude;
    private final String netDieselPrice;
    private final String netGasPrice;
    private final String phoneNumber;

    @SerializedName("merchantZip")
    private final String postalCode;
    private final String productTypesAtSite;
    private final String requestUuid;
    private final Double retailPriceCng;

    @SerializedName("retailDieselPrice")
    private final String retailPriceDiesel;

    @SerializedName("retailGasPrice")
    private final String retailPriceGas;
    private final String siteName;
    private final String siteNum;

    @SerializedName("merchantState")
    private final String state;
    private final Integer travelTimeInSeconds;

    public CdaFuelStation() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Integer.MAX_VALUE, null);
    }

    public CdaFuelStation(String str, String str2, String str3, String str4, String str5, String str6, Double d2, Double d3, Double d4, Double d5, String str7, Double d6, Double d7, String str8, String str9, String str10, Double d8, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, Integer num, Double d9, Integer num2, String str21) {
        this.address1 = str;
        this.address2 = str2;
        this.amenities = str3;
        this.brandName = str4;
        this.city = str5;
        this.country = str6;
        this.discountPriceCng = d2;
        this.discountPriceDiesel = d3;
        this.discountPriceGas = d4;
        this.drivingDistanceInMeters = d5;
        this.hours = str7;
        this.latitude = d6;
        this.longitude = d7;
        this.phoneNumber = str8;
        this.postalCode = str9;
        this.productTypesAtSite = str10;
        this.retailPriceCng = d8;
        this.retailPriceDiesel = str11;
        this.retailPriceGas = str12;
        this.netGasPrice = str13;
        this.gasPriceDate = str14;
        this.netDieselPrice = str15;
        this.dieselPriceDate = str16;
        this.siteName = str17;
        this.siteNum = str18;
        this.state = str19;
        this.requestUuid = str20;
        this.travelTimeInSeconds = num;
        this.detourDistanceInMeters = d9;
        this.detourTimeInSeconds = num2;
        this.lastUpdatedDate = str21;
    }

    public /* synthetic */ CdaFuelStation(String str, String str2, String str3, String str4, String str5, String str6, Double d2, Double d3, Double d4, Double d5, String str7, Double d6, Double d7, String str8, String str9, String str10, Double d8, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, Integer num, Double d9, Integer num2, String str21, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? null : str6, (i2 & 64) != 0 ? null : d2, (i2 & 128) != 0 ? null : d3, (i2 & 256) != 0 ? null : d4, (i2 & 512) != 0 ? null : d5, (i2 & 1024) != 0 ? null : str7, (i2 & 2048) != 0 ? null : d6, (i2 & 4096) != 0 ? null : d7, (i2 & 8192) != 0 ? null : str8, (i2 & 16384) != 0 ? null : str9, (i2 & 32768) != 0 ? null : str10, (i2 & 65536) != 0 ? null : d8, (i2 & 131072) != 0 ? null : str11, (i2 & 262144) != 0 ? null : str12, (i2 & 524288) != 0 ? null : str13, (i2 & 1048576) != 0 ? null : str14, (i2 & 2097152) != 0 ? null : str15, (i2 & 4194304) != 0 ? null : str16, (i2 & 8388608) != 0 ? null : str17, (i2 & 16777216) != 0 ? null : str18, (i2 & GroupFlagsKt.HasAuxSlotFlag) != 0 ? null : str19, (i2 & 67108864) != 0 ? null : str20, (i2 & 134217728) != 0 ? null : num, (i2 & 268435456) != 0 ? null : d9, (i2 & 536870912) != 0 ? null : num2, (i2 & 1073741824) != 0 ? null : str21);
    }

    public static /* synthetic */ CdaFuelStation copy$default(CdaFuelStation cdaFuelStation, String str, String str2, String str3, String str4, String str5, String str6, Double d2, Double d3, Double d4, Double d5, String str7, Double d6, Double d7, String str8, String str9, String str10, Double d8, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, Integer num, Double d9, Integer num2, String str21, int i2, Object obj) {
        String str22;
        Integer num3;
        String str23 = (i2 & 1) != 0 ? cdaFuelStation.address1 : str;
        String str24 = (i2 & 2) != 0 ? cdaFuelStation.address2 : str2;
        String str25 = (i2 & 4) != 0 ? cdaFuelStation.amenities : str3;
        String str26 = (i2 & 8) != 0 ? cdaFuelStation.brandName : str4;
        String str27 = (i2 & 16) != 0 ? cdaFuelStation.city : str5;
        String str28 = (i2 & 32) != 0 ? cdaFuelStation.country : str6;
        Double d10 = (i2 & 64) != 0 ? cdaFuelStation.discountPriceCng : d2;
        Double d11 = (i2 & 128) != 0 ? cdaFuelStation.discountPriceDiesel : d3;
        Double d12 = (i2 & 256) != 0 ? cdaFuelStation.discountPriceGas : d4;
        Double d13 = (i2 & 512) != 0 ? cdaFuelStation.drivingDistanceInMeters : d5;
        String str29 = (i2 & 1024) != 0 ? cdaFuelStation.hours : str7;
        Double d14 = (i2 & 2048) != 0 ? cdaFuelStation.latitude : d6;
        Double d15 = (i2 & 4096) != 0 ? cdaFuelStation.longitude : d7;
        String str30 = (i2 & 8192) != 0 ? cdaFuelStation.phoneNumber : str8;
        String str31 = str23;
        String str32 = (i2 & 16384) != 0 ? cdaFuelStation.postalCode : str9;
        String str33 = (i2 & 32768) != 0 ? cdaFuelStation.productTypesAtSite : str10;
        Double d16 = (i2 & 65536) != 0 ? cdaFuelStation.retailPriceCng : d8;
        String str34 = (i2 & 131072) != 0 ? cdaFuelStation.retailPriceDiesel : str11;
        String str35 = (i2 & 262144) != 0 ? cdaFuelStation.retailPriceGas : str12;
        String str36 = (i2 & 524288) != 0 ? cdaFuelStation.netGasPrice : str13;
        String str37 = (i2 & 1048576) != 0 ? cdaFuelStation.gasPriceDate : str14;
        String str38 = (i2 & 2097152) != 0 ? cdaFuelStation.netDieselPrice : str15;
        String str39 = (i2 & 4194304) != 0 ? cdaFuelStation.dieselPriceDate : str16;
        String str40 = (i2 & 8388608) != 0 ? cdaFuelStation.siteName : str17;
        String str41 = (i2 & 16777216) != 0 ? cdaFuelStation.siteNum : str18;
        String str42 = (i2 & GroupFlagsKt.HasAuxSlotFlag) != 0 ? cdaFuelStation.state : str19;
        String str43 = (i2 & 67108864) != 0 ? cdaFuelStation.requestUuid : str20;
        Integer num4 = (i2 & 134217728) != 0 ? cdaFuelStation.travelTimeInSeconds : num;
        Double d17 = (i2 & 268435456) != 0 ? cdaFuelStation.detourDistanceInMeters : d9;
        Integer num5 = (i2 & 536870912) != 0 ? cdaFuelStation.detourTimeInSeconds : num2;
        if ((i2 & 1073741824) != 0) {
            num3 = num5;
            str22 = cdaFuelStation.lastUpdatedDate;
        } else {
            str22 = str21;
            num3 = num5;
        }
        return cdaFuelStation.copy(str31, str24, str25, str26, str27, str28, d10, d11, d12, d13, str29, d14, d15, str30, str32, str33, d16, str34, str35, str36, str37, str38, str39, str40, str41, str42, str43, num4, d17, num3, str22);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAddress1() {
        return this.address1;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Double getDrivingDistanceInMeters() {
        return this.drivingDistanceInMeters;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getHours() {
        return this.hours;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Double getLongitude() {
        return this.longitude;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getPostalCode() {
        return this.postalCode;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getProductTypesAtSite() {
        return this.productTypesAtSite;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Double getRetailPriceCng() {
        return this.retailPriceCng;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getRetailPriceDiesel() {
        return this.retailPriceDiesel;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getRetailPriceGas() {
        return this.retailPriceGas;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAddress2() {
        return this.address2;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getNetGasPrice() {
        return this.netGasPrice;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getGasPriceDate() {
        return this.gasPriceDate;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getNetDieselPrice() {
        return this.netDieselPrice;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getDieselPriceDate() {
        return this.dieselPriceDate;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getSiteName() {
        return this.siteName;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getSiteNum() {
        return this.siteNum;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getRequestUuid() {
        return this.requestUuid;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final Integer getTravelTimeInSeconds() {
        return this.travelTimeInSeconds;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final Double getDetourDistanceInMeters() {
        return this.detourDistanceInMeters;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAmenities() {
        return this.amenities;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final Integer getDetourTimeInSeconds() {
        return this.detourTimeInSeconds;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final String getLastUpdatedDate() {
        return this.lastUpdatedDate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBrandName() {
        return this.brandName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCity() {
        return this.city;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCountry() {
        return this.country;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Double getDiscountPriceCng() {
        return this.discountPriceCng;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Double getDiscountPriceDiesel() {
        return this.discountPriceDiesel;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Double getDiscountPriceGas() {
        return this.discountPriceGas;
    }

    public final CdaFuelStation copy(String address1, String address2, String amenities, String brandName, String city, String country, Double discountPriceCng, Double discountPriceDiesel, Double discountPriceGas, Double drivingDistanceInMeters, String hours, Double latitude, Double longitude, String phoneNumber, String postalCode, String productTypesAtSite, Double retailPriceCng, String retailPriceDiesel, String retailPriceGas, String netGasPrice, String gasPriceDate, String netDieselPrice, String dieselPriceDate, String siteName, String siteNum, String state, String requestUuid, Integer travelTimeInSeconds, Double detourDistanceInMeters, Integer detourTimeInSeconds, String lastUpdatedDate) {
        return new CdaFuelStation(address1, address2, amenities, brandName, city, country, discountPriceCng, discountPriceDiesel, discountPriceGas, drivingDistanceInMeters, hours, latitude, longitude, phoneNumber, postalCode, productTypesAtSite, retailPriceCng, retailPriceDiesel, retailPriceGas, netGasPrice, gasPriceDate, netDieselPrice, dieselPriceDate, siteName, siteNum, state, requestUuid, travelTimeInSeconds, detourDistanceInMeters, detourTimeInSeconds, lastUpdatedDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CdaFuelStation)) {
            return false;
        }
        CdaFuelStation cdaFuelStation = (CdaFuelStation) other;
        return Intrinsics.areEqual(this.address1, cdaFuelStation.address1) && Intrinsics.areEqual(this.address2, cdaFuelStation.address2) && Intrinsics.areEqual(this.amenities, cdaFuelStation.amenities) && Intrinsics.areEqual(this.brandName, cdaFuelStation.brandName) && Intrinsics.areEqual(this.city, cdaFuelStation.city) && Intrinsics.areEqual(this.country, cdaFuelStation.country) && Intrinsics.areEqual((Object) this.discountPriceCng, (Object) cdaFuelStation.discountPriceCng) && Intrinsics.areEqual((Object) this.discountPriceDiesel, (Object) cdaFuelStation.discountPriceDiesel) && Intrinsics.areEqual((Object) this.discountPriceGas, (Object) cdaFuelStation.discountPriceGas) && Intrinsics.areEqual((Object) this.drivingDistanceInMeters, (Object) cdaFuelStation.drivingDistanceInMeters) && Intrinsics.areEqual(this.hours, cdaFuelStation.hours) && Intrinsics.areEqual((Object) this.latitude, (Object) cdaFuelStation.latitude) && Intrinsics.areEqual((Object) this.longitude, (Object) cdaFuelStation.longitude) && Intrinsics.areEqual(this.phoneNumber, cdaFuelStation.phoneNumber) && Intrinsics.areEqual(this.postalCode, cdaFuelStation.postalCode) && Intrinsics.areEqual(this.productTypesAtSite, cdaFuelStation.productTypesAtSite) && Intrinsics.areEqual((Object) this.retailPriceCng, (Object) cdaFuelStation.retailPriceCng) && Intrinsics.areEqual(this.retailPriceDiesel, cdaFuelStation.retailPriceDiesel) && Intrinsics.areEqual(this.retailPriceGas, cdaFuelStation.retailPriceGas) && Intrinsics.areEqual(this.netGasPrice, cdaFuelStation.netGasPrice) && Intrinsics.areEqual(this.gasPriceDate, cdaFuelStation.gasPriceDate) && Intrinsics.areEqual(this.netDieselPrice, cdaFuelStation.netDieselPrice) && Intrinsics.areEqual(this.dieselPriceDate, cdaFuelStation.dieselPriceDate) && Intrinsics.areEqual(this.siteName, cdaFuelStation.siteName) && Intrinsics.areEqual(this.siteNum, cdaFuelStation.siteNum) && Intrinsics.areEqual(this.state, cdaFuelStation.state) && Intrinsics.areEqual(this.requestUuid, cdaFuelStation.requestUuid) && Intrinsics.areEqual(this.travelTimeInSeconds, cdaFuelStation.travelTimeInSeconds) && Intrinsics.areEqual((Object) this.detourDistanceInMeters, (Object) cdaFuelStation.detourDistanceInMeters) && Intrinsics.areEqual(this.detourTimeInSeconds, cdaFuelStation.detourTimeInSeconds) && Intrinsics.areEqual(this.lastUpdatedDate, cdaFuelStation.lastUpdatedDate);
    }

    public final String getAddress1() {
        return this.address1;
    }

    public final String getAddress2() {
        return this.address2;
    }

    public final String getAmenities() {
        return this.amenities;
    }

    public final String getBrandName() {
        return this.brandName;
    }

    public final String getCity() {
        return this.city;
    }

    public final String getCountry() {
        return this.country;
    }

    public final Double getDetourDistanceInMeters() {
        return this.detourDistanceInMeters;
    }

    public final Integer getDetourTimeInSeconds() {
        return this.detourTimeInSeconds;
    }

    public final String getDieselPriceDate() {
        return this.dieselPriceDate;
    }

    public final Double getDiscountPriceCng() {
        return this.discountPriceCng;
    }

    public final Double getDiscountPriceDiesel() {
        return this.discountPriceDiesel;
    }

    public final Double getDiscountPriceGas() {
        return this.discountPriceGas;
    }

    public final Double getDrivingDistanceInMeters() {
        return this.drivingDistanceInMeters;
    }

    public final String getGasPriceDate() {
        return this.gasPriceDate;
    }

    public final String getHours() {
        return this.hours;
    }

    public final String getLastUpdatedDate() {
        return this.lastUpdatedDate;
    }

    public final Double getLatitude() {
        return this.latitude;
    }

    public final Double getLongitude() {
        return this.longitude;
    }

    public final String getNetDieselPrice() {
        return this.netDieselPrice;
    }

    public final String getNetGasPrice() {
        return this.netGasPrice;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final String getPostalCode() {
        return this.postalCode;
    }

    public final String getProductTypesAtSite() {
        return this.productTypesAtSite;
    }

    public final String getRequestUuid() {
        return this.requestUuid;
    }

    public final Double getRetailPriceCng() {
        return this.retailPriceCng;
    }

    public final String getRetailPriceDiesel() {
        return this.retailPriceDiesel;
    }

    public final String getRetailPriceGas() {
        return this.retailPriceGas;
    }

    public final String getSiteName() {
        return this.siteName;
    }

    public final String getSiteNum() {
        return this.siteNum;
    }

    public final String getState() {
        return this.state;
    }

    public final Integer getTravelTimeInSeconds() {
        return this.travelTimeInSeconds;
    }

    public int hashCode() {
        String str = this.address1;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.address2;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.amenities;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.brandName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.city;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.country;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Double d2 = this.discountPriceCng;
        int iHashCode7 = (iHashCode6 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.discountPriceDiesel;
        int iHashCode8 = (iHashCode7 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.discountPriceGas;
        int iHashCode9 = (iHashCode8 + (d4 == null ? 0 : d4.hashCode())) * 31;
        Double d5 = this.drivingDistanceInMeters;
        int iHashCode10 = (iHashCode9 + (d5 == null ? 0 : d5.hashCode())) * 31;
        String str7 = this.hours;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Double d6 = this.latitude;
        int iHashCode12 = (iHashCode11 + (d6 == null ? 0 : d6.hashCode())) * 31;
        Double d7 = this.longitude;
        int iHashCode13 = (iHashCode12 + (d7 == null ? 0 : d7.hashCode())) * 31;
        String str8 = this.phoneNumber;
        int iHashCode14 = (iHashCode13 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.postalCode;
        int iHashCode15 = (iHashCode14 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.productTypesAtSite;
        int iHashCode16 = (iHashCode15 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Double d8 = this.retailPriceCng;
        int iHashCode17 = (iHashCode16 + (d8 == null ? 0 : d8.hashCode())) * 31;
        String str11 = this.retailPriceDiesel;
        int iHashCode18 = (iHashCode17 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.retailPriceGas;
        int iHashCode19 = (iHashCode18 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.netGasPrice;
        int iHashCode20 = (iHashCode19 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.gasPriceDate;
        int iHashCode21 = (iHashCode20 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.netDieselPrice;
        int iHashCode22 = (iHashCode21 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.dieselPriceDate;
        int iHashCode23 = (iHashCode22 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.siteName;
        int iHashCode24 = (iHashCode23 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.siteNum;
        int iHashCode25 = (iHashCode24 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.state;
        int iHashCode26 = (iHashCode25 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.requestUuid;
        int iHashCode27 = (iHashCode26 + (str20 == null ? 0 : str20.hashCode())) * 31;
        Integer num = this.travelTimeInSeconds;
        int iHashCode28 = (iHashCode27 + (num == null ? 0 : num.hashCode())) * 31;
        Double d9 = this.detourDistanceInMeters;
        int iHashCode29 = (iHashCode28 + (d9 == null ? 0 : d9.hashCode())) * 31;
        Integer num2 = this.detourTimeInSeconds;
        int iHashCode30 = (iHashCode29 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str21 = this.lastUpdatedDate;
        return iHashCode30 + (str21 != null ? str21.hashCode() : 0);
    }

    public String toString() {
        String str = this.address1;
        String str2 = this.address2;
        String str3 = this.amenities;
        String str4 = this.brandName;
        String str5 = this.city;
        String str6 = this.country;
        Double d2 = this.discountPriceCng;
        Double d3 = this.discountPriceDiesel;
        Double d4 = this.discountPriceGas;
        Double d5 = this.drivingDistanceInMeters;
        String str7 = this.hours;
        Double d6 = this.latitude;
        Double d7 = this.longitude;
        String str8 = this.phoneNumber;
        String str9 = this.postalCode;
        String str10 = this.productTypesAtSite;
        Double d8 = this.retailPriceCng;
        String str11 = this.retailPriceDiesel;
        String str12 = this.retailPriceGas;
        String str13 = this.netGasPrice;
        String str14 = this.gasPriceDate;
        String str15 = this.netDieselPrice;
        String str16 = this.dieselPriceDate;
        String str17 = this.siteName;
        String str18 = this.siteNum;
        String str19 = this.state;
        String str20 = this.requestUuid;
        Integer num = this.travelTimeInSeconds;
        Double d9 = this.detourDistanceInMeters;
        Integer num2 = this.detourTimeInSeconds;
        String str21 = this.lastUpdatedDate;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("CdaFuelStation(address1=", str, ", address2=", str2, ", amenities=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", brandName=", str4, ", city=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", country=", str6, ", discountPriceCng=");
        Event$$ExternalSyntheticOutline0.m(sbM, d2, ", discountPriceDiesel=", d3, ", discountPriceGas=");
        Event$$ExternalSyntheticOutline0.m(sbM, d4, ", drivingDistanceInMeters=", d5, ", hours=");
        sbM.append(str7);
        sbM.append(", latitude=");
        sbM.append(d6);
        sbM.append(", longitude=");
        sbM.append(d7);
        sbM.append(", phoneNumber=");
        sbM.append(str8);
        sbM.append(", postalCode=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str9, ", productTypesAtSite=", str10, ", retailPriceCng=");
        sbM.append(d8);
        sbM.append(", retailPriceDiesel=");
        sbM.append(str11);
        sbM.append(", retailPriceGas=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str12, ", netGasPrice=", str13, ", gasPriceDate=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str14, ", netDieselPrice=", str15, ", dieselPriceDate=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str16, ", siteName=", str17, ", siteNum=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str18, ", state=", str19, ", requestUuid=");
        FtsTableInfo$$ExternalSyntheticOutline0.m(num, str20, ", travelTimeInSeconds=", ", detourDistanceInMeters=", sbM);
        sbM.append(d9);
        sbM.append(", detourTimeInSeconds=");
        sbM.append(num2);
        sbM.append(", lastUpdatedDate=");
        return G$$ExternalSyntheticOutline0.m(sbM, str21, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
