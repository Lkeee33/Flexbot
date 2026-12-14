package com.amplifyframework.logging;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.amplifyframework.core.category.CategoryType;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes18.dex */
public final class AndroidLoggingPlugin extends LoggingPlugin<Void> {
    private static final String AMPLIFY_NAMESPACE = "amplify";
    private final LogLevel defaultLoggerThreshold;

    public AndroidLoggingPlugin() {
        this(LogLevel.INFO);
    }

    public AndroidLoggingPlugin(@NonNull LogLevel logLevel) {
        this.defaultLoggerThreshold = logLevel;
    }

    private boolean readConfigFile(JSONObject jSONObject) {
        try {
            return jSONObject.getJSONObject("consoleLoggingPlugin").getBoolean("enable");
        } catch (Exception unused) {
            return true;
        }
    }

    @Override // com.amplifyframework.core.plugin.Plugin
    public void configure(JSONObject jSONObject, @NonNull Context context) {
        AndroidLogger.setIsEnabled(readConfigFile(jSONObject));
    }

    @Override // com.amplifyframework.logging.LoggingCategoryBehavior
    public void disable() {
        AndroidLogger.setIsEnabled(false);
    }

    @Override // com.amplifyframework.logging.LoggingCategoryBehavior
    public void enable() {
        AndroidLogger.setIsEnabled(true);
    }

    @Override // com.amplifyframework.logging.LoggingCategoryBehavior
    @NonNull
    public Logger forNamespace(@Nullable String str) {
        if (str == null) {
            str = AMPLIFY_NAMESPACE;
        }
        return new AndroidLogger(str, this.defaultLoggerThreshold);
    }

    @Override // com.amplifyframework.core.plugin.Plugin
    @Nullable
    public Void getEscapeHatch() {
        return null;
    }

    @Override // com.amplifyframework.core.plugin.Plugin
    @NonNull
    public String getPluginKey() {
        return "AndroidLoggingPlugin";
    }

    @Override // com.amplifyframework.core.plugin.Plugin
    @NonNull
    public String getVersion() {
        return "2.33.0";
    }

    @Override // com.amplifyframework.logging.LoggingCategoryBehavior
    @NonNull
    public Logger logger(@NonNull CategoryType categoryType, @NonNull String str) {
        return new AndroidLogger(str, this.defaultLoggerThreshold);
    }

    @Override // com.amplifyframework.logging.LoggingCategoryBehavior
    @NonNull
    public Logger logger(@NonNull String str) {
        return new AndroidLogger(str, this.defaultLoggerThreshold);
    }
}
