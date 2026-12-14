package com.amazon.rabbit.platform.metrics;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlatformEvent.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/platform/metrics/PlatformErrorEvent;", "Lcom/amazon/rabbit/platform/metrics/PlatformEvent;", "error", "", MetricsConstants.DESCRIPTION, "", "<init>", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "getError", "()Ljava/lang/Throwable;", "getDescription", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlatformErrorEvent implements PlatformEvent {
    public static final int $stable = 8;
    private final String description;
    private final Throwable error;

    public PlatformErrorEvent(Throwable error, String str) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.error = error;
        this.description = str;
    }

    public /* synthetic */ PlatformErrorEvent(Throwable th, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(th, (i2 & 2) != 0 ? null : str);
    }

    public static /* synthetic */ PlatformErrorEvent copy$default(PlatformErrorEvent platformErrorEvent, Throwable th, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            th = platformErrorEvent.error;
        }
        if ((i2 & 2) != 0) {
            str = platformErrorEvent.description;
        }
        return platformErrorEvent.copy(th, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Throwable getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final PlatformErrorEvent copy(Throwable error, String description) {
        Intrinsics.checkNotNullParameter(error, "error");
        return new PlatformErrorEvent(error, description);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlatformErrorEvent)) {
            return false;
        }
        PlatformErrorEvent platformErrorEvent = (PlatformErrorEvent) other;
        return Intrinsics.areEqual(this.error, platformErrorEvent.error) && Intrinsics.areEqual(this.description, platformErrorEvent.description);
    }

    public final String getDescription() {
        return this.description;
    }

    public final Throwable getError() {
        return this.error;
    }

    public int hashCode() {
        int iHashCode = this.error.hashCode() * 31;
        String str = this.description;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "PlatformErrorEvent(error=" + this.error + ", description=" + this.description + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
