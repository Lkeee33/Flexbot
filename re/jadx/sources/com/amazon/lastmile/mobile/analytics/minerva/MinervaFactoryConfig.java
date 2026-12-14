package com.amazon.lastmile.mobile.analytics.minerva;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.minerva.client.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MinervaFactoryConfig.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0014B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/amazon/lastmile/mobile/analytics/minerva/MinervaFactoryConfig;", "", "prodConfig", "Lcom/amazon/lastmile/mobile/analytics/minerva/MinervaFactoryConfig$Config;", "gammaConfig", "<init>", "(Lcom/amazon/lastmile/mobile/analytics/minerva/MinervaFactoryConfig$Config;Lcom/amazon/lastmile/mobile/analytics/minerva/MinervaFactoryConfig$Config;)V", "getProdConfig", "()Lcom/amazon/lastmile/mobile/analytics/minerva/MinervaFactoryConfig$Config;", "getGammaConfig", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Config", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MinervaFactoryConfig {
    private final Config gammaConfig;
    private final Config prodConfig;

    /* JADX INFO: compiled from: MinervaFactoryConfig.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/lastmile/mobile/analytics/minerva/MinervaFactoryConfig$Config;", "", "groupId", "", MetricsConfigurationConstants.SCHEMA_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getGroupId", "()Ljava/lang/String;", "getSchemaId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Config {
        private final String groupId;
        private final String schemaId;

        public Config(String groupId, String schemaId) {
            Intrinsics.checkNotNullParameter(groupId, "groupId");
            Intrinsics.checkNotNullParameter(schemaId, "schemaId");
            this.groupId = groupId;
            this.schemaId = schemaId;
        }

        public static /* synthetic */ Config copy$default(Config config, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = config.groupId;
            }
            if ((i2 & 2) != 0) {
                str2 = config.schemaId;
            }
            return config.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getGroupId() {
            return this.groupId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSchemaId() {
            return this.schemaId;
        }

        public final Config copy(String groupId, String schemaId) {
            Intrinsics.checkNotNullParameter(groupId, "groupId");
            Intrinsics.checkNotNullParameter(schemaId, "schemaId");
            return new Config(groupId, schemaId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Config)) {
                return false;
            }
            Config config = (Config) other;
            return Intrinsics.areEqual(this.groupId, config.groupId) && Intrinsics.areEqual(this.schemaId, config.schemaId);
        }

        public final String getGroupId() {
            return this.groupId;
        }

        public final String getSchemaId() {
            return this.schemaId;
        }

        public int hashCode() {
            return this.schemaId.hashCode() + (this.groupId.hashCode() * 31);
        }

        public String toString() {
            return Q$$ExternalSyntheticOutline0.m("Config(groupId=", this.groupId, ", schemaId=", this.schemaId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public MinervaFactoryConfig(Config prodConfig, Config config) {
        Intrinsics.checkNotNullParameter(prodConfig, "prodConfig");
        this.prodConfig = prodConfig;
        this.gammaConfig = config;
    }

    public /* synthetic */ MinervaFactoryConfig(Config config, Config config2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(config, (i2 & 2) != 0 ? null : config2);
    }

    public static /* synthetic */ MinervaFactoryConfig copy$default(MinervaFactoryConfig minervaFactoryConfig, Config config, Config config2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            config = minervaFactoryConfig.prodConfig;
        }
        if ((i2 & 2) != 0) {
            config2 = minervaFactoryConfig.gammaConfig;
        }
        return minervaFactoryConfig.copy(config, config2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Config getProdConfig() {
        return this.prodConfig;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Config getGammaConfig() {
        return this.gammaConfig;
    }

    public final MinervaFactoryConfig copy(Config prodConfig, Config gammaConfig) {
        Intrinsics.checkNotNullParameter(prodConfig, "prodConfig");
        return new MinervaFactoryConfig(prodConfig, gammaConfig);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MinervaFactoryConfig)) {
            return false;
        }
        MinervaFactoryConfig minervaFactoryConfig = (MinervaFactoryConfig) other;
        return Intrinsics.areEqual(this.prodConfig, minervaFactoryConfig.prodConfig) && Intrinsics.areEqual(this.gammaConfig, minervaFactoryConfig.gammaConfig);
    }

    public final Config getGammaConfig() {
        return this.gammaConfig;
    }

    public final Config getProdConfig() {
        return this.prodConfig;
    }

    public int hashCode() {
        int iHashCode = this.prodConfig.hashCode() * 31;
        Config config = this.gammaConfig;
        return iHashCode + (config == null ? 0 : config.hashCode());
    }

    public String toString() {
        return "MinervaFactoryConfig(prodConfig=" + this.prodConfig + ", gammaConfig=" + this.gammaConfig + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
