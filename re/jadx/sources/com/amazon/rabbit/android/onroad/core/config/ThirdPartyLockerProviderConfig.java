package com.amazon.rabbit.android.onroad.core.config;

import kotlin.Metadata;

/* JADX INFO: compiled from: ThirdPartyLockerProviderConfig.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/config/ThirdPartyLockerProviderConfig;", "", "hasProvider", "", "partnerId", "", "getProvider", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ThirdPartyLockerProviderConfig {
    String getProvider(String partnerId);

    boolean hasProvider(String partnerId);
}
