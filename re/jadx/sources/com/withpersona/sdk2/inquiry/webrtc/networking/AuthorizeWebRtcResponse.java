package com.withpersona.sdk2.inquiry.webrtc.networking;

import androidx.autofill.HintConstants;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;

/* JADX INFO: compiled from: AuthorizeWebRtcResponse.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/withpersona/sdk2/inquiry/webrtc/networking/AuthorizeWebRtcResponse;", "", "", HintConstants.AUTOFILL_HINT_USERNAME, "credential", "serverUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "webrtc_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AuthorizeWebRtcResponse {
    public final String credential;
    public final String serverUrl;
    public final String username;

    public AuthorizeWebRtcResponse(String str, String str2, @Json(name = "server_url") String str3) {
        this.username = str;
        this.credential = str2;
        this.serverUrl = str3;
    }
}
