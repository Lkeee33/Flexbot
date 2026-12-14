package com.amazon.driversafety.enforcement.manager;

import com.amazon.driversafety.enforcement.atstopsummary.AtStopSummaryMode;
import com.facebook.infer.annotation.ThreadConfined;
import kotlin.Metadata;

/* JADX INFO: compiled from: SafetyEnforcementConstants.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0014\u0010\u000e\u001a\u00020\u000fX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000fX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u0015X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u0019X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u0019X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u0015X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0014\u0010 \u001a\u00020\u0015X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0014\u0010\"\u001a\u00020\u0015X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017¨\u0006$"}, d2 = {"Lcom/amazon/driversafety/enforcement/manager/SafetyEnforcementConstants;", "", "<init>", "()V", "enforcementEnabledDefault", "", "getEnforcementEnabledDefault", "()Z", "atStopSummaryEnabledDefault", "Lcom/amazon/driversafety/enforcement/atstopsummary/AtStopSummaryMode;", "getAtStopSummaryEnabledDefault", "()Lcom/amazon/driversafety/enforcement/atstopsummary/AtStopSummaryMode;", "enforcementOnDutyEnabledDefault", "getEnforcementOnDutyEnabledDefault", "showSummaryThresholdDefault", "", "getShowSummaryThresholdDefault", "()I", "minimumDriveTimeSecondsDefault", "getMinimumDriveTimeSecondsDefault", "countryCodeDefault", "", "getCountryCodeDefault", "()Ljava/lang/String;", "safeguardTimeThresholdSecondsDefault", "", "getSafeguardTimeThresholdSecondsDefault", "()D", "uiTriggerTimeThresholdSecondsDefault", "getUiTriggerTimeThresholdSecondsDefault", "safeGuardEventSubtype", "getSafeGuardEventSubtype", "ossEventSubtype", "getOssEventSubtype", "uiEventSubtype", "getUiEventSubtype", "RabbitEnforcementAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SafetyEnforcementConstants {
    private static final boolean enforcementEnabledDefault = false;
    private static final boolean enforcementOnDutyEnabledDefault = false;
    public static final SafetyEnforcementConstants INSTANCE = new SafetyEnforcementConstants();
    private static final AtStopSummaryMode atStopSummaryEnabledDefault = AtStopSummaryMode.DISABLED;
    private static final int showSummaryThresholdDefault = 10;
    private static final int minimumDriveTimeSecondsDefault = 1800;
    private static final String countryCodeDefault = "US";
    private static final double safeguardTimeThresholdSecondsDefault = 5.0d;
    private static final double uiTriggerTimeThresholdSecondsDefault = 2.0d;
    private static final String safeGuardEventSubtype = "SafeGuard";
    private static final String ossEventSubtype = "OSS";
    private static final String uiEventSubtype = ThreadConfined.UI;

    private SafetyEnforcementConstants() {
    }

    public final AtStopSummaryMode getAtStopSummaryEnabledDefault() {
        return atStopSummaryEnabledDefault;
    }

    public final String getCountryCodeDefault() {
        return countryCodeDefault;
    }

    public final boolean getEnforcementEnabledDefault() {
        return enforcementEnabledDefault;
    }

    public final boolean getEnforcementOnDutyEnabledDefault() {
        return enforcementOnDutyEnabledDefault;
    }

    public final int getMinimumDriveTimeSecondsDefault() {
        return minimumDriveTimeSecondsDefault;
    }

    public final String getOssEventSubtype() {
        return ossEventSubtype;
    }

    public final String getSafeGuardEventSubtype() {
        return safeGuardEventSubtype;
    }

    public final double getSafeguardTimeThresholdSecondsDefault() {
        return safeguardTimeThresholdSecondsDefault;
    }

    public final int getShowSummaryThresholdDefault() {
        return showSummaryThresholdDefault;
    }

    public final String getUiEventSubtype() {
        return uiEventSubtype;
    }

    public final double getUiTriggerTimeThresholdSecondsDefault() {
        return uiTriggerTimeThresholdSecondsDefault;
    }
}
