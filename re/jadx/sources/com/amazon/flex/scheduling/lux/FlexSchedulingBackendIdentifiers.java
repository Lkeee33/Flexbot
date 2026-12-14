package com.amazon.flex.scheduling.lux;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FlexSchedulingBackendIdentifiers.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/flex/scheduling/lux/FlexSchedulingBackendIdentifiers;", "", "minervaConfig", "Lcom/amazon/flex/scheduling/lux/FSMinervaSchemaConfig;", "arcusAppId", "", "<init>", "(Lcom/amazon/flex/scheduling/lux/FSMinervaSchemaConfig;Ljava/lang/String;)V", "getMinervaConfig", "()Lcom/amazon/flex/scheduling/lux/FSMinervaSchemaConfig;", "getArcusAppId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FlexSchedulingBackendIdentifiers {
    public static final int $stable = 0;
    private final String arcusAppId;
    private final FSMinervaSchemaConfig minervaConfig;

    public FlexSchedulingBackendIdentifiers(FSMinervaSchemaConfig minervaConfig, String arcusAppId) {
        Intrinsics.checkNotNullParameter(minervaConfig, "minervaConfig");
        Intrinsics.checkNotNullParameter(arcusAppId, "arcusAppId");
        this.minervaConfig = minervaConfig;
        this.arcusAppId = arcusAppId;
    }

    public static /* synthetic */ FlexSchedulingBackendIdentifiers copy$default(FlexSchedulingBackendIdentifiers flexSchedulingBackendIdentifiers, FSMinervaSchemaConfig fSMinervaSchemaConfig, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            fSMinervaSchemaConfig = flexSchedulingBackendIdentifiers.minervaConfig;
        }
        if ((i2 & 2) != 0) {
            str = flexSchedulingBackendIdentifiers.arcusAppId;
        }
        return flexSchedulingBackendIdentifiers.copy(fSMinervaSchemaConfig, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FSMinervaSchemaConfig getMinervaConfig() {
        return this.minervaConfig;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getArcusAppId() {
        return this.arcusAppId;
    }

    public final FlexSchedulingBackendIdentifiers copy(FSMinervaSchemaConfig minervaConfig, String arcusAppId) {
        Intrinsics.checkNotNullParameter(minervaConfig, "minervaConfig");
        Intrinsics.checkNotNullParameter(arcusAppId, "arcusAppId");
        return new FlexSchedulingBackendIdentifiers(minervaConfig, arcusAppId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlexSchedulingBackendIdentifiers)) {
            return false;
        }
        FlexSchedulingBackendIdentifiers flexSchedulingBackendIdentifiers = (FlexSchedulingBackendIdentifiers) other;
        return Intrinsics.areEqual(this.minervaConfig, flexSchedulingBackendIdentifiers.minervaConfig) && Intrinsics.areEqual(this.arcusAppId, flexSchedulingBackendIdentifiers.arcusAppId);
    }

    public final String getArcusAppId() {
        return this.arcusAppId;
    }

    public final FSMinervaSchemaConfig getMinervaConfig() {
        return this.minervaConfig;
    }

    public int hashCode() {
        return this.arcusAppId.hashCode() + (this.minervaConfig.hashCode() * 31);
    }

    public String toString() {
        return "FlexSchedulingBackendIdentifiers(minervaConfig=" + this.minervaConfig + ", arcusAppId=" + this.arcusAppId + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
