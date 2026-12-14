package com.amazon.rabbit.platform.context;

import android.content.SharedPreferences;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.lastmile.logger.LogExtensionsKt;
import com.amazon.lastmile.logger.LogLevel;
import com.amazon.lastmile.logger.Logger;
import com.amazon.lastmile.logger.LoggingStrategy;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DataStoreResourcePrefs.kt */
/* JADX INFO: loaded from: classes16.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/platform/context/DataStoreResourcePrefs;", "", "sharedPreferences", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/SharedPreferences;)V", "readDbType", "", "writeDbType", "", "useExternalDb", "", "RabbitPlatformInternal-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DataStoreResourcePrefs {
    public static final int $stable = 8;
    private final SharedPreferences sharedPreferences;

    @Inject
    public DataStoreResourcePrefs(SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.sharedPreferences = sharedPreferences;
    }

    public final String readDbType() {
        return this.sharedPreferences.getString(DataStoreResourceProviderConstants.DB_TYPE_PREFERENCE_KEY, null);
    }

    public final void writeDbType(boolean useExternalDb) {
        String str = useExternalDb ? "external" : "internal";
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.putString(DataStoreResourceProviderConstants.DB_TYPE_PREFERENCE_KEY, str);
        editorEdit.apply();
        String logger = LogExtensionsKt.getLogger(this);
        LogLevel logLevel = LogLevel.INFO;
        int level = logLevel.getLevel();
        Logger.Companion companion = Logger.INSTANCE;
        if (level >= companion.getMinLevel().getLevel()) {
            LoggingStrategy.logMessage$default(companion.getLoggingStrategy(), logLevel, logger, "Updated database preference: db_type=".concat(str), null, 8, null);
        }
    }
}
