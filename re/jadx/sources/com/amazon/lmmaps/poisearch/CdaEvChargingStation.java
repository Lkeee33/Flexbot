package com.amazon.lmmaps.poisearch;

import a.G$$ExternalSyntheticOutline0;
import androidx.annotation.Keep;
import androidx.autofill.HintConstants;
import androidx.constraintlayout.core.parser.CLElement$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.android.datatransport.runtime.TransportImpl$$ExternalSyntheticLambda0;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CdaService.kt */
/* JADX INFO: loaded from: classes25.dex */
@Keep
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\bD\b\u0081\b\u0018\u00002\u00020\u0001B¿\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\f\u0012\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\n\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b!\u0010\"J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010H\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010)J\u0011\u0010I\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nHÆ\u0003J\u0010\u0010J\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010.J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010M\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010.J\u0010\u0010N\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010.J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010T\u001a\u0004\u0018\u00010\u0017HÆ\u0003¢\u0006\u0002\u0010:J\u000b\u0010U\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010V\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010)J\u0010\u0010W\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010.J\u0010\u0010X\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010)J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010Z\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010.J\u0011\u0010[\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\nHÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0003HÆ\u0003JÆ\u0002\u0010]\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\n2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010^J\u0014\u0010_\u001a\u00020\u00172\b\u0010`\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010a\u001a\u00020\bHÖ\u0081\u0004J\n\u0010b\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010$R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010$R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010*\u001a\u0004\b(\u0010)R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010/\u001a\u0004\b-\u0010.R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010$R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010$R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010/\u001a\u0004\b2\u0010.R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010/\u001a\u0004\b3\u0010.R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010$R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010$R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010$R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010$R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010$R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\n\n\u0002\u0010;\u001a\u0004\b9\u0010:R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u0010$R\u0015\u0010\u0019\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010*\u001a\u0004\b=\u0010)R\u0015\u0010\u001a\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010/\u001a\u0004\b>\u0010.R\u0015\u0010\u001b\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010*\u001a\u0004\b?\u0010)R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b@\u0010$R\u0015\u0010\u001d\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010/\u001a\u0004\bA\u0010.R\u0019\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\bB\u0010,R\u0013\u0010 \u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bC\u0010$¨\u0006c"}, d2 = {"Lcom/amazon/lmmaps/poisearch/CdaEvChargingStation;", "", "stationId", "", "requestUuid", "stationName", "network", "connectorsTotal", "", "connectorTypes", "", "maxChargeSpeedKw", "", "powerType", "speedType", "lat", "lon", HintConstants.AUTOFILL_HINT_POSTAL_ADDRESS_STREET_ADDRESS, "city", "state", HintConstants.AUTOFILL_HINT_POSTAL_CODE, "countryCode", "twentyFourSeven", "", "timeZone", "travelTimeInSeconds", "drivingDistanceInMeters", "availableChargers", "priceNow", "recommendationScore", "chargers", "Lcom/amazon/lmmaps/poisearch/CdaEvCharger;", "lastUpdatedAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Double;Ljava/util/List;Ljava/lang/String;)V", "getStationId", "()Ljava/lang/String;", "getRequestUuid", "getStationName", "getNetwork", "getConnectorsTotal", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getConnectorTypes", "()Ljava/util/List;", "getMaxChargeSpeedKw", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getPowerType", "getSpeedType", "getLat", "getLon", "getStreetAddress", "getCity", "getState", "getPostalCode", "getCountryCode", "getTwentyFourSeven", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getTimeZone", "getTravelTimeInSeconds", "getDrivingDistanceInMeters", "getAvailableChargers", "getPriceNow", "getRecommendationScore", "getChargers", "getLastUpdatedAt", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Double;Ljava/util/List;Ljava/lang/String;)Lcom/amazon/lmmaps/poisearch/CdaEvChargingStation;", "equals", "other", "hashCode", "toString", "LMMapsPoiSearch-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CdaEvChargingStation {
    private final Integer availableChargers;
    private final List<CdaEvCharger> chargers;
    private final String city;
    private final List<String> connectorTypes;
    private final Integer connectorsTotal;
    private final String countryCode;
    private final Double drivingDistanceInMeters;
    private final String lastUpdatedAt;
    private final Double lat;
    private final Double lon;
    private final Double maxChargeSpeedKw;
    private final String network;
    private final String postalCode;
    private final String powerType;
    private final String priceNow;
    private final Double recommendationScore;
    private final String requestUuid;
    private final String speedType;
    private final String state;
    private final String stationId;
    private final String stationName;
    private final String streetAddress;
    private final String timeZone;
    private final Integer travelTimeInSeconds;
    private final Boolean twentyFourSeven;

    public CdaEvChargingStation() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 33554431, null);
    }

    public CdaEvChargingStation(String str, String str2, String str3, String str4, Integer num, List<String> list, Double d2, String str5, String str6, Double d3, Double d4, String str7, String str8, String str9, String str10, String str11, Boolean bool, String str12, Integer num2, Double d5, Integer num3, String str13, Double d6, List<CdaEvCharger> list2, String str14) {
        this.stationId = str;
        this.requestUuid = str2;
        this.stationName = str3;
        this.network = str4;
        this.connectorsTotal = num;
        this.connectorTypes = list;
        this.maxChargeSpeedKw = d2;
        this.powerType = str5;
        this.speedType = str6;
        this.lat = d3;
        this.lon = d4;
        this.streetAddress = str7;
        this.city = str8;
        this.state = str9;
        this.postalCode = str10;
        this.countryCode = str11;
        this.twentyFourSeven = bool;
        this.timeZone = str12;
        this.travelTimeInSeconds = num2;
        this.drivingDistanceInMeters = d5;
        this.availableChargers = num3;
        this.priceNow = str13;
        this.recommendationScore = d6;
        this.chargers = list2;
        this.lastUpdatedAt = str14;
    }

    public /* synthetic */ CdaEvChargingStation(String str, String str2, String str3, String str4, Integer num, List list, Double d2, String str5, String str6, Double d3, Double d4, String str7, String str8, String str9, String str10, String str11, Boolean bool, String str12, Integer num2, Double d5, Integer num3, String str13, Double d6, List list2, String str14, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : num, (i2 & 32) != 0 ? null : list, (i2 & 64) != 0 ? null : d2, (i2 & 128) != 0 ? null : str5, (i2 & 256) != 0 ? null : str6, (i2 & 512) != 0 ? null : d3, (i2 & 1024) != 0 ? null : d4, (i2 & 2048) != 0 ? null : str7, (i2 & 4096) != 0 ? null : str8, (i2 & 8192) != 0 ? null : str9, (i2 & 16384) != 0 ? null : str10, (i2 & 32768) != 0 ? null : str11, (i2 & 65536) != 0 ? null : bool, (i2 & 131072) != 0 ? null : str12, (i2 & 262144) != 0 ? null : num2, (i2 & 524288) != 0 ? null : d5, (i2 & 1048576) != 0 ? null : num3, (i2 & 2097152) != 0 ? null : str13, (i2 & 4194304) != 0 ? null : d6, (i2 & 8388608) != 0 ? null : list2, (i2 & 16777216) != 0 ? null : str14);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CdaEvChargingStation copy$default(CdaEvChargingStation cdaEvChargingStation, String str, String str2, String str3, String str4, Integer num, List list, Double d2, String str5, String str6, Double d3, Double d4, String str7, String str8, String str9, String str10, String str11, Boolean bool, String str12, Integer num2, Double d5, Integer num3, String str13, Double d6, List list2, String str14, int i2, Object obj) {
        String str15;
        List list3;
        String str16 = (i2 & 1) != 0 ? cdaEvChargingStation.stationId : str;
        String str17 = (i2 & 2) != 0 ? cdaEvChargingStation.requestUuid : str2;
        String str18 = (i2 & 4) != 0 ? cdaEvChargingStation.stationName : str3;
        String str19 = (i2 & 8) != 0 ? cdaEvChargingStation.network : str4;
        Integer num4 = (i2 & 16) != 0 ? cdaEvChargingStation.connectorsTotal : num;
        List list4 = (i2 & 32) != 0 ? cdaEvChargingStation.connectorTypes : list;
        Double d7 = (i2 & 64) != 0 ? cdaEvChargingStation.maxChargeSpeedKw : d2;
        String str20 = (i2 & 128) != 0 ? cdaEvChargingStation.powerType : str5;
        String str21 = (i2 & 256) != 0 ? cdaEvChargingStation.speedType : str6;
        Double d8 = (i2 & 512) != 0 ? cdaEvChargingStation.lat : d3;
        Double d9 = (i2 & 1024) != 0 ? cdaEvChargingStation.lon : d4;
        String str22 = (i2 & 2048) != 0 ? cdaEvChargingStation.streetAddress : str7;
        String str23 = (i2 & 4096) != 0 ? cdaEvChargingStation.city : str8;
        String str24 = (i2 & 8192) != 0 ? cdaEvChargingStation.state : str9;
        String str25 = str16;
        String str26 = (i2 & 16384) != 0 ? cdaEvChargingStation.postalCode : str10;
        String str27 = (i2 & 32768) != 0 ? cdaEvChargingStation.countryCode : str11;
        Boolean bool2 = (i2 & 65536) != 0 ? cdaEvChargingStation.twentyFourSeven : bool;
        String str28 = (i2 & 131072) != 0 ? cdaEvChargingStation.timeZone : str12;
        Integer num5 = (i2 & 262144) != 0 ? cdaEvChargingStation.travelTimeInSeconds : num2;
        Double d10 = (i2 & 524288) != 0 ? cdaEvChargingStation.drivingDistanceInMeters : d5;
        Integer num6 = (i2 & 1048576) != 0 ? cdaEvChargingStation.availableChargers : num3;
        String str29 = (i2 & 2097152) != 0 ? cdaEvChargingStation.priceNow : str13;
        Double d11 = (i2 & 4194304) != 0 ? cdaEvChargingStation.recommendationScore : d6;
        List list5 = (i2 & 8388608) != 0 ? cdaEvChargingStation.chargers : list2;
        if ((i2 & 16777216) != 0) {
            list3 = list5;
            str15 = cdaEvChargingStation.lastUpdatedAt;
        } else {
            str15 = str14;
            list3 = list5;
        }
        return cdaEvChargingStation.copy(str25, str17, str18, str19, num4, list4, d7, str20, str21, d8, d9, str22, str23, str24, str26, str27, bool2, str28, num5, d10, num6, str29, d11, list3, str15);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStationId() {
        return this.stationId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Double getLat() {
        return this.lat;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Double getLon() {
        return this.lon;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getStreetAddress() {
        return this.streetAddress;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getCity() {
        return this.city;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getPostalCode() {
        return this.postalCode;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Boolean getTwentyFourSeven() {
        return this.twentyFourSeven;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getTimeZone() {
        return this.timeZone;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Integer getTravelTimeInSeconds() {
        return this.travelTimeInSeconds;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRequestUuid() {
        return this.requestUuid;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final Double getDrivingDistanceInMeters() {
        return this.drivingDistanceInMeters;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final Integer getAvailableChargers() {
        return this.availableChargers;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getPriceNow() {
        return this.priceNow;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final Double getRecommendationScore() {
        return this.recommendationScore;
    }

    public final List<CdaEvCharger> component24() {
        return this.chargers;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getLastUpdatedAt() {
        return this.lastUpdatedAt;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStationName() {
        return this.stationName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNetwork() {
        return this.network;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getConnectorsTotal() {
        return this.connectorsTotal;
    }

    public final List<String> component6() {
        return this.connectorTypes;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Double getMaxChargeSpeedKw() {
        return this.maxChargeSpeedKw;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPowerType() {
        return this.powerType;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSpeedType() {
        return this.speedType;
    }

    public final CdaEvChargingStation copy(String stationId, String requestUuid, String stationName, String network, Integer connectorsTotal, List<String> connectorTypes, Double maxChargeSpeedKw, String powerType, String speedType, Double lat, Double lon, String streetAddress, String city, String state, String postalCode, String countryCode, Boolean twentyFourSeven, String timeZone, Integer travelTimeInSeconds, Double drivingDistanceInMeters, Integer availableChargers, String priceNow, Double recommendationScore, List<CdaEvCharger> chargers, String lastUpdatedAt) {
        return new CdaEvChargingStation(stationId, requestUuid, stationName, network, connectorsTotal, connectorTypes, maxChargeSpeedKw, powerType, speedType, lat, lon, streetAddress, city, state, postalCode, countryCode, twentyFourSeven, timeZone, travelTimeInSeconds, drivingDistanceInMeters, availableChargers, priceNow, recommendationScore, chargers, lastUpdatedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CdaEvChargingStation)) {
            return false;
        }
        CdaEvChargingStation cdaEvChargingStation = (CdaEvChargingStation) other;
        return Intrinsics.areEqual(this.stationId, cdaEvChargingStation.stationId) && Intrinsics.areEqual(this.requestUuid, cdaEvChargingStation.requestUuid) && Intrinsics.areEqual(this.stationName, cdaEvChargingStation.stationName) && Intrinsics.areEqual(this.network, cdaEvChargingStation.network) && Intrinsics.areEqual(this.connectorsTotal, cdaEvChargingStation.connectorsTotal) && Intrinsics.areEqual(this.connectorTypes, cdaEvChargingStation.connectorTypes) && Intrinsics.areEqual((Object) this.maxChargeSpeedKw, (Object) cdaEvChargingStation.maxChargeSpeedKw) && Intrinsics.areEqual(this.powerType, cdaEvChargingStation.powerType) && Intrinsics.areEqual(this.speedType, cdaEvChargingStation.speedType) && Intrinsics.areEqual((Object) this.lat, (Object) cdaEvChargingStation.lat) && Intrinsics.areEqual((Object) this.lon, (Object) cdaEvChargingStation.lon) && Intrinsics.areEqual(this.streetAddress, cdaEvChargingStation.streetAddress) && Intrinsics.areEqual(this.city, cdaEvChargingStation.city) && Intrinsics.areEqual(this.state, cdaEvChargingStation.state) && Intrinsics.areEqual(this.postalCode, cdaEvChargingStation.postalCode) && Intrinsics.areEqual(this.countryCode, cdaEvChargingStation.countryCode) && Intrinsics.areEqual(this.twentyFourSeven, cdaEvChargingStation.twentyFourSeven) && Intrinsics.areEqual(this.timeZone, cdaEvChargingStation.timeZone) && Intrinsics.areEqual(this.travelTimeInSeconds, cdaEvChargingStation.travelTimeInSeconds) && Intrinsics.areEqual((Object) this.drivingDistanceInMeters, (Object) cdaEvChargingStation.drivingDistanceInMeters) && Intrinsics.areEqual(this.availableChargers, cdaEvChargingStation.availableChargers) && Intrinsics.areEqual(this.priceNow, cdaEvChargingStation.priceNow) && Intrinsics.areEqual((Object) this.recommendationScore, (Object) cdaEvChargingStation.recommendationScore) && Intrinsics.areEqual(this.chargers, cdaEvChargingStation.chargers) && Intrinsics.areEqual(this.lastUpdatedAt, cdaEvChargingStation.lastUpdatedAt);
    }

    public final Integer getAvailableChargers() {
        return this.availableChargers;
    }

    public final List<CdaEvCharger> getChargers() {
        return this.chargers;
    }

    public final String getCity() {
        return this.city;
    }

    public final List<String> getConnectorTypes() {
        return this.connectorTypes;
    }

    public final Integer getConnectorsTotal() {
        return this.connectorsTotal;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final Double getDrivingDistanceInMeters() {
        return this.drivingDistanceInMeters;
    }

    public final String getLastUpdatedAt() {
        return this.lastUpdatedAt;
    }

    public final Double getLat() {
        return this.lat;
    }

    public final Double getLon() {
        return this.lon;
    }

    public final Double getMaxChargeSpeedKw() {
        return this.maxChargeSpeedKw;
    }

    public final String getNetwork() {
        return this.network;
    }

    public final String getPostalCode() {
        return this.postalCode;
    }

    public final String getPowerType() {
        return this.powerType;
    }

    public final String getPriceNow() {
        return this.priceNow;
    }

    public final Double getRecommendationScore() {
        return this.recommendationScore;
    }

    public final String getRequestUuid() {
        return this.requestUuid;
    }

    public final String getSpeedType() {
        return this.speedType;
    }

    public final String getState() {
        return this.state;
    }

    public final String getStationId() {
        return this.stationId;
    }

    public final String getStationName() {
        return this.stationName;
    }

    public final String getStreetAddress() {
        return this.streetAddress;
    }

    public final String getTimeZone() {
        return this.timeZone;
    }

    public final Integer getTravelTimeInSeconds() {
        return this.travelTimeInSeconds;
    }

    public final Boolean getTwentyFourSeven() {
        return this.twentyFourSeven;
    }

    public int hashCode() {
        String str = this.stationId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.requestUuid;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.stationName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.network;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.connectorsTotal;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        List<String> list = this.connectorTypes;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        Double d2 = this.maxChargeSpeedKw;
        int iHashCode7 = (iHashCode6 + (d2 == null ? 0 : d2.hashCode())) * 31;
        String str5 = this.powerType;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.speedType;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Double d3 = this.lat;
        int iHashCode10 = (iHashCode9 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.lon;
        int iHashCode11 = (iHashCode10 + (d4 == null ? 0 : d4.hashCode())) * 31;
        String str7 = this.streetAddress;
        int iHashCode12 = (iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.city;
        int iHashCode13 = (iHashCode12 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.state;
        int iHashCode14 = (iHashCode13 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.postalCode;
        int iHashCode15 = (iHashCode14 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.countryCode;
        int iHashCode16 = (iHashCode15 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Boolean bool = this.twentyFourSeven;
        int iHashCode17 = (iHashCode16 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str12 = this.timeZone;
        int iHashCode18 = (iHashCode17 + (str12 == null ? 0 : str12.hashCode())) * 31;
        Integer num2 = this.travelTimeInSeconds;
        int iHashCode19 = (iHashCode18 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Double d5 = this.drivingDistanceInMeters;
        int iHashCode20 = (iHashCode19 + (d5 == null ? 0 : d5.hashCode())) * 31;
        Integer num3 = this.availableChargers;
        int iHashCode21 = (iHashCode20 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str13 = this.priceNow;
        int iHashCode22 = (iHashCode21 + (str13 == null ? 0 : str13.hashCode())) * 31;
        Double d6 = this.recommendationScore;
        int iHashCode23 = (iHashCode22 + (d6 == null ? 0 : d6.hashCode())) * 31;
        List<CdaEvCharger> list2 = this.chargers;
        int iHashCode24 = (iHashCode23 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str14 = this.lastUpdatedAt;
        return iHashCode24 + (str14 != null ? str14.hashCode() : 0);
    }

    public String toString() {
        String str = this.stationId;
        String str2 = this.requestUuid;
        String str3 = this.stationName;
        String str4 = this.network;
        Integer num = this.connectorsTotal;
        List<String> list = this.connectorTypes;
        Double d2 = this.maxChargeSpeedKw;
        String str5 = this.powerType;
        String str6 = this.speedType;
        Double d3 = this.lat;
        Double d4 = this.lon;
        String str7 = this.streetAddress;
        String str8 = this.city;
        String str9 = this.state;
        String str10 = this.postalCode;
        String str11 = this.countryCode;
        Boolean bool = this.twentyFourSeven;
        String str12 = this.timeZone;
        Integer num2 = this.travelTimeInSeconds;
        Double d5 = this.drivingDistanceInMeters;
        Integer num3 = this.availableChargers;
        String str13 = this.priceNow;
        Double d6 = this.recommendationScore;
        List<CdaEvCharger> list2 = this.chargers;
        String str14 = this.lastUpdatedAt;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("CdaEvChargingStation(stationId=", str, ", requestUuid=", str2, ", stationName=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", network=", str4, ", connectorsTotal=");
        sbM.append(num);
        sbM.append(", connectorTypes=");
        sbM.append(list);
        sbM.append(", maxChargeSpeedKw=");
        sbM.append(d2);
        sbM.append(", powerType=");
        sbM.append(str5);
        sbM.append(", speedType=");
        sbM.append(str6);
        sbM.append(", lat=");
        sbM.append(d3);
        sbM.append(", lon=");
        sbM.append(d4);
        sbM.append(", streetAddress=");
        sbM.append(str7);
        sbM.append(", city=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str8, ", state=", str9, ", postalCode=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str10, ", countryCode=", str11, ", twentyFourSeven=");
        CLElement$$ExternalSyntheticOutline0.m(bool, ", timeZone=", str12, ", travelTimeInSeconds=", sbM);
        sbM.append(num2);
        sbM.append(", drivingDistanceInMeters=");
        sbM.append(d5);
        sbM.append(", availableChargers=");
        TransportImpl$$ExternalSyntheticLambda0.m(num3, ", priceNow=", str13, ", recommendationScore=", sbM);
        sbM.append(d6);
        sbM.append(", chargers=");
        sbM.append(list2);
        sbM.append(", lastUpdatedAt=");
        return G$$ExternalSyntheticOutline0.m(sbM, str14, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
