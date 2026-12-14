package com.amazon.eva.core.internal.config;

import kotlin.Metadata;

/* JADX INFO: compiled from: ConfigurationConstants.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Lcom/amazon/eva/core/internal/config/ConfigurationConstants;", "", "<init>", "()V", "ServiceKeys", "AttrKeys", "AttrValues", "eva-core-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ConfigurationConstants {
    public static final ConfigurationConstants INSTANCE = new ConfigurationConstants();

    /* JADX INFO: compiled from: ConfigurationConstants.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/eva/core/internal/config/ConfigurationConstants$AttrKeys;", "", "<init>", "()V", AttrKeys.mode, "", "enabled", AttrKeys.metricsEnabled, AttrKeys.metricsAnonymize, AttrKeys.metricsAggregate, "eva-core-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AttrKeys {
        public static final AttrKeys INSTANCE = new AttrKeys();
        public static final String enabled = "enabled";
        public static final String metricsAggregate = "metricsAggregate";
        public static final String metricsAnonymize = "metricsAnonymize";
        public static final String metricsEnabled = "metricsEnabled";
        public static final String mode = "mode";

        private AttrKeys() {
        }
    }

    /* JADX INFO: compiled from: ConfigurationConstants.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/amazon/eva/core/internal/config/ConfigurationConstants$AttrValues;", "", "<init>", "()V", "modeEnabled", "", "modeDisabled", "modeInsightsOnly", "eva-core-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AttrValues {
        public static final AttrValues INSTANCE = new AttrValues();
        public static final String modeDisabled = "disabled";
        public static final String modeEnabled = "enabled";
        public static final String modeInsightsOnly = "insightsOnly";

        private AttrValues() {
        }
    }

    /* JADX INFO: compiled from: ConfigurationConstants.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/amazon/eva/core/internal/config/ConfigurationConstants$ServiceKeys;", "", "<init>", "()V", ServiceKeys.eva, "", "eva-core-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ServiceKeys {
        public static final ServiceKeys INSTANCE = new ServiceKeys();
        public static final String eva = "eva";

        private ServiceKeys() {
        }
    }

    private ConfigurationConstants() {
    }
}
