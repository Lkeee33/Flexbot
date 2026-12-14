package com.amazon.flex.scheduling.data.metrics.minerva.datasource;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import com.amazon.weblab.metrics.MetricConstants;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MinervaNetworkMetricMapper.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/amazon/flex/scheduling/data/metrics/minerva/datasource/NetworkSchema;", "", "appVersion", "", "buildTag", EzetapConstants.CODE, "latency", "operation", "successRate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAppVersion", "()Ljava/lang/String;", "getBuildTag", "getCode", "getLatency", "getOperation", "getSuccessRate", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NetworkSchema {
    public static final int $stable = 0;
    private final String appVersion;
    private final String buildTag;
    private final String code;
    private final String latency;
    private final String operation;
    private final String successRate;

    public NetworkSchema() {
        this(null, null, null, null, null, null, 63, null);
    }

    public NetworkSchema(String appVersion, String buildTag, String code, String latency, String operation, String successRate) {
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(buildTag, "buildTag");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(latency, "latency");
        Intrinsics.checkNotNullParameter(operation, "operation");
        Intrinsics.checkNotNullParameter(successRate, "successRate");
        this.appVersion = appVersion;
        this.buildTag = buildTag;
        this.code = code;
        this.latency = latency;
        this.operation = operation;
        this.successRate = successRate;
    }

    public /* synthetic */ NetworkSchema(String str, String str2, String str3, String str4, String str5, String str6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? MetricConstants.MetricKey.APP_VERSION : str, (i2 & 2) != 0 ? "BuildTag" : str2, (i2 & 4) != 0 ? MetricConstants.MetricKey.STATUS_CODE : str3, (i2 & 8) != 0 ? "Latency" : str4, (i2 & 16) != 0 ? MetricConstants.MetricKey.OPERATION : str5, (i2 & 32) != 0 ? "SuccessRate" : str6);
    }

    public static /* synthetic */ NetworkSchema copy$default(NetworkSchema networkSchema, String str, String str2, String str3, String str4, String str5, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = networkSchema.appVersion;
        }
        if ((i2 & 2) != 0) {
            str2 = networkSchema.buildTag;
        }
        if ((i2 & 4) != 0) {
            str3 = networkSchema.code;
        }
        if ((i2 & 8) != 0) {
            str4 = networkSchema.latency;
        }
        if ((i2 & 16) != 0) {
            str5 = networkSchema.operation;
        }
        if ((i2 & 32) != 0) {
            str6 = networkSchema.successRate;
        }
        String str7 = str5;
        String str8 = str6;
        return networkSchema.copy(str, str2, str3, str4, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBuildTag() {
        return this.buildTag;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLatency() {
        return this.latency;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOperation() {
        return this.operation;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSuccessRate() {
        return this.successRate;
    }

    public final NetworkSchema copy(String appVersion, String buildTag, String code, String latency, String operation, String successRate) {
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(buildTag, "buildTag");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(latency, "latency");
        Intrinsics.checkNotNullParameter(operation, "operation");
        Intrinsics.checkNotNullParameter(successRate, "successRate");
        return new NetworkSchema(appVersion, buildTag, code, latency, operation, successRate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NetworkSchema)) {
            return false;
        }
        NetworkSchema networkSchema = (NetworkSchema) other;
        return Intrinsics.areEqual(this.appVersion, networkSchema.appVersion) && Intrinsics.areEqual(this.buildTag, networkSchema.buildTag) && Intrinsics.areEqual(this.code, networkSchema.code) && Intrinsics.areEqual(this.latency, networkSchema.latency) && Intrinsics.areEqual(this.operation, networkSchema.operation) && Intrinsics.areEqual(this.successRate, networkSchema.successRate);
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final String getBuildTag() {
        return this.buildTag;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getLatency() {
        return this.latency;
    }

    public final String getOperation() {
        return this.operation;
    }

    public final String getSuccessRate() {
        return this.successRate;
    }

    public int hashCode() {
        return this.successRate.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.appVersion.hashCode() * 31, 31, this.buildTag), 31, this.code), 31, this.latency), 31, this.operation);
    }

    public String toString() {
        String str = this.appVersion;
        String str2 = this.buildTag;
        String str3 = this.code;
        String str4 = this.latency;
        String str5 = this.operation;
        String str6 = this.successRate;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("NetworkSchema(appVersion=", str, ", buildTag=", str2, ", code=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", latency=", str4, ", operation=");
        return C0742g$$ExternalSyntheticOutline0.m(sbM, str5, ", successRate=", str6, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
