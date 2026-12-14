package com.withpersona.sdk2.inquiry.featureflag;

import kotlin.Metadata;

/* JADX INFO: compiled from: FeatureFlagModule.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/withpersona/sdk2/inquiry/featureflag/EnableAppdomeThreatEventsMobileSdkFeatureFlag;", "Lcom/withpersona/sdk2/inquiry/featureflag/FeatureFlag;", "<init>", "()V", "key", "", "getKey", "()Ljava/lang/String;", "defaultValue", "", "getDefaultValue", "()Z", "feature-flag_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EnableAppdomeThreatEventsMobileSdkFeatureFlag implements FeatureFlag {
    private static final boolean defaultValue = false;
    public static final EnableAppdomeThreatEventsMobileSdkFeatureFlag INSTANCE = new EnableAppdomeThreatEventsMobileSdkFeatureFlag();
    private static final String key = "enable_appdome_threat_events_mobile_sdk";

    private EnableAppdomeThreatEventsMobileSdkFeatureFlag() {
    }

    @Override // com.withpersona.sdk2.inquiry.featureflag.FeatureFlag
    public final boolean getDefaultValue() {
        return defaultValue;
    }

    @Override // com.withpersona.sdk2.inquiry.featureflag.FeatureFlag
    public final String getKey() {
        return key;
    }
}
