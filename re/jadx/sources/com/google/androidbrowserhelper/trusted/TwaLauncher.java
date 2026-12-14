package com.google.androidbrowserhelper.trusted;

import android.content.ComponentName;
import android.content.Context;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.browser.customtabs.CustomTabsServiceConnection;
import androidx.browser.customtabs.CustomTabsSession;
import androidx.browser.customtabs.TrustedWebUtils;
import androidx.browser.trusted.TrustedWebActivityIntent;
import androidx.browser.trusted.TrustedWebActivityIntentBuilder;
import androidx.compose.ui.graphics.LinearGradient$$ExternalSyntheticOutline0;
import org.bouncycastle.pqc.asn1.GMSSPrivateKey$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes12.dex */
public final class TwaLauncher {
    private static final int DEFAULT_SESSION_ID = 96375;
    private static final String TAG = "TwaLauncher";
    public LauncherActivity mContext;
    public boolean mDestroyed;
    public final int mLaunchMode;

    @Nullable
    public final String mProviderPackage;

    @Nullable
    public TwaCustomTabsServiceConnection mServiceConnection;

    @Nullable
    public CustomTabsSession mSession;
    public final int mSessionId;
    public final SharedPreferencesTokenStore mTokenStore;
    public static final FallbackStrategy CCT_FALLBACK_STRATEGY = new LinearGradient$$ExternalSyntheticOutline0();
    public static final FallbackStrategy WEBVIEW_FALLBACK_STRATEGY = new GMSSPrivateKey$$ExternalSyntheticOutline0();

    public interface FallbackStrategy {
        void launch(Context context, TrustedWebActivityIntentBuilder trustedWebActivityIntentBuilder, @Nullable String str, @Nullable LauncherActivity$$ExternalSyntheticLambda0 launcherActivity$$ExternalSyntheticLambda0);
    }

    public class TwaCustomTabsServiceConnection extends CustomTabsServiceConnection {
        public final QualityEnforcer mCustomTabsCallback;
        public Runnable mOnSessionCreatedRunnable;
        public Runnable mOnSessionCreationFailedRunnable;

        public TwaCustomTabsServiceConnection(QualityEnforcer qualityEnforcer) {
            this.mCustomTabsCallback = qualityEnforcer;
        }

        public static void access$000(TwaCustomTabsServiceConnection twaCustomTabsServiceConnection, Runnable runnable, Runnable runnable2) {
            twaCustomTabsServiceConnection.mOnSessionCreatedRunnable = runnable;
            twaCustomTabsServiceConnection.mOnSessionCreationFailedRunnable = runnable2;
        }

        @Override // androidx.browser.customtabs.CustomTabsServiceConnection
        public final void onCustomTabsServiceConnected(ComponentName componentName, CustomTabsClient customTabsClient) {
            Runnable runnable;
            Runnable runnable2;
            TwaLauncher twaLauncher = TwaLauncher.this;
            if (!ChromeLegacyUtils.supportsLaunchWithoutWarmup(twaLauncher.mContext.getPackageManager(), twaLauncher.mProviderPackage)) {
                customTabsClient.warmup(0L);
            }
            try {
                twaLauncher.mSession = customTabsClient.newSession(this.mCustomTabsCallback, twaLauncher.mSessionId);
                if (twaLauncher.mSession != null && (runnable2 = this.mOnSessionCreatedRunnable) != null) {
                    runnable2.run();
                } else if (twaLauncher.mSession == null && (runnable = this.mOnSessionCreationFailedRunnable) != null) {
                    runnable.run();
                }
            } catch (RuntimeException e2) {
                Log.w(TwaLauncher.TAG, e2);
                this.mOnSessionCreationFailedRunnable.run();
            }
            this.mOnSessionCreatedRunnable = null;
            this.mOnSessionCreationFailedRunnable = null;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            TwaLauncher.this.mSession = null;
        }
    }

    public TwaLauncher(LauncherActivity launcherActivity) {
        SharedPreferencesTokenStore sharedPreferencesTokenStore = new SharedPreferencesTokenStore(launcherActivity);
        this.mContext = launcherActivity;
        this.mSessionId = DEFAULT_SESSION_ID;
        this.mTokenStore = sharedPreferencesTokenStore;
        TwaProviderPicker.Action actionPickProvider = TwaProviderPicker.pickProvider(launcherActivity.getPackageManager());
        this.mProviderPackage = actionPickProvider.provider;
        this.mLaunchMode = actionPickProvider.launchMode;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$0(Context context, TrustedWebActivityIntentBuilder trustedWebActivityIntentBuilder, String str, Runnable runnable) {
        CustomTabsIntent customTabsIntentBuildCustomTabsIntent = trustedWebActivityIntentBuilder.buildCustomTabsIntent();
        if (str != null) {
            customTabsIntentBuildCustomTabsIntent.intent.setPackage(str);
        }
        if (ChromeOsSupport.isRunningOnArc(context.getPackageManager())) {
            customTabsIntentBuildCustomTabsIntent.intent.putExtra(TrustedWebUtils.EXTRA_LAUNCH_AS_TRUSTED_WEB_ACTIVITY, true);
        }
        customTabsIntentBuildCustomTabsIntent.launchUrl(context, trustedWebActivityIntentBuilder.getUri());
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$1(Context context, TrustedWebActivityIntentBuilder trustedWebActivityIntentBuilder, String str, Runnable runnable) {
        context.startActivity(WebViewFallbackActivity.createLaunchIntent(context, trustedWebActivityIntentBuilder.getUri(), LauncherActivityMetadata.parse(context)));
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void launchWhenSplashScreenReady(TrustedWebActivityIntentBuilder trustedWebActivityIntentBuilder, @Nullable LauncherActivity$$ExternalSyntheticLambda0 launcherActivity$$ExternalSyntheticLambda0) {
        CustomTabsSession customTabsSession;
        if (this.mDestroyed || (customTabsSession = this.mSession) == null) {
            return;
        }
        TrustedWebActivityIntent trustedWebActivityIntentBuild = trustedWebActivityIntentBuilder.build(customTabsSession);
        FocusActivity.addToIntent(trustedWebActivityIntentBuild.getIntent(), this.mContext);
        trustedWebActivityIntentBuild.launchTrustedWebActivity(this.mContext);
        launcherActivity$$ExternalSyntheticLambda0.run();
    }
}
