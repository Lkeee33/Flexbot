package com.amazon.lmmaps.poisearch;

import com.amazon.majixplatform.texmex.BaseTexMexInfoProvider;
import kotlin.Metadata;

/* JADX INFO: compiled from: PoiSearchService.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0014\u0010\n\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005R\u0014\u0010\f\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0005R\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0005¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/amazon/lmmaps/poisearch/EnvironmentMetadata;", "", "transporterId", "", "getTransporterId", "()Ljava/lang/String;", "countryCode", "getCountryCode", "marketplaceId", "getMarketplaceId", BaseTexMexInfoProvider.OPERATING_AREA, "getOperatingArea", "routeId", "getRouteId", BaseTexMexInfoProvider.SUB_ROUTE_ID, "getSubRouteId", "LMMapsPoiSearch-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface EnvironmentMetadata {
    String getCountryCode();

    String getMarketplaceId();

    String getOperatingArea();

    String getRouteId();

    String getSubRouteId();

    String getTransporterId();
}
