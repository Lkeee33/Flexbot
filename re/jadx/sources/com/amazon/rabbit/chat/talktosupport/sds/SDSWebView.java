package com.amazon.rabbit.chat.talktosupport.sds;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.flex.rabbit.sentinel.sentinelBuilder.SentinelCache;
import com.amazon.identity.auth.device.api.MAPAndroidWebViewHelper;
import com.amazon.meridian.button.MeridianButton;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.util.NetworkUtils;
import com.amazon.rabbit.route.R;
import com.amazonaws.services.s3.internal.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: SDSWebView.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0006\u0018\u0000 ;2\u00020\u00012\u00020\u0002:\u000489:;B!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\"\u001a\u00020#J\u0006\u0010$\u001a\u00020#J\u0006\u0010%\u001a\u00020!J\u0006\u0010&\u001a\u00020#J\u0012\u0010'\u001a\u00020#2\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\u0012\u0010*\u001a\u00020#2\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J!\u0010+\u001a\u00020#2\b\u0010,\u001a\u0004\u0018\u00010-2\b\u0010.\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0002\u0010/J\b\u00100\u001a\u00020#H\u0002J\b\u00101\u001a\u00020#H\u0002J\b\u00102\u001a\u00020#H\u0002J\b\u00103\u001a\u00020#H\u0002J\u0010\u00104\u001a\u00020#2\u0006\u00105\u001a\u000206H\u0002J\b\u00107\u001a\u00020#H\u0003R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/amazon/rabbit/chat/talktosupport/sds/SDSWebView;", "Landroid/widget/FrameLayout;", "Lcom/amazon/rabbit/chat/talktosupport/sds/SDSWebViewClient$PageLoadListener;", "context", "Landroid/content/Context;", "params", "Lcom/amazon/rabbit/chat/talktosupport/sds/SDSWebViewParams;", "networkUtils", "Lcom/amazon/rabbit/android/util/NetworkUtils;", "<init>", "(Landroid/content/Context;Lcom/amazon/rabbit/chat/talktosupport/sds/SDSWebViewParams;Lcom/amazon/rabbit/android/util/NetworkUtils;)V", "dismissListener", "Lcom/amazon/rabbit/chat/talktosupport/sds/SDSWebView$DismissListener;", "getDismissListener", "()Lcom/amazon/rabbit/chat/talktosupport/sds/SDSWebView$DismissListener;", "setDismissListener", "(Lcom/amazon/rabbit/chat/talktosupport/sds/SDSWebView$DismissListener;)V", "dslpSessionIdListener", "Lcom/amazon/rabbit/chat/talktosupport/sds/SDSWebView$DslpSessionIdListener;", "getDslpSessionIdListener", "()Lcom/amazon/rabbit/chat/talktosupport/sds/SDSWebView$DslpSessionIdListener;", "setDslpSessionIdListener", "(Lcom/amazon/rabbit/chat/talktosupport/sds/SDSWebView$DslpSessionIdListener;)V", "webView", "Landroid/webkit/WebView;", "progressBarHolder", "errorView", "Landroid/widget/LinearLayout;", "retryButton", "Lcom/amazon/meridian/button/MeridianButton;", "mainHandler", "Landroid/os/Handler;", "hasError", "", "loadSDS", "", "destroy", "canGoBack", "goBack", "onPageStarted", Constants.URL_ENCODING, "", "onPageFinished", "onPageError", "errorCode", "", MetricsConstants.DESCRIPTION, "(Ljava/lang/Integer;Ljava/lang/String;)V", "showLoading", "showContent", "showError", SentinelCache.FALL_BACK_RETRY, "adjustWebViewHeight", "contentHeightCssPx", "", "configureWebView", "DismissListener", "DslpSessionIdListener", "WebViewInterface", "Companion", "RouteExplainability-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SDSWebView extends FrameLayout implements SDSWebViewClient.PageLoadListener {
    private static final String AMZN_APP_ID_KEY = "amzn-app-id";
    private static final String AMZN_APP_ID_VALUE = "RabbitApp";
    private static final float DEFAULT_INITIAL_HEIGHT_CSS_PX = 300.0f;
    private static final String JS_INTERFACE_NAME = "AppInterface";
    private static final float MAX_SCREEN_HEIGHT_FRACTION = 0.7f;
    private static final int MIN_HEIGHT_DP = 200;
    private static final String TAG = "SDSWebView";
    private DismissListener dismissListener;
    private DslpSessionIdListener dslpSessionIdListener;
    private final LinearLayout errorView;
    private boolean hasError;
    private final Handler mainHandler;
    private final NetworkUtils networkUtils;
    private final SDSWebViewParams params;
    private final FrameLayout progressBarHolder;
    private final MeridianButton retryButton;
    private final WebView webView;

    /* JADX INFO: compiled from: SDSWebView.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/chat/talktosupport/sds/SDSWebView$DismissListener;", "", "onDismissRequested", "", "RouteExplainability-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface DismissListener {
        void onDismissRequested();
    }

    /* JADX INFO: compiled from: SDSWebView.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/chat/talktosupport/sds/SDSWebView$DslpSessionIdListener;", "", "onDslpSessionIdReceived", "", "dslpSessionId", "", "RouteExplainability-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface DslpSessionIdListener {
        void onDslpSessionIdReceived(String dslpSessionId);
    }

    /* JADX INFO: compiled from: SDSWebView.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\b\u0010\b\u001a\u00020\u0005H\u0007J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0007¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/chat/talktosupport/sds/SDSWebView$WebViewInterface;", "", "<init>", "(Lcom/amazon/rabbit/chat/talktosupport/sds/SDSWebView;)V", "notifyHeightChange", "", "height", "", "closeWebView", "onDslpSessionIdReceived", "sessionId", "", "RouteExplainability-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class WebViewInterface {
        public WebViewInterface() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void closeWebView$lambda$0(WebViewInterface webViewInterface, SDSWebView sDSWebView) {
            RLog.i(WebViewInterface.class.getSimpleName(), "[SDSWebView] Close WebView requested from web content", (Throwable) null);
            DismissListener dismissListener = sDSWebView.getDismissListener();
            if (dismissListener != null) {
                dismissListener.onDismissRequested();
            } else {
                RLog.w(WebViewInterface.class.getSimpleName(), "[SDSWebView] No dismiss listener set, close request ignored", (Throwable) null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onDslpSessionIdReceived$lambda$0(String str, WebViewInterface webViewInterface, SDSWebView sDSWebView) {
            String string = StringsKt__StringsKt.trim((CharSequence) str).toString();
            if (StringsKt__StringsKt.isBlank(string)) {
                RLog.w(WebViewInterface.class.getSimpleName(), "[SDSWebView] Received blank DSLP session ID, ignoring", (Throwable) null);
                return;
            }
            DslpSessionIdListener dslpSessionIdListener = sDSWebView.getDslpSessionIdListener();
            if (dslpSessionIdListener != null) {
                dslpSessionIdListener.onDslpSessionIdReceived(string);
            } else {
                RLog.w(WebViewInterface.class.getSimpleName(), "[SDSWebView] No DslpSessionIdListener set, DSLP session ID ignored", (Throwable) null);
            }
        }

        @JavascriptInterface
        public final void closeWebView() {
            Handler handler = SDSWebView.this.mainHandler;
            final SDSWebView sDSWebView = SDSWebView.this;
            handler.post(new Runnable() { // from class: com.amazon.rabbit.chat.talktosupport.sds.SDSWebView$WebViewInterface$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    SDSWebView.WebViewInterface.closeWebView$lambda$0(this.f$0, sDSWebView);
                }
            });
        }

        @JavascriptInterface
        public final void notifyHeightChange(final float height) {
            Handler handler = SDSWebView.this.mainHandler;
            final SDSWebView sDSWebView = SDSWebView.this;
            handler.post(new Runnable() { // from class: com.amazon.rabbit.chat.talktosupport.sds.SDSWebView$WebViewInterface$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    SDSWebView sDSWebView2 = sDSWebView;
                    float f2 = height;
                    SDSWebView.WebViewInterface webViewInterface = this.f$0;
                    SDSWebView.access$adjustWebViewHeight(sDSWebView2, f2);
                }
            });
        }

        @JavascriptInterface
        public final void onDslpSessionIdReceived(final String sessionId) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            Handler handler = SDSWebView.this.mainHandler;
            final SDSWebView sDSWebView = SDSWebView.this;
            handler.post(new Runnable() { // from class: com.amazon.rabbit.chat.talktosupport.sds.SDSWebView$WebViewInterface$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    SDSWebView.WebViewInterface.onDslpSessionIdReceived$lambda$0(sessionId, this, sDSWebView);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SDSWebView(Context context, SDSWebViewParams params, NetworkUtils networkUtils) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        this.params = params;
        this.networkUtils = networkUtils;
        this.mainHandler = new Handler(Looper.getMainLooper());
        RLog.i(TAG, "[SDSWebView] Initializing SDSWebView", (Throwable) null);
        LayoutInflater.from(context).inflate(R.layout.view_sds_webview, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.sdsWebView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.webView = (WebView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.sdsProgressBarHolder);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.progressBarHolder = (FrameLayout) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.sdsErrorView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.errorView = (LinearLayout) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.sdsRetryButton);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        MeridianButton meridianButton = (MeridianButton) viewFindViewById4;
        this.retryButton = meridianButton;
        meridianButton.setOnClickListener(new SDSWebView$$ExternalSyntheticLambda0(this, 0));
        configureWebView();
        RLog.i(TAG, "[SDSWebView] SDSWebView initialized successfully", (Throwable) null);
    }

    public static final /* synthetic */ void access$adjustWebViewHeight(SDSWebView sDSWebView, float f2) {
        sDSWebView.adjustWebViewHeight(f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void adjustWebViewHeight(float contentHeightCssPx) {
        try {
            if (contentHeightCssPx <= 0.0f) {
                RLog.w(TAG, "[SDSWebView] Invalid content height: " + contentHeightCssPx + ", skipping", (Throwable) null);
                return;
            }
            float f2 = getResources().getDisplayMetrics().density;
            int iCoerceIn = RangesKt___RangesKt.coerceIn((int) contentHeightCssPx, 200, (int) (((int) (getResources().getDisplayMetrics().heightPixels / f2)) * 0.7f));
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(-1, -2);
            }
            layoutParams.height = (int) (iCoerceIn * f2);
            setLayoutParams(layoutParams);
            requestLayout();
        } catch (ArithmeticException e2) {
            RLog.e(TAG, "[SDSWebView] Failed to adjust WebView height", e2);
        } catch (IllegalStateException e3) {
            RLog.e(TAG, "[SDSWebView] Failed to adjust WebView height", e3);
        }
    }

    @SuppressLint({"SetJavaScriptEnabled", "AddJavascriptInterface"})
    private final void configureWebView() {
        WebSettings settings = this.webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(false);
        settings.setDisplayZoomControls(false);
        settings.setCacheMode(-1);
        this.webView.addJavascriptInterface(new WebViewInterface(), JS_INTERFACE_NAME);
        this.webView.setWebViewClient(new SDSWebViewClient(new MAPAndroidWebViewHelper(getContext()), this));
        RLog.i(TAG, "[SDSWebView] MAP SSO WebViewClient configured", (Throwable) null);
        CookieManager cookieManager = CookieManager.getInstance();
        cookieManager.setAcceptCookie(true);
        cookieManager.setAcceptThirdPartyCookies(this.webView, true);
        cookieManager.setCookie(this.params.getCookieDomain(), "amzn-app-id=RabbitApp");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retry() {
        RLog.i(TAG, "[SDSWebView] Retry requested by user", (Throwable) null);
        this.hasError = false;
        loadSDS();
    }

    private final void showContent() {
        this.progressBarHolder.setVisibility(8);
        this.webView.setVisibility(0);
        this.errorView.setVisibility(8);
    }

    private final void showError() {
        this.progressBarHolder.setVisibility(8);
        this.webView.setVisibility(8);
        this.errorView.setVisibility(0);
    }

    private final void showLoading() {
        this.progressBarHolder.setVisibility(0);
        this.webView.setVisibility(8);
        this.errorView.setVisibility(8);
    }

    public final boolean canGoBack() {
        return this.webView.canGoBack();
    }

    public final void destroy() {
        RLog.i(TAG, "[SDSWebView] Destroying SDSWebView", (Throwable) null);
        this.webView.stopLoading();
        this.webView.removeJavascriptInterface(JS_INTERFACE_NAME);
        this.webView.destroy();
    }

    public final DismissListener getDismissListener() {
        return this.dismissListener;
    }

    public final DslpSessionIdListener getDslpSessionIdListener() {
        return this.dslpSessionIdListener;
    }

    public final void goBack() {
        this.webView.goBack();
    }

    public final void loadSDS() {
        NetworkUtils networkUtils = this.networkUtils;
        if (networkUtils == null || !networkUtils.hasDataConnectivity()) {
            RLog.w(TAG, "[SDSWebView] No network connectivity, showing error state", (Throwable) null);
            showError();
        } else {
            this.webView.loadUrl(this.params.getUrl());
        }
    }

    @Override // com.amazon.rabbit.chat.talktosupport.sds.SDSWebViewClient.PageLoadListener
    public void onPageError(Integer errorCode, String description) {
        RLog.e(TAG, "[SDSWebView] Page load error: code=" + errorCode + ", description=" + description, (Throwable) null);
        this.hasError = true;
        showError();
    }

    @Override // com.amazon.rabbit.chat.talktosupport.sds.SDSWebViewClient.PageLoadListener
    public void onPageFinished(String url) {
        if (this.hasError) {
            return;
        }
        showContent();
        adjustWebViewHeight(300.0f);
    }

    @Override // com.amazon.rabbit.chat.talktosupport.sds.SDSWebViewClient.PageLoadListener
    public void onPageStarted(String url) {
        this.hasError = false;
        showLoading();
    }

    public final void setDismissListener(DismissListener dismissListener) {
        this.dismissListener = dismissListener;
    }

    public final void setDslpSessionIdListener(DslpSessionIdListener dslpSessionIdListener) {
        this.dslpSessionIdListener = dslpSessionIdListener;
    }
}
