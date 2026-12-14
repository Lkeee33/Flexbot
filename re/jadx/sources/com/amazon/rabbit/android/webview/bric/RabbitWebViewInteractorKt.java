package com.amazon.rabbit.android.webview.bric;

import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsKt;

/* JADX INFO: compiled from: RabbitWebViewInteractor.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\"\n\u0002\b\u0003\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"AUTH_PORTAL_PATH", "", "AMAZON_HOSTNAME", "RABBIT_IDENTIFIER", "LOAD_FAILURE", "DEFAULT_METRIC", "DEEPLINK_HOST_SUFFIX", "DEEPLINK_STARTUP_COMPLETED_QUERY_PARAM", "TEL_SCHEME", "MAILTO_SCHEME", "EXTERNAL_SCHEME", "SECURITY_ENABLED_VALUE", "SECURITY_DISABLED_VALUE", "BLOCKED_EXTERNAL_SCHEMES", "", "getBLOCKED_EXTERNAL_SCHEMES", "()Ljava/util/Set;", "RabbitAndroidWebView_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class RabbitWebViewInteractorKt {
    public static final String AMAZON_HOSTNAME = "amazon";
    public static final String AUTH_PORTAL_PATH = "/ap/signin?openid.return_to=";
    private static final Set<String> BLOCKED_EXTERNAL_SCHEMES = SetsKt__SetsKt.setOf((Object[]) new String[]{"javascript", "data", "blob"});
    public static final String DEEPLINK_HOST_SUFFIX = "internal.flex.amazon.com";
    public static final String DEEPLINK_STARTUP_COMPLETED_QUERY_PARAM = "STARTUP_COMPLETED";
    public static final String DEFAULT_METRIC = "rabbit_webview";
    public static final String EXTERNAL_SCHEME = "external:";
    public static final String LOAD_FAILURE = "loadFailure";
    public static final String MAILTO_SCHEME = "mailto:";
    public static final String RABBIT_IDENTIFIER = "RabbitAndroid/";
    public static final String SECURITY_DISABLED_VALUE = "sec_disabled";
    public static final String SECURITY_ENABLED_VALUE = "sec_enabled";
    public static final String TEL_SCHEME = "tel:";

    public static final Set<String> getBLOCKED_EXTERNAL_SCHEMES() {
        return BLOCKED_EXTERNAL_SCHEMES;
    }
}
