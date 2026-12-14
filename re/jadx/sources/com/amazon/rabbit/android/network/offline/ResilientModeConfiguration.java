package com.amazon.rabbit.android.network.offline;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Instant;

/* JADX INFO: compiled from: ResilientModeStore.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/network/offline/ResilientModeConfiguration;", "", "lseId", "", "endTime", "Lkotlin/time/Instant;", "<init>", "(Ljava/lang/String;Lkotlin/time/Instant;)V", "getLseId", "()Ljava/lang/String;", "getEndTime", "()Lkotlin/time/Instant;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ResilientModeConfiguration {
    public static final String DEFAULT_LSE_ID = "NONE";
    private final Instant endTime;
    private final String lseId;
    public static final int $stable = 8;

    public ResilientModeConfiguration(String lseId, Instant endTime) {
        Intrinsics.checkNotNullParameter(lseId, "lseId");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        this.lseId = lseId;
        this.endTime = endTime;
    }

    public static /* synthetic */ ResilientModeConfiguration copy$default(ResilientModeConfiguration resilientModeConfiguration, String str, Instant instant, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = resilientModeConfiguration.lseId;
        }
        if ((i2 & 2) != 0) {
            instant = resilientModeConfiguration.endTime;
        }
        return resilientModeConfiguration.copy(str, instant);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLseId() {
        return this.lseId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Instant getEndTime() {
        return this.endTime;
    }

    public final ResilientModeConfiguration copy(String lseId, Instant endTime) {
        Intrinsics.checkNotNullParameter(lseId, "lseId");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        return new ResilientModeConfiguration(lseId, endTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResilientModeConfiguration)) {
            return false;
        }
        ResilientModeConfiguration resilientModeConfiguration = (ResilientModeConfiguration) other;
        return Intrinsics.areEqual(this.lseId, resilientModeConfiguration.lseId) && Intrinsics.areEqual(this.endTime, resilientModeConfiguration.endTime);
    }

    public final Instant getEndTime() {
        return this.endTime;
    }

    public final String getLseId() {
        return this.lseId;
    }

    public int hashCode() {
        return this.endTime.hashCode() + (this.lseId.hashCode() * 31);
    }

    public String toString() {
        return "ResilientModeConfiguration(lseId=" + this.lseId + ", endTime=" + this.endTime + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
