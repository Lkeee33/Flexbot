package com.amazon.rabbit.android.adaptiveguardrails;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanEvidenceConfigProvider.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/adaptiveguardrails/ScanEvidenceCountryConfig;", "", "defaultConfig", "Lcom/amazon/rabbit/android/adaptiveguardrails/ScanEvidenceConfigValue;", "overrides", "", "Lcom/amazon/rabbit/android/adaptiveguardrails/ScanEvidenceOverride;", "<init>", "(Lcom/amazon/rabbit/android/adaptiveguardrails/ScanEvidenceConfigValue;Ljava/util/List;)V", "getDefaultConfig", "()Lcom/amazon/rabbit/android/adaptiveguardrails/ScanEvidenceConfigValue;", "getOverrides", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAdaptiveGuardrails-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ScanEvidenceCountryConfig {
    private final ScanEvidenceConfigValue defaultConfig;
    private final List<ScanEvidenceOverride> overrides;

    public ScanEvidenceCountryConfig(ScanEvidenceConfigValue defaultConfig, List<ScanEvidenceOverride> overrides) {
        Intrinsics.checkNotNullParameter(defaultConfig, "defaultConfig");
        Intrinsics.checkNotNullParameter(overrides, "overrides");
        this.defaultConfig = defaultConfig;
        this.overrides = overrides;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ScanEvidenceCountryConfig copy$default(ScanEvidenceCountryConfig scanEvidenceCountryConfig, ScanEvidenceConfigValue scanEvidenceConfigValue, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            scanEvidenceConfigValue = scanEvidenceCountryConfig.defaultConfig;
        }
        if ((i2 & 2) != 0) {
            list = scanEvidenceCountryConfig.overrides;
        }
        return scanEvidenceCountryConfig.copy(scanEvidenceConfigValue, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ScanEvidenceConfigValue getDefaultConfig() {
        return this.defaultConfig;
    }

    public final List<ScanEvidenceOverride> component2() {
        return this.overrides;
    }

    public final ScanEvidenceCountryConfig copy(ScanEvidenceConfigValue defaultConfig, List<ScanEvidenceOverride> overrides) {
        Intrinsics.checkNotNullParameter(defaultConfig, "defaultConfig");
        Intrinsics.checkNotNullParameter(overrides, "overrides");
        return new ScanEvidenceCountryConfig(defaultConfig, overrides);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScanEvidenceCountryConfig)) {
            return false;
        }
        ScanEvidenceCountryConfig scanEvidenceCountryConfig = (ScanEvidenceCountryConfig) other;
        return Intrinsics.areEqual(this.defaultConfig, scanEvidenceCountryConfig.defaultConfig) && Intrinsics.areEqual(this.overrides, scanEvidenceCountryConfig.overrides);
    }

    public final ScanEvidenceConfigValue getDefaultConfig() {
        return this.defaultConfig;
    }

    public final List<ScanEvidenceOverride> getOverrides() {
        return this.overrides;
    }

    public int hashCode() {
        return this.overrides.hashCode() + (this.defaultConfig.hashCode() * 31);
    }

    public String toString() {
        return "ScanEvidenceCountryConfig(defaultConfig=" + this.defaultConfig + ", overrides=" + this.overrides + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
