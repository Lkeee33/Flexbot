package com.amazon.nebulasdk.utils;

import android.content.Context;
import androidx.core.util.Pair;
import com.amazon.lastmile.logger.LogExtensionsKt;
import com.amazon.lastmile.logger.LogLevel;
import com.amazon.lastmile.logger.Logger;
import com.amazon.lastmile.logger.LoggingStrategy;
import com.amazonaws.services.s3.internal.Constants;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UrlDownloadProfile.kt */
/* JADX INFO: loaded from: classes26.dex */
@Deprecated
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\b!\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\rH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/amazon/nebulasdk/utils/UrlDownloadProfile;", "Lcom/amazon/nebulasdk/utils/DownloadProfile;", "context", "Landroid/content/Context;", Constants.URL_ENCODING, "", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "getContext", "()Landroid/content/Context;", "getUrl", "()Ljava/lang/String;", "getInputStream", "Landroidx/core/util/Pair;", "Ljava/io/InputStream;", "", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class UrlDownloadProfile extends DownloadProfile {
    private final Context context;
    private final String url;

    public UrlDownloadProfile(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        this.context = context;
        this.url = url;
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.amazon.nebulasdk.utils.DownloadProfile
    public Pair<InputStream, Long> getInputStream() {
        try {
            try {
                URLConnection uRLConnectionOpenConnection = new URL(this.url).openConnection();
                return new Pair<>(uRLConnectionOpenConnection.getInputStream(), Long.valueOf(uRLConnectionOpenConnection.getContentLength()));
            } catch (IOException e2) {
                String logger = LogExtensionsKt.getLogger(this);
                LogLevel logLevel = LogLevel.ERROR;
                int level = logLevel.getLevel();
                Logger.Companion companion = Logger.INSTANCE;
                if (level >= companion.getMinLevel().getLevel()) {
                    LoggingStrategy loggingStrategy = companion.getLoggingStrategy();
                    String message = e2.getMessage();
                    loggingStrategy.logMessage(logLevel, logger, message != null ? message : "getInputStream error", null);
                }
                return null;
            }
        } catch (MalformedURLException e3) {
            String logger2 = LogExtensionsKt.getLogger(this);
            LogLevel logLevel2 = LogLevel.ERROR;
            int level2 = logLevel2.getLevel();
            Logger.Companion companion2 = Logger.INSTANCE;
            if (level2 >= companion2.getMinLevel().getLevel()) {
                LoggingStrategy loggingStrategy2 = companion2.getLoggingStrategy();
                String message2 = e3.getMessage();
                loggingStrategy2.logMessage(logLevel2, logger2, message2 != null ? message2 : "getInputStream error", null);
            }
            return null;
        }
    }

    public final String getUrl() {
        return this.url;
    }
}
