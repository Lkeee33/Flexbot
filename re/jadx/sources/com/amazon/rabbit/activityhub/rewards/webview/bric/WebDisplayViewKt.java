package com.amazon.rabbit.activityhub.rewards.webview.bric;

import kotlin.Metadata;

/* JADX INFO: compiled from: WebDisplayView.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\b\n\u0000\u0012\u0004\b\u0002\u0010\u0003\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"AUTH_PORTAL_PATH", "", "getAUTH_PORTAL_PATH$annotations", "()V", "TAG", "RABBIT_ANDROID_USER_AGENT", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WebDisplayViewKt {
    private static final String AUTH_PORTAL_PATH = "https://www.amazon.com/ap/signin?openid.return_to=https://logistics.amazon.com/partner/greendot/debitcard";
    private static final String RABBIT_ANDROID_USER_AGENT;
    private static final String TAG = "ActivityHub:WebDisplayView";

    static {
        String property = System.getProperty("http.agent");
        if (property == null) {
            property = " RabbitAndroid";
        }
        RABBIT_ANDROID_USER_AGENT = property;
    }

    private static /* synthetic */ void getAUTH_PORTAL_PATH$annotations() {
    }
}
