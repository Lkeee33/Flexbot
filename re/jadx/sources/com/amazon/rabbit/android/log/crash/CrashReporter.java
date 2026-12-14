package com.amazon.rabbit.android.log.crash;

import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: CrashReporter.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010$\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0006H&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH&J&\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0010H&¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/log/crash/CrashReporter;", "", "initialize", "", "addStringAttribute", "key", "", "value", "addBooleanAttribute", "", "setUserId", RabbitGeoStudioLaunchContext.PARAM_USER_ID, "logException", "throwable", "", "metadata", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CrashReporter {
    void addBooleanAttribute(String key, boolean value);

    void addStringAttribute(String key, String value);

    void initialize();

    void logException(Throwable throwable);

    void logException(Throwable throwable, Map<String, String> metadata);

    void setUserId(String userId);
}
