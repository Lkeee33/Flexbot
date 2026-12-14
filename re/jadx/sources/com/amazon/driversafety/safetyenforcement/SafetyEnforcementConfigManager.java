package com.amazon.driversafety.safetyenforcement;

import com.amazon.driversafety.safetyenforcement.severity.config.SpeedingSeverityConfiguration;
import kotlin.Metadata;

/* JADX INFO: compiled from: SafetyEnforcementConfigManager.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\n\u0010\u0007\u001a\u0004\u0018\u00010\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/driversafety/safetyenforcement/SafetyEnforcementConfigManager;", "", "getSafeguardSpeedingConfig", "Lcom/amazon/driversafety/safetyenforcement/severity/config/SpeedingSeverityConfiguration;", "getOSSSpeedingConfig", "refreshConfig", "", "getStationConfig", "Lcom/amazon/driversafety/safetyenforcement/StationConfig;", "DriverSafetyEnforcement-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SafetyEnforcementConfigManager {

    /* JADX INFO: compiled from: SafetyEnforcementConfigManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void refreshConfig(SafetyEnforcementConfigManager safetyEnforcementConfigManager) {
            SafetyEnforcementConfigManager.super.refreshConfig();
        }
    }

    /* JADX INFO: renamed from: getOSSSpeedingConfig */
    SpeedingSeverityConfiguration getOssSpeedingConfig();

    /* JADX INFO: renamed from: getSafeguardSpeedingConfig */
    SpeedingSeverityConfiguration getSafeGuardSpeedingConfig();

    StationConfig getStationConfig();

    default void refreshConfig() {
    }
}
