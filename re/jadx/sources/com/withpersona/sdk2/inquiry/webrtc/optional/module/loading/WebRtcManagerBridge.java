package com.withpersona.sdk2.inquiry.webrtc.optional.module.loading;

import android.content.Context;
import android.media.Image;
import com.withpersona.sdk2.inquiry.webrtc.networking.WebRtcService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: WebRtcManagerBridge.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface WebRtcManagerBridge {
    void captureOutput(Image image, int i2);

    void closeWebRtcConnection();

    boolean isConnected();

    void setContext(Context context);

    void setService(WebRtcService webRtcService);

    void setupConnection(String str, String str2, String str3, String str4, int i2, int i3, boolean z2, Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2, Function1<? super String, Unit> function3);

    void stopRecording(String str, Function1<? super String, Unit> function1);

    void webRtcConnectionFailed();

    boolean webRtcConnectionHasFailedAtLeastOnce();

    boolean webRtcConnectionHasFailedTooManyTimesToRetry();
}
