package com.amazon.majixplatform.messageBus;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MessageBusAdapter.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/majixplatform/messageBus/MajixConfiguration;", "", "claimCheckConfig", "Lcom/amazon/majixplatform/messageBus/MajixClaimCheckConfig;", "<init>", "(Lcom/amazon/majixplatform/messageBus/MajixClaimCheckConfig;)V", "getClaimCheckConfig", "()Lcom/amazon/majixplatform/messageBus/MajixClaimCheckConfig;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MajixConfiguration {
    private final MajixClaimCheckConfig claimCheckConfig;

    /* JADX WARN: Multi-variable type inference failed */
    public MajixConfiguration() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public MajixConfiguration(MajixClaimCheckConfig claimCheckConfig) {
        Intrinsics.checkNotNullParameter(claimCheckConfig, "claimCheckConfig");
        this.claimCheckConfig = claimCheckConfig;
    }

    public /* synthetic */ MajixConfiguration(MajixClaimCheckConfig majixClaimCheckConfig, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? new MajixClaimCheckConfig(false, null, null, 7, null) : majixClaimCheckConfig);
    }

    public static /* synthetic */ MajixConfiguration copy$default(MajixConfiguration majixConfiguration, MajixClaimCheckConfig majixClaimCheckConfig, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            majixClaimCheckConfig = majixConfiguration.claimCheckConfig;
        }
        return majixConfiguration.copy(majixClaimCheckConfig);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MajixClaimCheckConfig getClaimCheckConfig() {
        return this.claimCheckConfig;
    }

    public final MajixConfiguration copy(MajixClaimCheckConfig claimCheckConfig) {
        Intrinsics.checkNotNullParameter(claimCheckConfig, "claimCheckConfig");
        return new MajixConfiguration(claimCheckConfig);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MajixConfiguration) && Intrinsics.areEqual(this.claimCheckConfig, ((MajixConfiguration) other).claimCheckConfig);
    }

    public final MajixClaimCheckConfig getClaimCheckConfig() {
        return this.claimCheckConfig;
    }

    public int hashCode() {
        return this.claimCheckConfig.hashCode();
    }

    public String toString() {
        return "MajixConfiguration(claimCheckConfig=" + this.claimCheckConfig + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
