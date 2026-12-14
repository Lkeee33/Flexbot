package com.amazon.geo.routingv2.interfaces;

import com.amazon.geo.client.navigation.ApiDataSource;
import com.amazon.geo.client.navigation.OfflineRegionMatch;
import com.amazon.geo.client.navigation.RouteRequest;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: compiled from: IDirectorListener.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&JD\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u001a\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H&¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/amazon/geo/routingv2/interfaces/IDirectorListener;", "", "onNavigationPostArrived", "", "onUnguidedRoutesFetchedForErrors", "routeSource", "Lcom/amazon/geo/client/navigation/ApiDataSource;", "routeRequest", "Lcom/amazon/geo/client/navigation/RouteRequest;", "offlineMatches", "Ljava/util/ArrayList;", "Lcom/amazon/geo/client/navigation/OfflineRegionMatch;", "Lkotlin/collections/ArrayList;", "errorCode", "", "s", "", "GranTorino_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IDirectorListener {
    void onNavigationPostArrived();

    void onUnguidedRoutesFetchedForErrors(ApiDataSource routeSource, RouteRequest routeRequest, ArrayList<OfflineRegionMatch> offlineMatches, int errorCode, String s2);
}
