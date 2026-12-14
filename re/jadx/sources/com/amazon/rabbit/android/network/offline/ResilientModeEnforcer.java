package com.amazon.rabbit.android.network.offline;

import com.amazonaws.services.s3.internal.Constants;
import java.net.URL;
import kotlin.Metadata;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: ResilientOfflineModeManager.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\bH&R\u0018\u0010\t\u001a\u00020\nX¦\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/network/offline/ResilientModeEnforcer;", "", "enforce", "", Constants.URL_ENCODING, "Ljava/net/URL;", "Lokhttp3/HttpUrl;", "isEnforcing", "", "configuration", "Lcom/amazon/rabbit/android/network/offline/ResilientModeConfiguration;", "getConfiguration", "()Lcom/amazon/rabbit/android/network/offline/ResilientModeConfiguration;", "setConfiguration", "(Lcom/amazon/rabbit/android/network/offline/ResilientModeConfiguration;)V", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ResilientModeEnforcer {
    void enforce(URL url);

    void enforce(HttpUrl url);

    ResilientModeConfiguration getConfiguration();

    boolean isEnforcing();

    void setConfiguration(ResilientModeConfiguration resilientModeConfiguration);
}
