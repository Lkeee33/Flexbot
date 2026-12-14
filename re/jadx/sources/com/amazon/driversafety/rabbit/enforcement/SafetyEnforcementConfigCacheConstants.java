package com.amazon.driversafety.rabbit.enforcement;

import com.amazon.rabbit.dvic.kmp.dependencies.metrics.MetricEvent;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: RabbitSafetyEnforcementConfigManager.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/amazon/driversafety/rabbit/enforcement/SafetyEnforcementConfigCacheConstants;", "", "constant", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getConstant", "()Ljava/lang/String;", "SERVICE_NAME", "CACHE_NAME", "CONFIG_JSON", "CONFIG_VERSION", "SESSION_ID", "RabbitSafetyEnforcementIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum SafetyEnforcementConfigCacheConstants {
    SERVICE_NAME("SafetyEnforcementConfigService"),
    CACHE_NAME("safety_enforcement_config"),
    CONFIG_JSON("safety_enforcement_config_json"),
    CONFIG_VERSION("config_version"),
    SESSION_ID(MetricEvent.ATTR_SESSION_ID);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String constant;

    SafetyEnforcementConfigCacheConstants(String str) {
        this.constant = str;
    }

    public static EnumEntries<SafetyEnforcementConfigCacheConstants> getEntries() {
        return $ENTRIES;
    }

    public final String getConstant() {
        return this.constant;
    }
}
