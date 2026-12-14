package com.amazon.rabbit.android.pioneer.internal.ota;

import com.amazon.rabbit.android.pioneer.api.AssetBundleSnapshot;
import com.amazon.rabbit.android.pioneer.api.CachedBundle;
import com.facebook.common.util.UriUtil;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: OtaRefresher.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/pioneer/internal/ota/OtaRefresher;", "", "refresh", "Lcom/amazon/rabbit/android/pioneer/internal/ota/OtaResult;", "cached", "Lcom/amazon/rabbit/android/pioneer/api/CachedBundle;", UriUtil.LOCAL_ASSET_SCHEME, "Lcom/amazon/rabbit/android/pioneer/api/AssetBundleSnapshot;", "(Lcom/amazon/rabbit/android/pioneer/api/CachedBundle;Lcom/amazon/rabbit/android/pioneer/api/AssetBundleSnapshot;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface OtaRefresher {
    Object refresh(CachedBundle cachedBundle, AssetBundleSnapshot assetBundleSnapshot, Continuation<? super OtaResult> continuation);
}
