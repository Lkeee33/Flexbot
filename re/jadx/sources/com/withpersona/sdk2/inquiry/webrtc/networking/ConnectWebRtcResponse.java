package com.withpersona.sdk2.inquiry.webrtc.networking;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConnectWebRtcResponse.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/webrtc/networking/ConnectWebRtcResponse;", "", "webrtc_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ConnectWebRtcResponse {
    public final WebRtcSessionDescription answer;

    public ConnectWebRtcResponse(WebRtcSessionDescription answer) {
        Intrinsics.checkNotNullParameter(answer, "answer");
        this.answer = answer;
    }
}
