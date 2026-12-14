package com.amazon.lmmaps.poisearch;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.annotation.Keep;
import androidx.core.app.FrameMetricsAggregator;
import com.amazon.majixplatform.texmex.BaseTexMexInfoProvider;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CdaService.kt */
/* JADX INFO: loaded from: classes25.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0081\b\u0018\u0000 (2\u00020\u0001:\u0001(Bk\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003Jm\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010%\u001a\u00020&HÖ\u0081\u0004J\n\u0010'\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006)"}, d2 = {"Lcom/amazon/lmmaps/poisearch/CdaRequestMetadata;", "", "marketplaceId", "", BaseTexMexInfoProvider.CLIENT_ID, BaseTexMexInfoProvider.CLIENT_VERSION, "countryCode", "deviceId", BaseTexMexInfoProvider.OPERATING_AREA, "routeId", BaseTexMexInfoProvider.SUB_ROUTE_ID, "addressId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMarketplaceId", "()Ljava/lang/String;", "getClientId", "getClientVersion", "getCountryCode", "getDeviceId", "getOperatingArea", "getRouteId", "getSubRouteId", "getAddressId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "LMMapsPoiSearch-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CdaRequestMetadata {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String UNKNOWN = "UNKNOWN";
    private final String addressId;
    private final String clientId;
    private final String clientVersion;
    private final String countryCode;
    private final String deviceId;
    private final String marketplaceId;
    private final String operatingArea;
    private final String routeId;
    private final String subRouteId;

    /* JADX INFO: compiled from: CdaService.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/amazon/lmmaps/poisearch/CdaRequestMetadata$Companion;", "", "<init>", "()V", "UNKNOWN", "", "LMMapsPoiSearch-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public CdaRequestMetadata() {
        this(null, null, null, null, null, null, null, null, null, FrameMetricsAggregator.EVERY_DURATION, null);
    }

    public CdaRequestMetadata(String str, String clientId, String clientVersion, String countryCode, String deviceId, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(clientVersion, "clientVersion");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        this.marketplaceId = str;
        this.clientId = clientId;
        this.clientVersion = clientVersion;
        this.countryCode = countryCode;
        this.deviceId = deviceId;
        this.operatingArea = str2;
        this.routeId = str3;
        this.subRouteId = str4;
        this.addressId = str5;
    }

    public /* synthetic */ CdaRequestMetadata(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "UNKNOWN" : str, (i2 & 2) != 0 ? "UNKNOWN" : str2, (i2 & 4) != 0 ? "UNKNOWN" : str3, (i2 & 8) != 0 ? "UNKNOWN" : str4, (i2 & 16) != 0 ? "UNKNOWN" : str5, (i2 & 32) != 0 ? "UNKNOWN" : str6, (i2 & 64) != 0 ? "UNKNOWN" : str7, (i2 & 128) != 0 ? "UNKNOWN" : str8, (i2 & 256) != 0 ? "UNKNOWN" : str9);
    }

    public static /* synthetic */ CdaRequestMetadata copy$default(CdaRequestMetadata cdaRequestMetadata, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = cdaRequestMetadata.marketplaceId;
        }
        if ((i2 & 2) != 0) {
            str2 = cdaRequestMetadata.clientId;
        }
        if ((i2 & 4) != 0) {
            str3 = cdaRequestMetadata.clientVersion;
        }
        if ((i2 & 8) != 0) {
            str4 = cdaRequestMetadata.countryCode;
        }
        if ((i2 & 16) != 0) {
            str5 = cdaRequestMetadata.deviceId;
        }
        if ((i2 & 32) != 0) {
            str6 = cdaRequestMetadata.operatingArea;
        }
        if ((i2 & 64) != 0) {
            str7 = cdaRequestMetadata.routeId;
        }
        if ((i2 & 128) != 0) {
            str8 = cdaRequestMetadata.subRouteId;
        }
        if ((i2 & 256) != 0) {
            str9 = cdaRequestMetadata.addressId;
        }
        String str10 = str8;
        String str11 = str9;
        String str12 = str6;
        String str13 = str7;
        String str14 = str5;
        String str15 = str3;
        return cdaRequestMetadata.copy(str, str2, str15, str4, str14, str12, str13, str10, str11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMarketplaceId() {
        return this.marketplaceId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getClientVersion() {
        return this.clientVersion;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getOperatingArea() {
        return this.operatingArea;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getRouteId() {
        return this.routeId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSubRouteId() {
        return this.subRouteId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    public final CdaRequestMetadata copy(String marketplaceId, String clientId, String clientVersion, String countryCode, String deviceId, String operatingArea, String routeId, String subRouteId, String addressId) {
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(clientVersion, "clientVersion");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        return new CdaRequestMetadata(marketplaceId, clientId, clientVersion, countryCode, deviceId, operatingArea, routeId, subRouteId, addressId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CdaRequestMetadata)) {
            return false;
        }
        CdaRequestMetadata cdaRequestMetadata = (CdaRequestMetadata) other;
        return Intrinsics.areEqual(this.marketplaceId, cdaRequestMetadata.marketplaceId) && Intrinsics.areEqual(this.clientId, cdaRequestMetadata.clientId) && Intrinsics.areEqual(this.clientVersion, cdaRequestMetadata.clientVersion) && Intrinsics.areEqual(this.countryCode, cdaRequestMetadata.countryCode) && Intrinsics.areEqual(this.deviceId, cdaRequestMetadata.deviceId) && Intrinsics.areEqual(this.operatingArea, cdaRequestMetadata.operatingArea) && Intrinsics.areEqual(this.routeId, cdaRequestMetadata.routeId) && Intrinsics.areEqual(this.subRouteId, cdaRequestMetadata.subRouteId) && Intrinsics.areEqual(this.addressId, cdaRequestMetadata.addressId);
    }

    public final String getAddressId() {
        return this.addressId;
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final String getClientVersion() {
        return this.clientVersion;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getMarketplaceId() {
        return this.marketplaceId;
    }

    public final String getOperatingArea() {
        return this.operatingArea;
    }

    public final String getRouteId() {
        return this.routeId;
    }

    public final String getSubRouteId() {
        return this.subRouteId;
    }

    public int hashCode() {
        String str = this.marketplaceId;
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((str == null ? 0 : str.hashCode()) * 31, 31, this.clientId), 31, this.clientVersion), 31, this.countryCode), 31, this.deviceId);
        String str2 = this.operatingArea;
        int iHashCode = (iM + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.routeId;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.subRouteId;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.addressId;
        return iHashCode3 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        String str = this.marketplaceId;
        String str2 = this.clientId;
        String str3 = this.clientVersion;
        String str4 = this.countryCode;
        String str5 = this.deviceId;
        String str6 = this.operatingArea;
        String str7 = this.routeId;
        String str8 = this.subRouteId;
        String str9 = this.addressId;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("CdaRequestMetadata(marketplaceId=", str, ", clientId=", str2, ", clientVersion=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", countryCode=", str4, ", deviceId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", operatingArea=", str6, ", routeId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str7, ", subRouteId=", str8, ", addressId=");
        return G$$ExternalSyntheticOutline0.m(sbM, str9, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
