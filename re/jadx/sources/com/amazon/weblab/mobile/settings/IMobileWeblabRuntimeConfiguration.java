package com.amazon.weblab.mobile.settings;

/* JADX INFO: loaded from: classes18.dex */
public interface IMobileWeblabRuntimeConfiguration {
    MobileWeblabCachePolicyType getCachePolicy();

    String getDirectory();

    MobileWeblabServiceEndpoint getEndpoint();

    int getMaxDegreeOfParallelism();

    int getNetworkRetries();

    Interval getTtl();

    boolean isCleanUpAtInitEnabled();

    boolean isDeferRustCoreEnabled();

    boolean isLoadCacheAtInitEnabled();

    boolean isUpdateAtInitEnabled();
}
