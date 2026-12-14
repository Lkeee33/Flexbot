package com.withpersona.sdk2.inquiry.webrtc.networking;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* JADX INFO: compiled from: WebRtcService.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0006H§@¢\u0006\u0002\u0010\u0007J\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\b\b\u0001\u0010\n\u001a\u00020\u000bH§@¢\u0006\u0002\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/withpersona/sdk2/inquiry/webrtc/networking/WebRtcService;", "", "requestServerConfig", "Lretrofit2/Response;", "Lcom/withpersona/sdk2/inquiry/webrtc/networking/AuthorizeWebRtcResponse;", "jwt", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "connect", "Lcom/withpersona/sdk2/inquiry/webrtc/networking/ConnectWebRtcResponse;", "request", "Lcom/withpersona/sdk2/inquiry/webrtc/networking/WebRtcSessionDescription;", "(Lcom/withpersona/sdk2/inquiry/webrtc/networking/WebRtcSessionDescription;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "webrtc_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface WebRtcService {
    @POST("/connect")
    Object connect(@Body WebRtcSessionDescription webRtcSessionDescription, Continuation<? super Response<ConnectWebRtcResponse>> continuation);

    @GET("/server-config")
    Object requestServerConfig(@Query("jwt") String str, Continuation<? super Response<AuthorizeWebRtcResponse>> continuation);
}
