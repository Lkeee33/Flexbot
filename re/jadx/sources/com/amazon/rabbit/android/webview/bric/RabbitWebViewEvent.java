package com.amazon.rabbit.android.webview.bric;

import a.Q$$ExternalSyntheticOutline0;
import android.content.Context;
import android.webkit.WebView;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import com.amazonaws.services.s3.internal.Constants;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RabbitWebViewContract.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\t\u0004\u0005\u0006\u0007\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\t\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewEvent;", "", "<init>", "()V", "OnPageStarted", "OnPageFinished", "OnReceivedError", "OnPostErrorNotification", "OnErrorNotifyHost", "OnBackPressed", "OnReadySignalReceived", "OnReadyTimeout", "OnCameraPermissionDecision", "Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewEvent$OnBackPressed;", "Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewEvent$OnCameraPermissionDecision;", "Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewEvent$OnErrorNotifyHost;", "Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewEvent$OnPageFinished;", "Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewEvent$OnPageStarted;", "Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewEvent$OnPostErrorNotification;", "Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewEvent$OnReadySignalReceived;", "Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewEvent$OnReadyTimeout;", "Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewEvent$OnReceivedError;", "RabbitAndroidWebView_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class RabbitWebViewEvent {

    /* JADX INFO: compiled from: RabbitWebViewContract.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewEvent$OnBackPressed;", "Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewEvent;", "default", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "getDefault", "()Lkotlin/jvm/functions/Function0;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidWebView_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OnBackPressed extends RabbitWebViewEvent {
        private final Function0<Unit> default;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnBackPressed(Function0<Unit> function0) {
            super(null);
            Intrinsics.checkNotNullParameter(function0, "default");
            this.default = function0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OnBackPressed copy$default(OnBackPressed onBackPressed, Function0 function0, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                function0 = onBackPressed.default;
            }
            return onBackPressed.copy(function0);
        }

        public final Function0<Unit> component1() {
            return this.default;
        }

        public final OnBackPressed copy(Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(function0, "default");
            return new OnBackPressed(function0);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnBackPressed) && Intrinsics.areEqual(this.default, ((OnBackPressed) other).default);
        }

        public final Function0<Unit> getDefault() {
            return this.default;
        }

        public int hashCode() {
            return this.default.hashCode();
        }

        public String toString() {
            return "OnBackPressed(default=" + this.default + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: RabbitWebViewContract.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewEvent$OnCameraPermissionDecision;", "Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewEvent;", "granted", "", RabbitGeoStudioLaunchContext.MEDIA_BACKEND_HOST, "", "<init>", "(ZLjava/lang/String;)V", "getGranted", "()Z", "getHost", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "RabbitAndroidWebView_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OnCameraPermissionDecision extends RabbitWebViewEvent {
        private final boolean granted;
        private final String host;

        public OnCameraPermissionDecision(boolean z2, String str) {
            super(null);
            this.granted = z2;
            this.host = str;
        }

        public static /* synthetic */ OnCameraPermissionDecision copy$default(OnCameraPermissionDecision onCameraPermissionDecision, boolean z2, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = onCameraPermissionDecision.granted;
            }
            if ((i2 & 2) != 0) {
                str = onCameraPermissionDecision.host;
            }
            return onCameraPermissionDecision.copy(z2, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getGranted() {
            return this.granted;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getHost() {
            return this.host;
        }

        public final OnCameraPermissionDecision copy(boolean granted, String host) {
            return new OnCameraPermissionDecision(granted, host);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnCameraPermissionDecision)) {
                return false;
            }
            OnCameraPermissionDecision onCameraPermissionDecision = (OnCameraPermissionDecision) other;
            return this.granted == onCameraPermissionDecision.granted && Intrinsics.areEqual(this.host, onCameraPermissionDecision.host);
        }

        public final boolean getGranted() {
            return this.granted;
        }

        public final String getHost() {
            return this.host;
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.granted) * 31;
            String str = this.host;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "OnCameraPermissionDecision(granted=" + this.granted + ", host=" + this.host + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: RabbitWebViewContract.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewEvent$OnErrorNotifyHost;", "Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewEvent;", "errorCode", "", "<init>", "(Ljava/lang/String;)V", "getErrorCode", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidWebView_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OnErrorNotifyHost extends RabbitWebViewEvent {
        private final String errorCode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnErrorNotifyHost(String errorCode) {
            super(null);
            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            this.errorCode = errorCode;
        }

        public static /* synthetic */ OnErrorNotifyHost copy$default(OnErrorNotifyHost onErrorNotifyHost, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = onErrorNotifyHost.errorCode;
            }
            return onErrorNotifyHost.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getErrorCode() {
            return this.errorCode;
        }

        public final OnErrorNotifyHost copy(String errorCode) {
            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            return new OnErrorNotifyHost(errorCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnErrorNotifyHost) && Intrinsics.areEqual(this.errorCode, ((OnErrorNotifyHost) other).errorCode);
        }

        public final String getErrorCode() {
            return this.errorCode;
        }

        public int hashCode() {
            return this.errorCode.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("OnErrorNotifyHost(errorCode=", this.errorCode, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: RabbitWebViewContract.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewEvent$OnPageFinished;", "Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewEvent;", Constants.URL_ENCODING, "", "<init>", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidWebView_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OnPageFinished extends RabbitWebViewEvent {
        private final String url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnPageFinished(String url) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
        }

        public static /* synthetic */ OnPageFinished copy$default(OnPageFinished onPageFinished, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = onPageFinished.url;
            }
            return onPageFinished.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public final OnPageFinished copy(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new OnPageFinished(url);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnPageFinished) && Intrinsics.areEqual(this.url, ((OnPageFinished) other).url);
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return this.url.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("OnPageFinished(url=", this.url, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: RabbitWebViewContract.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewEvent$OnPageStarted;", "Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewEvent;", Constants.URL_ENCODING, "", "<init>", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidWebView_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OnPageStarted extends RabbitWebViewEvent {
        private final String url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnPageStarted(String url) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
        }

        public static /* synthetic */ OnPageStarted copy$default(OnPageStarted onPageStarted, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = onPageStarted.url;
            }
            return onPageStarted.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public final OnPageStarted copy(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new OnPageStarted(url);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnPageStarted) && Intrinsics.areEqual(this.url, ((OnPageStarted) other).url);
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return this.url.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("OnPageStarted(url=", this.url, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: RabbitWebViewContract.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewEvent$OnPostErrorNotification;", "Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewEvent;", "context", "Landroid/content/Context;", "webview", "Landroid/webkit/WebView;", "<init>", "(Landroid/content/Context;Landroid/webkit/WebView;)V", "getContext", "()Landroid/content/Context;", "getWebview", "()Landroid/webkit/WebView;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidWebView_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OnPostErrorNotification extends RabbitWebViewEvent {
        private final Context context;
        private final WebView webview;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnPostErrorNotification(Context context, WebView webview) {
            super(null);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(webview, "webview");
            this.context = context;
            this.webview = webview;
        }

        public static /* synthetic */ OnPostErrorNotification copy$default(OnPostErrorNotification onPostErrorNotification, Context context, WebView webView, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                context = onPostErrorNotification.context;
            }
            if ((i2 & 2) != 0) {
                webView = onPostErrorNotification.webview;
            }
            return onPostErrorNotification.copy(context, webView);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Context getContext() {
            return this.context;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final WebView getWebview() {
            return this.webview;
        }

        public final OnPostErrorNotification copy(Context context, WebView webview) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(webview, "webview");
            return new OnPostErrorNotification(context, webview);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnPostErrorNotification)) {
                return false;
            }
            OnPostErrorNotification onPostErrorNotification = (OnPostErrorNotification) other;
            return Intrinsics.areEqual(this.context, onPostErrorNotification.context) && Intrinsics.areEqual(this.webview, onPostErrorNotification.webview);
        }

        public final Context getContext() {
            return this.context;
        }

        public final WebView getWebview() {
            return this.webview;
        }

        public int hashCode() {
            return this.webview.hashCode() + (this.context.hashCode() * 31);
        }

        public String toString() {
            return "OnPostErrorNotification(context=" + this.context + ", webview=" + this.webview + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: RabbitWebViewContract.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewEvent$OnReadySignalReceived;", "Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewEvent;", "<init>", "()V", "RabbitAndroidWebView_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnReadySignalReceived extends RabbitWebViewEvent {
        public static final OnReadySignalReceived INSTANCE = new OnReadySignalReceived();

        private OnReadySignalReceived() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: RabbitWebViewContract.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewEvent$OnReadyTimeout;", "Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewEvent;", "<init>", "()V", "RabbitAndroidWebView_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnReadyTimeout extends RabbitWebViewEvent {
        public static final OnReadyTimeout INSTANCE = new OnReadyTimeout();

        private OnReadyTimeout() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: RabbitWebViewContract.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewEvent$OnReceivedError;", "Lcom/amazon/rabbit/android/webview/bric/RabbitWebViewEvent;", "failingUrl", "", "errorCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getFailingUrl", "()Ljava/lang/String;", "getErrorCode", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidWebView_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OnReceivedError extends RabbitWebViewEvent {
        private final String errorCode;
        private final String failingUrl;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnReceivedError(String failingUrl, String errorCode) {
            super(null);
            Intrinsics.checkNotNullParameter(failingUrl, "failingUrl");
            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            this.failingUrl = failingUrl;
            this.errorCode = errorCode;
        }

        public static /* synthetic */ OnReceivedError copy$default(OnReceivedError onReceivedError, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = onReceivedError.failingUrl;
            }
            if ((i2 & 2) != 0) {
                str2 = onReceivedError.errorCode;
            }
            return onReceivedError.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFailingUrl() {
            return this.failingUrl;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getErrorCode() {
            return this.errorCode;
        }

        public final OnReceivedError copy(String failingUrl, String errorCode) {
            Intrinsics.checkNotNullParameter(failingUrl, "failingUrl");
            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            return new OnReceivedError(failingUrl, errorCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnReceivedError)) {
                return false;
            }
            OnReceivedError onReceivedError = (OnReceivedError) other;
            return Intrinsics.areEqual(this.failingUrl, onReceivedError.failingUrl) && Intrinsics.areEqual(this.errorCode, onReceivedError.errorCode);
        }

        public final String getErrorCode() {
            return this.errorCode;
        }

        public final String getFailingUrl() {
            return this.failingUrl;
        }

        public int hashCode() {
            return this.errorCode.hashCode() + (this.failingUrl.hashCode() * 31);
        }

        public String toString() {
            return Q$$ExternalSyntheticOutline0.m("OnReceivedError(failingUrl=", this.failingUrl, ", errorCode=", this.errorCode, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private RabbitWebViewEvent() {
    }

    public /* synthetic */ RabbitWebViewEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
