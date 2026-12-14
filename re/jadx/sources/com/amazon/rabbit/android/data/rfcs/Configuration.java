package com.amazon.rabbit.android.data.rfcs;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RFCSModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/data/rfcs/Configuration;", "", "configurationItem", "Lcom/amazon/rabbit/android/data/rfcs/ConfigurationItem;", "configurationType", "", "<init>", "(Lcom/amazon/rabbit/android/data/rfcs/ConfigurationItem;Ljava/lang/String;)V", "getConfigurationItem", "()Lcom/amazon/rabbit/android/data/rfcs/ConfigurationItem;", "getConfigurationType", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Configuration {
    public static final int $stable = 0;
    private final ConfigurationItem configurationItem;
    private final String configurationType;

    public Configuration(ConfigurationItem configurationItem, String configurationType) {
        Intrinsics.checkNotNullParameter(configurationItem, "configurationItem");
        Intrinsics.checkNotNullParameter(configurationType, "configurationType");
        this.configurationItem = configurationItem;
        this.configurationType = configurationType;
    }

    public static /* synthetic */ Configuration copy$default(Configuration configuration, ConfigurationItem configurationItem, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            configurationItem = configuration.configurationItem;
        }
        if ((i2 & 2) != 0) {
            str = configuration.configurationType;
        }
        return configuration.copy(configurationItem, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ConfigurationItem getConfigurationItem() {
        return this.configurationItem;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConfigurationType() {
        return this.configurationType;
    }

    public final Configuration copy(ConfigurationItem configurationItem, String configurationType) {
        Intrinsics.checkNotNullParameter(configurationItem, "configurationItem");
        Intrinsics.checkNotNullParameter(configurationType, "configurationType");
        return new Configuration(configurationItem, configurationType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Configuration)) {
            return false;
        }
        Configuration configuration = (Configuration) other;
        return Intrinsics.areEqual(this.configurationItem, configuration.configurationItem) && Intrinsics.areEqual(this.configurationType, configuration.configurationType);
    }

    public final ConfigurationItem getConfigurationItem() {
        return this.configurationItem;
    }

    public final String getConfigurationType() {
        return this.configurationType;
    }

    public int hashCode() {
        return this.configurationType.hashCode() + (this.configurationItem.hashCode() * 31);
    }

    public String toString() {
        return "Configuration(configurationItem=" + this.configurationItem + ", configurationType=" + this.configurationType + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
