package com.amazon.flex.scheduling.data.metrics.minerva.datasource;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.minerva.client.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MinervaNetworkMetricMapper.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/amazon/flex/scheduling/data/metrics/minerva/datasource/BaseParams;", "", MetricsConfigurationConstants.SCHEMA_ID, "", "metricGroupId", "appVersion", "buildTag", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSchemaId", "()Ljava/lang/String;", "getMetricGroupId", "getAppVersion", "getBuildTag", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BaseParams {
    public static final int $stable = 0;
    private final String appVersion;
    private final String buildTag;
    private final String metricGroupId;
    private final String schemaId;

    public BaseParams(String schemaId, String metricGroupId, String appVersion, String buildTag) {
        Intrinsics.checkNotNullParameter(schemaId, "schemaId");
        Intrinsics.checkNotNullParameter(metricGroupId, "metricGroupId");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(buildTag, "buildTag");
        this.schemaId = schemaId;
        this.metricGroupId = metricGroupId;
        this.appVersion = appVersion;
        this.buildTag = buildTag;
    }

    public static /* synthetic */ BaseParams copy$default(BaseParams baseParams, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = baseParams.schemaId;
        }
        if ((i2 & 2) != 0) {
            str2 = baseParams.metricGroupId;
        }
        if ((i2 & 4) != 0) {
            str3 = baseParams.appVersion;
        }
        if ((i2 & 8) != 0) {
            str4 = baseParams.buildTag;
        }
        return baseParams.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSchemaId() {
        return this.schemaId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMetricGroupId() {
        return this.metricGroupId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBuildTag() {
        return this.buildTag;
    }

    public final BaseParams copy(String schemaId, String metricGroupId, String appVersion, String buildTag) {
        Intrinsics.checkNotNullParameter(schemaId, "schemaId");
        Intrinsics.checkNotNullParameter(metricGroupId, "metricGroupId");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(buildTag, "buildTag");
        return new BaseParams(schemaId, metricGroupId, appVersion, buildTag);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BaseParams)) {
            return false;
        }
        BaseParams baseParams = (BaseParams) other;
        return Intrinsics.areEqual(this.schemaId, baseParams.schemaId) && Intrinsics.areEqual(this.metricGroupId, baseParams.metricGroupId) && Intrinsics.areEqual(this.appVersion, baseParams.appVersion) && Intrinsics.areEqual(this.buildTag, baseParams.buildTag);
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final String getBuildTag() {
        return this.buildTag;
    }

    public final String getMetricGroupId() {
        return this.metricGroupId;
    }

    public final String getSchemaId() {
        return this.schemaId;
    }

    public int hashCode() {
        return this.buildTag.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.schemaId.hashCode() * 31, 31, this.metricGroupId), 31, this.appVersion);
    }

    public String toString() {
        String str = this.schemaId;
        String str2 = this.metricGroupId;
        return C0742g$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("BaseParams(schemaId=", str, ", metricGroupId=", str2, ", appVersion="), this.appVersion, ", buildTag=", this.buildTag, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
