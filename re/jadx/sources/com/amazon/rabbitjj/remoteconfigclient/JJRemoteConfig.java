package com.amazon.rabbitjj.remoteconfigclient;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: JJRemoteConfig.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbitjj/remoteconfigclient/JJRemoteConfig;", "", "prodAppConfigId", "", "gammaAppConfigId", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getProdAppConfigId", "()Ljava/lang/String;", "getGammaAppConfigId", "OTA", "DEVICE_ACCESS_ALLOWED", "FEATURE_FLAG_MAX_SUPPORTED_SUBSTOPS", "FEATURE_FLAG_UNSUPPORTED_INSTRUCTIONS", "WHATS_NEW", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum JJRemoteConfig {
    OTA("arn:aws:remote-config:us-west-2:138730992165:appConfig:a6qblaqh", "arn:aws:remote-config:us-west-2:178969224718:appConfig:akj979t7"),
    DEVICE_ACCESS_ALLOWED("arn:aws:remote-config:us-west-2:138730992165:appConfig:a2zmdxo3", "arn:aws:remote-config:us-west-2:178969224718:appConfig:agy3u7md"),
    FEATURE_FLAG_MAX_SUPPORTED_SUBSTOPS("arn:aws:remote-config:us-west-2:138730992165:appConfig:ar4wjtr2", "arn:aws:remote-config:us-west-2:178969224718:appConfig:ag261cre"),
    FEATURE_FLAG_UNSUPPORTED_INSTRUCTIONS("arn:aws:remote-config:us-west-2:138730992165:appConfig:a51fa8qn", "arn:aws:remote-config:us-west-2:178969224718:appConfig:aiu56njb"),
    WHATS_NEW("arn:aws:remote-config:us-west-2:138730992165:appConfig:acchpcph", "arn:aws:remote-config:us-west-2:178969224718:appConfig:alrwmwxh");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String gammaAppConfigId;
    private final String prodAppConfigId;

    JJRemoteConfig(String str, String str2) {
        this.prodAppConfigId = str;
        this.gammaAppConfigId = str2;
    }

    public static EnumEntries<JJRemoteConfig> getEntries() {
        return $ENTRIES;
    }

    public final String getGammaAppConfigId() {
        return this.gammaAppConfigId;
    }

    public final String getProdAppConfigId() {
        return this.prodAppConfigId;
    }
}
