package com.amazon.geo.client.navigation;

/* JADX INFO: loaded from: classes24.dex */
public abstract class RegionManager {
    public abstract void listDownloadedRegions(RegionManagerCallbacks regionManagerCallbacks);

    public abstract OfflineRegionListResult listDownloadedRegionsSync();
}
