package com.amazon.lastmile.error.reporting.api;

import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.core.flagging.Flags$Companion$$ExternalSyntheticApiModelOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BugsnagConfiguration.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\t\n\u0002\b$\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\u001c\b\u0002\u0010\u000f\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0011\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\tHÆ\u0003J\t\u0010-\u001a\u00020\u000bHÆ\u0003J\t\u0010.\u001a\u00020\rHÆ\u0003J\t\u0010/\u001a\u00020\tHÆ\u0003J\u001d\u00100\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0011\u0018\u00010\u0010HÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0002\u0010%J\t\u00102\u001a\u00020\tHÆ\u0003J\u009c\u0001\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\t2\u001c\b\u0002\u0010\u000f\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0011\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\tHÆ\u0001¢\u0006\u0002\u00104J\u0014\u00105\u001a\u00020\t2\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00107\u001a\u000208HÖ\u0081\u0004J\n\u00109\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u001dR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000e\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u001dR%\u0010\u000f\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0011\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\n\n\u0002\u0010&\u001a\u0004\b$\u0010%R\u0011\u0010\u0014\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u001d¨\u0006:"}, d2 = {"Lcom/amazon/lastmile/error/reporting/api/BugsnagConfiguration;", "", "apiKey", "", "stage", "sessionEndpoint", "eventEndpoint", "performanceEndpoint", "isPerformanceSdkEnabled", "", "performanceData", "Lcom/amazon/lastmile/error/reporting/api/PerformanceData;", "enableMethodBasedGrouping", "Lcom/amazon/lastmile/error/reporting/api/ErrorType;", "isBackgroundInitializationDisabled", "featureFlagProvider", "Lkotlin/Function0;", "", "appHangThresholdMillis", "", "isThermalStatusEnabled", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/amazon/lastmile/error/reporting/api/PerformanceData;Lcom/amazon/lastmile/error/reporting/api/ErrorType;ZLkotlin/jvm/functions/Function0;Ljava/lang/Long;Z)V", "getApiKey", "()Ljava/lang/String;", "getStage", "getSessionEndpoint", "getEventEndpoint", "getPerformanceEndpoint", "()Z", "getPerformanceData", "()Lcom/amazon/lastmile/error/reporting/api/PerformanceData;", "getEnableMethodBasedGrouping", "()Lcom/amazon/lastmile/error/reporting/api/ErrorType;", "getFeatureFlagProvider", "()Lkotlin/jvm/functions/Function0;", "getAppHangThresholdMillis", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/amazon/lastmile/error/reporting/api/PerformanceData;Lcom/amazon/lastmile/error/reporting/api/ErrorType;ZLkotlin/jvm/functions/Function0;Ljava/lang/Long;Z)Lcom/amazon/lastmile/error/reporting/api/BugsnagConfiguration;", "equals", "other", "hashCode", "", "toString", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BugsnagConfiguration {
    private final String apiKey;
    private final Long appHangThresholdMillis;
    private final ErrorType enableMethodBasedGrouping;
    private final String eventEndpoint;
    private final Function0<Map<String, String>> featureFlagProvider;
    private final boolean isBackgroundInitializationDisabled;
    private final boolean isPerformanceSdkEnabled;
    private final boolean isThermalStatusEnabled;
    private final PerformanceData performanceData;
    private final String performanceEndpoint;
    private final String sessionEndpoint;
    private final String stage;

    /* JADX WARN: Multi-variable type inference failed */
    public BugsnagConfiguration(String apiKey, String stage, String sessionEndpoint, String eventEndpoint, String performanceEndpoint, boolean z2, PerformanceData performanceData, ErrorType enableMethodBasedGrouping, boolean z3, Function0<? extends Map<String, String>> function0, Long l2, boolean z4) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(sessionEndpoint, "sessionEndpoint");
        Intrinsics.checkNotNullParameter(eventEndpoint, "eventEndpoint");
        Intrinsics.checkNotNullParameter(performanceEndpoint, "performanceEndpoint");
        Intrinsics.checkNotNullParameter(performanceData, "performanceData");
        Intrinsics.checkNotNullParameter(enableMethodBasedGrouping, "enableMethodBasedGrouping");
        this.apiKey = apiKey;
        this.stage = stage;
        this.sessionEndpoint = sessionEndpoint;
        this.eventEndpoint = eventEndpoint;
        this.performanceEndpoint = performanceEndpoint;
        this.isPerformanceSdkEnabled = z2;
        this.performanceData = performanceData;
        this.enableMethodBasedGrouping = enableMethodBasedGrouping;
        this.isBackgroundInitializationDisabled = z3;
        this.featureFlagProvider = function0;
        this.appHangThresholdMillis = l2;
        this.isThermalStatusEnabled = z4;
    }

    public /* synthetic */ BugsnagConfiguration(String str, String str2, String str3, String str4, String str5, boolean z2, PerformanceData performanceData, ErrorType errorType, boolean z3, Function0 function0, Long l2, boolean z4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, z2, (i2 & 64) != 0 ? PerformanceData.DEFAULT : performanceData, (i2 & 128) != 0 ? ErrorType.NONE : errorType, z3, (i2 & 512) != 0 ? null : function0, (i2 & 1024) != 0 ? null : l2, (i2 & 2048) != 0 ? false : z4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BugsnagConfiguration copy$default(BugsnagConfiguration bugsnagConfiguration, String str, String str2, String str3, String str4, String str5, boolean z2, PerformanceData performanceData, ErrorType errorType, boolean z3, Function0 function0, Long l2, boolean z4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = bugsnagConfiguration.apiKey;
        }
        if ((i2 & 2) != 0) {
            str2 = bugsnagConfiguration.stage;
        }
        if ((i2 & 4) != 0) {
            str3 = bugsnagConfiguration.sessionEndpoint;
        }
        if ((i2 & 8) != 0) {
            str4 = bugsnagConfiguration.eventEndpoint;
        }
        if ((i2 & 16) != 0) {
            str5 = bugsnagConfiguration.performanceEndpoint;
        }
        if ((i2 & 32) != 0) {
            z2 = bugsnagConfiguration.isPerformanceSdkEnabled;
        }
        if ((i2 & 64) != 0) {
            performanceData = bugsnagConfiguration.performanceData;
        }
        if ((i2 & 128) != 0) {
            errorType = bugsnagConfiguration.enableMethodBasedGrouping;
        }
        if ((i2 & 256) != 0) {
            z3 = bugsnagConfiguration.isBackgroundInitializationDisabled;
        }
        if ((i2 & 512) != 0) {
            function0 = bugsnagConfiguration.featureFlagProvider;
        }
        if ((i2 & 1024) != 0) {
            l2 = bugsnagConfiguration.appHangThresholdMillis;
        }
        if ((i2 & 2048) != 0) {
            z4 = bugsnagConfiguration.isThermalStatusEnabled;
        }
        Long l3 = l2;
        boolean z5 = z4;
        boolean z6 = z3;
        Function0 function1 = function0;
        PerformanceData performanceData2 = performanceData;
        ErrorType errorType2 = errorType;
        String str6 = str5;
        boolean z7 = z2;
        return bugsnagConfiguration.copy(str, str2, str3, str4, str6, z7, performanceData2, errorType2, z6, function1, l3, z5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getApiKey() {
        return this.apiKey;
    }

    public final Function0<Map<String, String>> component10() {
        return this.featureFlagProvider;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Long getAppHangThresholdMillis() {
        return this.appHangThresholdMillis;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getIsThermalStatusEnabled() {
        return this.isThermalStatusEnabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStage() {
        return this.stage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSessionEndpoint() {
        return this.sessionEndpoint;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEventEndpoint() {
        return this.eventEndpoint;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPerformanceEndpoint() {
        return this.performanceEndpoint;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsPerformanceSdkEnabled() {
        return this.isPerformanceSdkEnabled;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final PerformanceData getPerformanceData() {
        return this.performanceData;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ErrorType getEnableMethodBasedGrouping() {
        return this.enableMethodBasedGrouping;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsBackgroundInitializationDisabled() {
        return this.isBackgroundInitializationDisabled;
    }

    public final BugsnagConfiguration copy(String apiKey, String stage, String sessionEndpoint, String eventEndpoint, String performanceEndpoint, boolean isPerformanceSdkEnabled, PerformanceData performanceData, ErrorType enableMethodBasedGrouping, boolean isBackgroundInitializationDisabled, Function0<? extends Map<String, String>> featureFlagProvider, Long appHangThresholdMillis, boolean isThermalStatusEnabled) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(sessionEndpoint, "sessionEndpoint");
        Intrinsics.checkNotNullParameter(eventEndpoint, "eventEndpoint");
        Intrinsics.checkNotNullParameter(performanceEndpoint, "performanceEndpoint");
        Intrinsics.checkNotNullParameter(performanceData, "performanceData");
        Intrinsics.checkNotNullParameter(enableMethodBasedGrouping, "enableMethodBasedGrouping");
        return new BugsnagConfiguration(apiKey, stage, sessionEndpoint, eventEndpoint, performanceEndpoint, isPerformanceSdkEnabled, performanceData, enableMethodBasedGrouping, isBackgroundInitializationDisabled, featureFlagProvider, appHangThresholdMillis, isThermalStatusEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BugsnagConfiguration)) {
            return false;
        }
        BugsnagConfiguration bugsnagConfiguration = (BugsnagConfiguration) other;
        return Intrinsics.areEqual(this.apiKey, bugsnagConfiguration.apiKey) && Intrinsics.areEqual(this.stage, bugsnagConfiguration.stage) && Intrinsics.areEqual(this.sessionEndpoint, bugsnagConfiguration.sessionEndpoint) && Intrinsics.areEqual(this.eventEndpoint, bugsnagConfiguration.eventEndpoint) && Intrinsics.areEqual(this.performanceEndpoint, bugsnagConfiguration.performanceEndpoint) && this.isPerformanceSdkEnabled == bugsnagConfiguration.isPerformanceSdkEnabled && this.performanceData == bugsnagConfiguration.performanceData && this.enableMethodBasedGrouping == bugsnagConfiguration.enableMethodBasedGrouping && this.isBackgroundInitializationDisabled == bugsnagConfiguration.isBackgroundInitializationDisabled && Intrinsics.areEqual(this.featureFlagProvider, bugsnagConfiguration.featureFlagProvider) && Intrinsics.areEqual(this.appHangThresholdMillis, bugsnagConfiguration.appHangThresholdMillis) && this.isThermalStatusEnabled == bugsnagConfiguration.isThermalStatusEnabled;
    }

    public final String getApiKey() {
        return this.apiKey;
    }

    public final Long getAppHangThresholdMillis() {
        return this.appHangThresholdMillis;
    }

    public final ErrorType getEnableMethodBasedGrouping() {
        return this.enableMethodBasedGrouping;
    }

    public final String getEventEndpoint() {
        return this.eventEndpoint;
    }

    public final Function0<Map<String, String>> getFeatureFlagProvider() {
        return this.featureFlagProvider;
    }

    public final PerformanceData getPerformanceData() {
        return this.performanceData;
    }

    public final String getPerformanceEndpoint() {
        return this.performanceEndpoint;
    }

    public final String getSessionEndpoint() {
        return this.sessionEndpoint;
    }

    public final String getStage() {
        return this.stage;
    }

    public int hashCode() {
        int iM = J$$ExternalSyntheticOutline0.m((this.enableMethodBasedGrouping.hashCode() + ((this.performanceData.hashCode() + J$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.apiKey.hashCode() * 31, 31, this.stage), 31, this.sessionEndpoint), 31, this.eventEndpoint), 31, this.performanceEndpoint), 31, this.isPerformanceSdkEnabled)) * 31)) * 31, 31, this.isBackgroundInitializationDisabled);
        Function0<Map<String, String>> function0 = this.featureFlagProvider;
        int iHashCode = (iM + (function0 == null ? 0 : function0.hashCode())) * 31;
        Long l2 = this.appHangThresholdMillis;
        return Boolean.hashCode(this.isThermalStatusEnabled) + ((iHashCode + (l2 != null ? l2.hashCode() : 0)) * 31);
    }

    public final boolean isBackgroundInitializationDisabled() {
        return this.isBackgroundInitializationDisabled;
    }

    public final boolean isPerformanceSdkEnabled() {
        return this.isPerformanceSdkEnabled;
    }

    public final boolean isThermalStatusEnabled() {
        return this.isThermalStatusEnabled;
    }

    public String toString() {
        String str = this.apiKey;
        String str2 = this.stage;
        String str3 = this.sessionEndpoint;
        String str4 = this.eventEndpoint;
        String str5 = this.performanceEndpoint;
        boolean z2 = this.isPerformanceSdkEnabled;
        PerformanceData performanceData = this.performanceData;
        ErrorType errorType = this.enableMethodBasedGrouping;
        boolean z3 = this.isBackgroundInitializationDisabled;
        Function0<Map<String, String>> function0 = this.featureFlagProvider;
        Long l2 = this.appHangThresholdMillis;
        boolean z4 = this.isThermalStatusEnabled;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("BugsnagConfiguration(apiKey=", str, ", stage=", str2, ", sessionEndpoint=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", eventEndpoint=", str4, ", performanceEndpoint=");
        Flags$Companion$$ExternalSyntheticApiModelOutline0.m(str5, ", isPerformanceSdkEnabled=", ", performanceData=", sbM, z2);
        sbM.append(performanceData);
        sbM.append(", enableMethodBasedGrouping=");
        sbM.append(errorType);
        sbM.append(", isBackgroundInitializationDisabled=");
        sbM.append(z3);
        sbM.append(", featureFlagProvider=");
        sbM.append(function0);
        sbM.append(", appHangThresholdMillis=");
        sbM.append(l2);
        sbM.append(", isThermalStatusEnabled=");
        sbM.append(z4);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
