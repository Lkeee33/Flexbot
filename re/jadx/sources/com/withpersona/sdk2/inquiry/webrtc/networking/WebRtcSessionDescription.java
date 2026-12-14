package com.withpersona.sdk2.inquiry.webrtc.networking;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebRtcSessionDescription.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/webrtc/networking/WebRtcSessionDescription;", "", "webrtc_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WebRtcSessionDescription {
    public final Integer height;
    public final String jwt;
    public final String sdp;
    public final String type;
    public final Integer width;

    public WebRtcSessionDescription(String sdp, String type, Integer num, Integer num2, String str) {
        Intrinsics.checkNotNullParameter(sdp, "sdp");
        Intrinsics.checkNotNullParameter(type, "type");
        this.sdp = sdp;
        this.type = type;
        this.width = num;
        this.height = num2;
        this.jwt = str;
    }
}
