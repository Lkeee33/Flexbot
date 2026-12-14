package com.amazon.geostudio.sdk.api.geostudiogam.contract;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import okhttp3.Request;

/* JADX INFO: compiled from: GeoStudioGAMRequestManager.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H¦@¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/geostudio/sdk/api/geostudiogam/contract/GeoStudioGAMRequestManager;", "", "executeRequest", "Lkotlin/Result;", "Lcom/amazon/geostudio/sdk/api/geostudiogam/contract/GeoStudioGAMRawResponse;", "request", "Lokhttp3/Request;", "executeRequest-gIAlu-s", "(Lokhttp3/Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface GeoStudioGAMRequestManager {
    /* JADX INFO: renamed from: executeRequest-gIAlu-s, reason: not valid java name */
    Object mo12213executeRequestgIAlus(Request request, Continuation<? super Result<GeoStudioGAMRawResponse>> continuation);
}
