package com.amazon.rabbit.android.data.gateway;

import android.content.SharedPreferences;
import androidx.annotation.VisibleForTesting;
import androidx.compose.runtime.ProduceFrameSignal$$ExternalSyntheticOutline0;
import androidx.core.app.AppLaunchChecker$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.platform.properties.AppProperties;
import com.google.common.base.Preconditions;
import com.google.common.base.Splitter;
import java.io.IOException;
import java.util.Iterator;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Response;
import okhttp3.logging.HttpLoggingInterceptor;

/* JADX INFO: loaded from: classes3.dex */
@Singleton
public class NetworkLogger implements okhttp3.Interceptor {
    private static final String ENABLE_LOGGING_KEY = "enableNetworkLogging";
    public static final String NETWORK_LOG_TAG = "RabbitAppNetwork";
    private final boolean mCanEnableLogging;
    private final HttpLoggingInterceptor mHttpLoggingInterceptor;
    private final boolean mIsDebug;
    private final SharedPreferences mSharedPreferences;

    @Inject
    public NetworkLogger(SharedPreferences sharedPreferences, AppProperties appProperties) {
        this(sharedPreferences, appProperties.isDebug(), appProperties.getFlavorDimMode());
    }

    @VisibleForTesting
    public NetworkLogger(SharedPreferences sharedPreferences, boolean z2, String str) {
        this.mHttpLoggingInterceptor = new HttpLoggingInterceptor(new ProduceFrameSignal$$ExternalSyntheticOutline0());
        this.mIsDebug = z2;
        this.mCanEnableLogging = z2 || "all".equalsIgnoreCase(str);
        this.mSharedPreferences = sharedPreferences;
        restorePersistedLoggingLevel();
    }

    private static HttpLoggingInterceptor.Level getLoggingLevel(boolean z2) {
        return z2 ? HttpLoggingInterceptor.Level.BODY : HttpLoggingInterceptor.Level.NONE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$new$0(String str) {
        Splitter splitterFixedLength = Splitter.fixedLength(2048);
        splitterFixedLength.getClass();
        Preconditions.checkNotNull(str);
        Iterator itAccess$000 = Splitter.access$000(splitterFixedLength, str);
        while (itAccess$000.hasNext()) {
            RLog.i("RabbitAppNetwork", (String) itAccess$000.next());
        }
    }

    private void restorePersistedLoggingLevel() {
        boolean z2 = canEnableLogging() && isLoggingEnabled();
        HttpLoggingInterceptor httpLoggingInterceptor = this.mHttpLoggingInterceptor;
        HttpLoggingInterceptor.Level level = getLoggingLevel(z2);
        httpLoggingInterceptor.getClass();
        Intrinsics.checkNotNullParameter(level, "level");
        httpLoggingInterceptor.level = level;
    }

    private boolean shouldEnableLogsByDefault() {
        return this.mIsDebug;
    }

    public boolean canEnableLogging() {
        return this.mCanEnableLogging;
    }

    @VisibleForTesting
    public HttpLoggingInterceptor.Level getLogLevel() {
        return this.mHttpLoggingInterceptor.level;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(okhttp3.Interceptor.Chain chain) throws IOException {
        return this.mHttpLoggingInterceptor.intercept(chain);
    }

    public boolean isLoggingEnabled() {
        return this.mSharedPreferences.getBoolean(ENABLE_LOGGING_KEY, shouldEnableLogsByDefault());
    }

    public void toggleLogging() {
        boolean z2 = !isLoggingEnabled();
        HttpLoggingInterceptor httpLoggingInterceptor = this.mHttpLoggingInterceptor;
        HttpLoggingInterceptor.Level level = getLoggingLevel(z2);
        httpLoggingInterceptor.getClass();
        Intrinsics.checkNotNullParameter(level, "level");
        httpLoggingInterceptor.level = level;
        AppLaunchChecker$$ExternalSyntheticOutline0.m(this.mSharedPreferences, ENABLE_LOGGING_KEY, z2);
    }
}
