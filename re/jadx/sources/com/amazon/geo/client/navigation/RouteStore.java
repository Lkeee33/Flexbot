package com.amazon.geo.client.navigation;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes24.dex */
public abstract class RouteStore {
    public abstract ArrayList<StoredRoute> getPreviousRoutes();

    public abstract StoredRoute getRouteForAddressId(String str);

    public abstract void storeAddress(String str, String str2, double d2, double d3);
}
