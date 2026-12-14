package com.withpersona.sdk2.inquiry.internal.network;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Header;

/* JADX INFO: compiled from: RelayService.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/withpersona/sdk2/inquiry/internal/network/RelayService;", "", "getCurrentRelaySession", "Lretrofit2/Response;", "Lcom/withpersona/sdk2/inquiry/internal/network/CurrentRelaySessionResponse;", "relayToken", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "inquiry-internal_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RelayService {
    @GET("/api/internal/relay/v1/current-relay-session")
    Object getCurrentRelaySession(@Header("Authorization") String str, Continuation<? super Response<CurrentRelaySessionResponse>> continuation);
}
