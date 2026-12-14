package com.amazon.eva.core.interfaces;

import com.amazon.eva.core.internal.config.ConfigurationConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: ConfigurationOverrides.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amazon/eva/core/interfaces/EVAFeatureConfigurationOverrides;", "", ConfigurationConstants.AttrKeys.mode, "Lcom/amazon/eva/core/interfaces/Mode;", "featureSpecificConfig", "Lkotlinx/serialization/json/JsonObject;", "metrics", "Lcom/amazon/eva/core/interfaces/MetricsConfiguration;", "<init>", "(Lcom/amazon/eva/core/interfaces/Mode;Lkotlinx/serialization/json/JsonObject;Lcom/amazon/eva/core/interfaces/MetricsConfiguration;)V", "getMode", "()Lcom/amazon/eva/core/interfaces/Mode;", "getFeatureSpecificConfig", "()Lkotlinx/serialization/json/JsonObject;", "getMetrics", "()Lcom/amazon/eva/core/interfaces/MetricsConfiguration;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "eva-core-interfaces-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EVAFeatureConfigurationOverrides {
    private final JsonObject featureSpecificConfig;
    private final MetricsConfiguration metrics;
    private final Mode mode;

    public EVAFeatureConfigurationOverrides() {
        this(null, null, null, 7, null);
    }

    public EVAFeatureConfigurationOverrides(Mode mode, JsonObject jsonObject, MetricsConfiguration metricsConfiguration) {
        this.mode = mode;
        this.featureSpecificConfig = jsonObject;
        this.metrics = metricsConfiguration;
    }

    public /* synthetic */ EVAFeatureConfigurationOverrides(Mode mode, JsonObject jsonObject, MetricsConfiguration metricsConfiguration, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : mode, (i2 & 2) != 0 ? null : jsonObject, (i2 & 4) != 0 ? null : metricsConfiguration);
    }

    public static /* synthetic */ EVAFeatureConfigurationOverrides copy$default(EVAFeatureConfigurationOverrides eVAFeatureConfigurationOverrides, Mode mode, JsonObject jsonObject, MetricsConfiguration metricsConfiguration, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            mode = eVAFeatureConfigurationOverrides.mode;
        }
        if ((i2 & 2) != 0) {
            jsonObject = eVAFeatureConfigurationOverrides.featureSpecificConfig;
        }
        if ((i2 & 4) != 0) {
            metricsConfiguration = eVAFeatureConfigurationOverrides.metrics;
        }
        return eVAFeatureConfigurationOverrides.copy(mode, jsonObject, metricsConfiguration);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Mode getMode() {
        return this.mode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final JsonObject getFeatureSpecificConfig() {
        return this.featureSpecificConfig;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MetricsConfiguration getMetrics() {
        return this.metrics;
    }

    public final EVAFeatureConfigurationOverrides copy(Mode mode, JsonObject featureSpecificConfig, MetricsConfiguration metrics) {
        return new EVAFeatureConfigurationOverrides(mode, featureSpecificConfig, metrics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EVAFeatureConfigurationOverrides)) {
            return false;
        }
        EVAFeatureConfigurationOverrides eVAFeatureConfigurationOverrides = (EVAFeatureConfigurationOverrides) other;
        return this.mode == eVAFeatureConfigurationOverrides.mode && Intrinsics.areEqual(this.featureSpecificConfig, eVAFeatureConfigurationOverrides.featureSpecificConfig) && Intrinsics.areEqual(this.metrics, eVAFeatureConfigurationOverrides.metrics);
    }

    public final JsonObject getFeatureSpecificConfig() {
        return this.featureSpecificConfig;
    }

    public final MetricsConfiguration getMetrics() {
        return this.metrics;
    }

    public final Mode getMode() {
        return this.mode;
    }

    public int hashCode() {
        Mode mode = this.mode;
        int iHashCode = (mode == null ? 0 : mode.hashCode()) * 31;
        JsonObject jsonObject = this.featureSpecificConfig;
        int iHashCode2 = (iHashCode + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
        MetricsConfiguration metricsConfiguration = this.metrics;
        return iHashCode2 + (metricsConfiguration != null ? metricsConfiguration.hashCode() : 0);
    }

    public String toString() {
        return "EVAFeatureConfigurationOverrides(mode=" + this.mode + ", featureSpecificConfig=" + this.featureSpecificConfig + ", metrics=" + this.metrics + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
