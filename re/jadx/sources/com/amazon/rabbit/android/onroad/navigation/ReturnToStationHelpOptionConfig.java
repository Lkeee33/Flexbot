package com.amazon.rabbit.android.onroad.navigation;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: NavigateToLocationContract.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/onroad/navigation/ReturnToStationHelpOptionConfig;", "", "enabled", "", "<init>", "(Z)V", "getEnabled$RabbitAndroidOnRoad_release", "()Z", "component1", "component1$RabbitAndroidOnRoad_release", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReturnToStationHelpOptionConfig {
    private final boolean enabled;

    public ReturnToStationHelpOptionConfig() {
        this(false, 1, null);
    }

    public ReturnToStationHelpOptionConfig(boolean z2) {
        this.enabled = z2;
    }

    public /* synthetic */ ReturnToStationHelpOptionConfig(boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z2);
    }

    public static /* synthetic */ ReturnToStationHelpOptionConfig copy$default(ReturnToStationHelpOptionConfig returnToStationHelpOptionConfig, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = returnToStationHelpOptionConfig.enabled;
        }
        return returnToStationHelpOptionConfig.copy(z2);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidOnRoad_release, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    public final ReturnToStationHelpOptionConfig copy(boolean enabled) {
        return new ReturnToStationHelpOptionConfig(enabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ReturnToStationHelpOptionConfig) && this.enabled == ((ReturnToStationHelpOptionConfig) other).enabled;
    }

    public final boolean getEnabled$RabbitAndroidOnRoad_release() {
        return this.enabled;
    }

    public int hashCode() {
        return Boolean.hashCode(this.enabled);
    }

    public String toString() {
        return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("ReturnToStationHelpOptionConfig(enabled=", CrashDetailKeys.CLOSED_PARENTHESIS, this.enabled);
    }
}
