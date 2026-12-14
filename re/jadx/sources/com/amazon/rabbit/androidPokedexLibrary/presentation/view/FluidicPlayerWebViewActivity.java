package com.amazon.rabbit.androidPokedexLibrary.presentation.view;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.auth.MAPAuthenticator$3$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.androidPokedexLibrary.R;
import com.amazon.rabbit.lapin.presentation.view.LapinWebViewClient;
import com.amazon.rabbit.lapin.presentation.view.ViewUtils;
import com.amazon.switchyard.sdk.core.device.DeviceInformationInspector;
import com.amazonaws.services.s3.internal.Constants;
import com.google.gson.Gson;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FluidicPlayerWebViewActivity.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u001d2\u00020\u0001:\u0003\u001d\u001e\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0003J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u000eH\u0007J\u0010\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u001c\u0010\u0018\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000eH\u0002J\b\u0010\u001b\u001a\u00020\tH\u0014J\b\u0010\u001c\u001a\u00020\tH\u0002R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/presentation/view/FluidicPlayerWebViewActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "gson", "Lcom/google/gson/Gson;", "getGson", "()Lcom/google/gson/Gson;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "updateWebView", "playerURL", "", "createWebViewClient", "Landroid/webkit/WebViewClient;", "webView", "Landroid/webkit/WebView;", "onMessage", "message", "updateActionAndStatusBars", "context", "Landroid/content/Context;", "setLanguageAndCountryCode", DeviceInformationInspector.LANGUAGE, "country", "onDestroy", "broadcastFluidicPlayerClosedEvent", "Companion", "PlayerEventType", "FluidicPlayerEvent", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FluidicPlayerWebViewActivity extends AppCompatActivity {
    public static final String COUNTRY_CODE = "COUNTRY_CODE";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String FLUIDIC_PLAYER_CLOSED_BROADCAST_EVENT = "FLUIDIC_PLAYER_CLOSED_BROADCAST_EVENT";
    public static final String LANGUAGE = "LANGUAGE";
    public static final String PAGE_URL = "PAGE_URL";
    private final Gson gson = new Gson();

    /* JADX INFO: compiled from: FluidicPlayerWebViewActivity.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/presentation/view/FluidicPlayerWebViewActivity$Companion;", "", "<init>", "()V", FluidicPlayerWebViewActivity.PAGE_URL, "", FluidicPlayerWebViewActivity.LANGUAGE, FluidicPlayerWebViewActivity.COUNTRY_CODE, FluidicPlayerWebViewActivity.FLUIDIC_PLAYER_CLOSED_BROADCAST_EVENT, "newIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final Intent newIntent(Context context) {
            return Format$$ExternalSyntheticOutline0.m(context, "context", context, FluidicPlayerWebViewActivity.class);
        }
    }

    /* JADX INFO: compiled from: FluidicPlayerWebViewActivity.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/presentation/view/FluidicPlayerWebViewActivity$FluidicPlayerEvent;", "", "type", "Lcom/amazon/rabbit/androidPokedexLibrary/presentation/view/FluidicPlayerWebViewActivity$PlayerEventType;", "<init>", "(Lcom/amazon/rabbit/androidPokedexLibrary/presentation/view/FluidicPlayerWebViewActivity$PlayerEventType;)V", "getType", "()Lcom/amazon/rabbit/androidPokedexLibrary/presentation/view/FluidicPlayerWebViewActivity$PlayerEventType;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class FluidicPlayerEvent {
        private final PlayerEventType type;

        public FluidicPlayerEvent(PlayerEventType playerEventType) {
            this.type = playerEventType;
        }

        public static /* synthetic */ FluidicPlayerEvent copy$default(FluidicPlayerEvent fluidicPlayerEvent, PlayerEventType playerEventType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                playerEventType = fluidicPlayerEvent.type;
            }
            return fluidicPlayerEvent.copy(playerEventType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PlayerEventType getType() {
            return this.type;
        }

        public final FluidicPlayerEvent copy(PlayerEventType type) {
            return new FluidicPlayerEvent(type);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FluidicPlayerEvent) && this.type == ((FluidicPlayerEvent) other).type;
        }

        public final PlayerEventType getType() {
            return this.type;
        }

        public int hashCode() {
            PlayerEventType playerEventType = this.type;
            if (playerEventType == null) {
                return 0;
            }
            return playerEventType.hashCode();
        }

        public String toString() {
            return "FluidicPlayerEvent(type=" + this.type + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: FluidicPlayerWebViewActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/presentation/view/FluidicPlayerWebViewActivity$PlayerEventType;", "", "<init>", "(Ljava/lang/String;I)V", "PLAYER_CLOSED", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum PlayerEventType {
        PLAYER_CLOSED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<PlayerEventType> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: com.amazon.rabbit.androidPokedexLibrary.presentation.view.FluidicPlayerWebViewActivity$createWebViewClient$1, reason: invalid class name */
    /* JADX INFO: compiled from: FluidicPlayerWebViewActivity.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"com/amazon/rabbit/androidPokedexLibrary/presentation/view/FluidicPlayerWebViewActivity$createWebViewClient$1", "Lcom/amazon/rabbit/lapin/presentation/view/LapinWebViewClient;", "onPageFinished", "", "view", "Landroid/webkit/WebView;", Constants.URL_ENCODING, "", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AnonymousClass1 extends LapinWebViewClient {
        final /* synthetic */ WebView $webView;

        public AnonymousClass1(WebView webView) {
            this.$webView = webView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onPageFinished$lambda$0(String str) {
        }

        @Override // com.amazon.rabbit.lapin.presentation.view.LapinWebViewClient, android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            this.$webView.evaluateJavascript("window.onmessage = (evnt) => {\n    try {\n        var obj = evnt.data || {};\n        if (typeof evnt.data == 'string') {\n            obj = JSON.parse(evnt.data)\n        }\n        WebViewActivity.onMessage(JSON.stringify(obj));\n    } catch (e) {\n    }\n}", new FluidicPlayerWebViewActivity$createWebViewClient$1$$ExternalSyntheticLambda0());
            super.onPageFinished(view, url);
        }
    }

    private final void broadcastFluidicPlayerClosedEvent() {
        MAPAuthenticator$3$$ExternalSyntheticOutline0.m(FLUIDIC_PLAYER_CLOSED_BROADCAST_EVENT, LocalBroadcastManager.getInstance(this));
    }

    private final WebViewClient createWebViewClient(WebView webView) {
        return new AnonymousClass1(webView);
    }

    @JvmStatic
    public static final Intent newIntent(Context context) {
        return INSTANCE.newIntent(context);
    }

    private final void setLanguageAndCountryCode(String language, String country) {
        if (language == null || language.length() == 0 || country == null || country.length() == 0) {
            return;
        }
        Locale locale = new Locale(language, country);
        Configuration configuration = getResources().getConfiguration();
        Locale.setDefault(locale);
        configuration.setLocale(locale);
    }

    private final void updateActionAndStatusBars(Context context) {
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context;
        Window window = activity.getWindow();
        window.getDecorView().setSystemUiVisibility(5894);
        window.setStatusBarColor(ViewUtils.INSTANCE.resolveColor(context, R.attr.meridianThemeBackgroundPrimaryDefault));
        RelativeLayout relativeLayout = (RelativeLayout) activity.findViewById(R.id.webview_ui_activity);
        if (relativeLayout != null) {
            ViewCompat.setOnApplyWindowInsetsListener(relativeLayout, new FluidicPlayerWebViewActivity$$ExternalSyntheticLambda0());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat updateActionAndStatusBars$lambda$0$0(View view, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(insets, "insets");
        return insets;
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private final void updateWebView(String playerURL) {
        WebView webView = (WebView) findViewById(R.id.webView);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDatabaseEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.addJavascriptInterface(this, "WebViewActivity");
        Intrinsics.checkNotNull(webView);
        webView.setWebViewClient(createWebViewClient(webView));
        webView.loadUrl(playerURL);
    }

    public final Gson getGson() {
        return this.gson;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setLanguageAndCountryCode(getIntent().getStringExtra(LANGUAGE), getIntent().getStringExtra(COUNTRY_CODE));
        setContentView(R.layout.activity_fluidic_player_webview);
        updateActionAndStatusBars(this);
        String stringExtra = getIntent().getStringExtra(PAGE_URL);
        if (stringExtra != null) {
            updateWebView(stringExtra);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        broadcastFluidicPlayerClosedEvent();
        super.onDestroy();
    }

    @JavascriptInterface
    public final void onMessage(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            if (((FluidicPlayerEvent) this.gson.fromJson(FluidicPlayerEvent.class, message)).getType() == PlayerEventType.PLAYER_CLOSED) {
                finish();
            }
        } catch (Exception unused) {
        }
    }
}
