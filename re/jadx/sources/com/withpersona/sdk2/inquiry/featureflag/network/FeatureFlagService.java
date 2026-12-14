package com.withpersona.sdk2.inquiry.featureflag.network;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Query;

/* JADX INFO: compiled from: FeatureFlagService.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\u000e\b\u0001\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\bH§@¢\u0006\u0002\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/withpersona/sdk2/inquiry/featureflag/network/FeatureFlagService;", "", "getFeatureFlag", "Lretrofit2/Response;", "Lcom/withpersona/sdk2/inquiry/featureflag/network/FeatureFlagResponse;", "sessionToken", "", "gateId", "", "(Ljava/lang/String;[Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "feature-flag_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface FeatureFlagService {
    @GET("/api/internal/verify/v1/feature-flags")
    Object getFeatureFlag(@Header("Authorization") String str, @Query("gates[]") String[] strArr, Continuation<? super Response<FeatureFlagResponse>> continuation);
}
