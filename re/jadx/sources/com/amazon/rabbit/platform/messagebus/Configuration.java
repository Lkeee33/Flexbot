package com.amazon.rabbit.platform.messagebus;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MessageBus.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/platform/messagebus/Configuration;", "", "claimCheckConfig", "Lcom/amazon/rabbit/platform/messagebus/ClaimCheckConfig;", "<init>", "(Lcom/amazon/rabbit/platform/messagebus/ClaimCheckConfig;)V", "getClaimCheckConfig", "()Lcom/amazon/rabbit/platform/messagebus/ClaimCheckConfig;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Configuration {
    public static final int $stable = 0;
    private final ClaimCheckConfig claimCheckConfig;

    /* JADX WARN: Multi-variable type inference failed */
    public Configuration() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public Configuration(ClaimCheckConfig claimCheckConfig) {
        Intrinsics.checkNotNullParameter(claimCheckConfig, "claimCheckConfig");
        this.claimCheckConfig = claimCheckConfig;
    }

    public /* synthetic */ Configuration(ClaimCheckConfig claimCheckConfig, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 1) != 0) {
            claimCheckConfig = new ClaimCheckConfig(false, null, null, 7, null);
        }
        this(claimCheckConfig);
    }

    public static /* synthetic */ Configuration copy$default(Configuration configuration, ClaimCheckConfig claimCheckConfig, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            claimCheckConfig = configuration.claimCheckConfig;
        }
        return configuration.copy(claimCheckConfig);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ClaimCheckConfig getClaimCheckConfig() {
        return this.claimCheckConfig;
    }

    public final Configuration copy(ClaimCheckConfig claimCheckConfig) {
        Intrinsics.checkNotNullParameter(claimCheckConfig, "claimCheckConfig");
        return new Configuration(claimCheckConfig);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Configuration) && Intrinsics.areEqual(this.claimCheckConfig, ((Configuration) other).claimCheckConfig);
    }

    public final ClaimCheckConfig getClaimCheckConfig() {
        return this.claimCheckConfig;
    }

    public int hashCode() {
        return this.claimCheckConfig.hashCode();
    }

    public String toString() {
        return "Configuration(claimCheckConfig=" + this.claimCheckConfig + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
