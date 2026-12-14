package com.amazon.rabbit.android.performance;

import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.muxer.MuxerUtil$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TtfdViewData.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/performance/TtfdViewData;", "", "createTimeMs", "", "screenName", "", "componentType", "<init>", "(JLjava/lang/String;Ljava/lang/String;)V", "getCreateTimeMs", "()J", "getScreenName", "()Ljava/lang/String;", "getComponentType", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TtfdViewData {
    public static final int $stable = 0;
    private final String componentType;
    private final long createTimeMs;
    private final String screenName;

    public TtfdViewData(long j2, String screenName, String componentType) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(componentType, "componentType");
        this.createTimeMs = j2;
        this.screenName = screenName;
        this.componentType = componentType;
    }

    public static /* synthetic */ TtfdViewData copy$default(TtfdViewData ttfdViewData, long j2, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = ttfdViewData.createTimeMs;
        }
        if ((i2 & 2) != 0) {
            str = ttfdViewData.screenName;
        }
        if ((i2 & 4) != 0) {
            str2 = ttfdViewData.componentType;
        }
        return ttfdViewData.copy(j2, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getCreateTimeMs() {
        return this.createTimeMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getScreenName() {
        return this.screenName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getComponentType() {
        return this.componentType;
    }

    public final TtfdViewData copy(long createTimeMs, String screenName, String componentType) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(componentType, "componentType");
        return new TtfdViewData(createTimeMs, screenName, componentType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TtfdViewData)) {
            return false;
        }
        TtfdViewData ttfdViewData = (TtfdViewData) other;
        return this.createTimeMs == ttfdViewData.createTimeMs && Intrinsics.areEqual(this.screenName, ttfdViewData.screenName) && Intrinsics.areEqual(this.componentType, ttfdViewData.componentType);
    }

    public final String getComponentType() {
        return this.componentType;
    }

    public final long getCreateTimeMs() {
        return this.createTimeMs;
    }

    public final String getScreenName() {
        return this.screenName;
    }

    public int hashCode() {
        return this.componentType.hashCode() + c$$ExternalSyntheticOutline0.m(Long.hashCode(this.createTimeMs) * 31, 31, this.screenName);
    }

    public String toString() {
        long j2 = this.createTimeMs;
        String str = this.screenName;
        return MetricSchema$$ExternalSyntheticOutline1.m(MuxerUtil$$ExternalSyntheticOutline0.m(j2, "TtfdViewData(createTimeMs=", ", screenName=", str), ", componentType=", this.componentType, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
