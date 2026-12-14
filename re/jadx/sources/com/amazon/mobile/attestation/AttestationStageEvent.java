package com.amazon.mobile.attestation;

import a.J$$ExternalSyntheticOutline0;
import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
import androidx.compose.material.SwipeToDismissKt$$ExternalSyntheticLambda0;
import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import com.amazon.switchyard.mads.sdk.MadsConstants;
import com.amazonaws.services.s3.internal.Constants;
import com.google.android.datatransport.runtime.TransportImpl$$ExternalSyntheticLambda0;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt$$ExternalSyntheticOutline1;

/* JADX INFO: compiled from: AttestationStageEvent.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010$\n\u0002\b4\b\u0086\b\u0018\u0000 J2\u00020\u0001:\u0001JBË\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\t\u0012\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0005HÆ\u0003J\u0010\u00106\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u000b\u00107\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010:\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010&J\u0010\u0010;\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010&J\u000b\u0010<\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010>\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010&J\u000b\u0010?\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0017\u0010C\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0017HÆ\u0003JÖ\u0001\u0010D\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\t2\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0017HÆ\u0001¢\u0006\u0002\u0010EJ\u0014\u0010F\u001a\u00020\u00052\b\u0010G\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010H\u001a\u00020\rHÖ\u0081\u0004J\n\u0010I\u001a\u00020\tHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\"R\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010'\u001a\u0004\b%\u0010&R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010'\u001a\u0004\b(\u0010&R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\"R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\"R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010'\u001a\u0004\b+\u0010&R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\"R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\"R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\"R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\"R\u001f\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0013\u00102\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b3\u0010\"¨\u0006K"}, d2 = {"Lcom/amazon/mobile/attestation/AttestationStageEvent;", "", "stage", "Lcom/amazon/mobile/attestation/AttestationMetricKeys;", "success", "", MadsConstants.DURATION_MS, "", "failureReason", "", Constants.URL_ENCODING, "version", "status", "", EzetapConstants.CODE, "errorType", "reasonCode", "retryCount", "actionSource", "configKey", "configValue", "keystoreType", "flags", "", "<init>", "(Lcom/amazon/mobile/attestation/AttestationMetricKeys;ZLjava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getStage", "()Lcom/amazon/mobile/attestation/AttestationMetricKeys;", "getSuccess", "()Z", "getDurationMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getFailureReason", "()Ljava/lang/String;", "getUrl", "getVersion", "getStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCode", "getErrorType", "getReasonCode", "getRetryCount", "getActionSource", "getConfigKey", "getConfigValue", "getKeystoreType", "getFlags", "()Ljava/util/Map;", MetricsConstants.DESCRIPTION, "getDescription", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "(Lcom/amazon/mobile/attestation/AttestationMetricKeys;ZLjava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lcom/amazon/mobile/attestation/AttestationStageEvent;", "equals", "other", "hashCode", "toString", "Companion", "AppAttestation-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AttestationStageEvent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String actionSource;
    private final Integer code;
    private final String configKey;
    private final String configValue;
    private final Long durationMs;
    private final String errorType;
    private final String failureReason;
    private final Map<String, Object> flags;
    private final String keystoreType;
    private final String reasonCode;
    private final Integer retryCount;
    private final AttestationMetricKeys stage;
    private final Integer status;
    private final boolean success;
    private final String url;
    private final String version;

    /* JADX INFO: compiled from: AttestationStageEvent.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007H\u0000¢\u0006\u0002\b\bJ\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0002¨\u0006\u000b"}, d2 = {"Lcom/amazon/mobile/attestation/AttestationStageEvent$Companion;", "", "<init>", "()V", "formatDescription", "", "flags", "", "formatDescription$AppAttestation_Android_release", "sanitize", "value", "AppAttestation-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence formatDescription$lambda$1(Map.Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "<destruct>");
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            Companion companion = AttestationStageEvent.INSTANCE;
            return Exif$$ExternalSyntheticOutline0.m(companion.sanitize(str), "=", companion.sanitize(String.valueOf(value)));
        }

        private final String sanitize(String value) {
            return StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(value, ';', '_', false, 4, (Object) null), '=', '_', false, 4, (Object) null);
        }

        public final String formatDescription$AppAttestation_Android_release(Map<String, ? extends Object> flags) throws IOException {
            Intrinsics.checkNotNullParameter(flags, "flags");
            Set<Map.Entry<String, ? extends Object>> setEntrySet = flags.entrySet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : setEntrySet) {
                if (((Map.Entry) obj).getValue() != null) {
                    arrayList.add(obj);
                }
            }
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, ";", null, null, 0, null, new SwipeToDismissKt$$ExternalSyntheticLambda0(3), 30, null);
            if (strJoinToString$default.length() == 0) {
                return null;
            }
            return strJoinToString$default;
        }
    }

    public AttestationStageEvent(AttestationMetricKeys stage, boolean z2, Long l2, String str, String str2, String str3, Integer num, Integer num2, String str4, String str5, Integer num3, String str6, String str7, String str8, String str9, Map<String, ? extends Object> flags) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(flags, "flags");
        this.stage = stage;
        this.success = z2;
        this.durationMs = l2;
        this.failureReason = str;
        this.url = str2;
        this.version = str3;
        this.status = num;
        this.code = num2;
        this.errorType = str4;
        this.reasonCode = str5;
        this.retryCount = num3;
        this.actionSource = str6;
        this.configKey = str7;
        this.configValue = str8;
        this.keystoreType = str9;
        this.flags = flags;
    }

    public /* synthetic */ AttestationStageEvent(AttestationMetricKeys attestationMetricKeys, boolean z2, Long l2, String str, String str2, String str3, Integer num, Integer num2, String str4, String str5, Integer num3, String str6, String str7, String str8, String str9, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(attestationMetricKeys, z2, (i2 & 4) != 0 ? null : l2, (i2 & 8) != 0 ? null : str, (i2 & 16) != 0 ? null : str2, (i2 & 32) != 0 ? null : str3, (i2 & 64) != 0 ? null : num, (i2 & 128) != 0 ? null : num2, (i2 & 256) != 0 ? null : str4, (i2 & 512) != 0 ? null : str5, (i2 & 1024) != 0 ? null : num3, (i2 & 2048) != 0 ? null : str6, (i2 & 4096) != 0 ? null : str7, (i2 & 8192) != 0 ? null : str8, (i2 & 16384) != 0 ? null : str9, (i2 & 32768) != 0 ? MapsKt__MapsKt.emptyMap() : map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AttestationStageEvent copy$default(AttestationStageEvent attestationStageEvent, AttestationMetricKeys attestationMetricKeys, boolean z2, Long l2, String str, String str2, String str3, Integer num, Integer num2, String str4, String str5, Integer num3, String str6, String str7, String str8, String str9, Map map, int i2, Object obj) {
        return attestationStageEvent.copy((i2 & 1) != 0 ? attestationStageEvent.stage : attestationMetricKeys, (i2 & 2) != 0 ? attestationStageEvent.success : z2, (i2 & 4) != 0 ? attestationStageEvent.durationMs : l2, (i2 & 8) != 0 ? attestationStageEvent.failureReason : str, (i2 & 16) != 0 ? attestationStageEvent.url : str2, (i2 & 32) != 0 ? attestationStageEvent.version : str3, (i2 & 64) != 0 ? attestationStageEvent.status : num, (i2 & 128) != 0 ? attestationStageEvent.code : num2, (i2 & 256) != 0 ? attestationStageEvent.errorType : str4, (i2 & 512) != 0 ? attestationStageEvent.reasonCode : str5, (i2 & 1024) != 0 ? attestationStageEvent.retryCount : num3, (i2 & 2048) != 0 ? attestationStageEvent.actionSource : str6, (i2 & 4096) != 0 ? attestationStageEvent.configKey : str7, (i2 & 8192) != 0 ? attestationStageEvent.configValue : str8, (i2 & 16384) != 0 ? attestationStageEvent.keystoreType : str9, (i2 & 32768) != 0 ? attestationStageEvent.flags : map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AttestationMetricKeys getStage() {
        return this.stage;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getReasonCode() {
        return this.reasonCode;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Integer getRetryCount() {
        return this.retryCount;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getActionSource() {
        return this.actionSource;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getConfigKey() {
        return this.configKey;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getConfigValue() {
        return this.configValue;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getKeystoreType() {
        return this.keystoreType;
    }

    public final Map<String, Object> component16() {
        return this.flags;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getDurationMs() {
        return this.durationMs;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFailureReason() {
        return this.failureReason;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getErrorType() {
        return this.errorType;
    }

    public final AttestationStageEvent copy(AttestationMetricKeys stage, boolean success, Long durationMs, String failureReason, String url, String version, Integer status, Integer code, String errorType, String reasonCode, Integer retryCount, String actionSource, String configKey, String configValue, String keystoreType, Map<String, ? extends Object> flags) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(flags, "flags");
        return new AttestationStageEvent(stage, success, durationMs, failureReason, url, version, status, code, errorType, reasonCode, retryCount, actionSource, configKey, configValue, keystoreType, flags);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AttestationStageEvent)) {
            return false;
        }
        AttestationStageEvent attestationStageEvent = (AttestationStageEvent) other;
        return this.stage == attestationStageEvent.stage && this.success == attestationStageEvent.success && Intrinsics.areEqual(this.durationMs, attestationStageEvent.durationMs) && Intrinsics.areEqual(this.failureReason, attestationStageEvent.failureReason) && Intrinsics.areEqual(this.url, attestationStageEvent.url) && Intrinsics.areEqual(this.version, attestationStageEvent.version) && Intrinsics.areEqual(this.status, attestationStageEvent.status) && Intrinsics.areEqual(this.code, attestationStageEvent.code) && Intrinsics.areEqual(this.errorType, attestationStageEvent.errorType) && Intrinsics.areEqual(this.reasonCode, attestationStageEvent.reasonCode) && Intrinsics.areEqual(this.retryCount, attestationStageEvent.retryCount) && Intrinsics.areEqual(this.actionSource, attestationStageEvent.actionSource) && Intrinsics.areEqual(this.configKey, attestationStageEvent.configKey) && Intrinsics.areEqual(this.configValue, attestationStageEvent.configValue) && Intrinsics.areEqual(this.keystoreType, attestationStageEvent.keystoreType) && Intrinsics.areEqual(this.flags, attestationStageEvent.flags);
    }

    public final String getActionSource() {
        return this.actionSource;
    }

    public final Integer getCode() {
        return this.code;
    }

    public final String getConfigKey() {
        return this.configKey;
    }

    public final String getConfigValue() {
        return this.configValue;
    }

    public final String getDescription() {
        return INSTANCE.formatDescription$AppAttestation_Android_release(this.flags);
    }

    public final Long getDurationMs() {
        return this.durationMs;
    }

    public final String getErrorType() {
        return this.errorType;
    }

    public final String getFailureReason() {
        return this.failureReason;
    }

    public final Map<String, Object> getFlags() {
        return this.flags;
    }

    public final String getKeystoreType() {
        return this.keystoreType;
    }

    public final String getReasonCode() {
        return this.reasonCode;
    }

    public final Integer getRetryCount() {
        return this.retryCount;
    }

    public final AttestationMetricKeys getStage() {
        return this.stage;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        int iM = J$$ExternalSyntheticOutline0.m(this.stage.hashCode() * 31, 31, this.success);
        Long l2 = this.durationMs;
        int iHashCode = (iM + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.failureReason;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.url;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.version;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.status;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.code;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str4 = this.errorType;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.reasonCode;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num3 = this.retryCount;
        int iHashCode9 = (iHashCode8 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str6 = this.actionSource;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.configKey;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.configValue;
        int iHashCode12 = (iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.keystoreType;
        return this.flags.hashCode() + ((iHashCode12 + (str9 != null ? str9.hashCode() : 0)) * 31);
    }

    public String toString() {
        AttestationMetricKeys attestationMetricKeys = this.stage;
        boolean z2 = this.success;
        Long l2 = this.durationMs;
        String str = this.failureReason;
        String str2 = this.url;
        String str3 = this.version;
        Integer num = this.status;
        Integer num2 = this.code;
        String str4 = this.errorType;
        String str5 = this.reasonCode;
        Integer num3 = this.retryCount;
        String str6 = this.actionSource;
        String str7 = this.configKey;
        String str8 = this.configValue;
        String str9 = this.keystoreType;
        Map<String, Object> map = this.flags;
        StringBuilder sb = new StringBuilder("AttestationStageEvent(stage=");
        sb.append(attestationMetricKeys);
        sb.append(", success=");
        sb.append(z2);
        sb.append(", durationMs=");
        StringsKt__StringsKt$$ExternalSyntheticOutline1.m(sb, l2, ", failureReason=", str, ", url=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str2, ", version=", str3, ", status=");
        Util$$ExternalSyntheticOutline0.m(sb, num, ", code=", num2, ", errorType=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str4, ", reasonCode=", str5, ", retryCount=");
        TransportImpl$$ExternalSyntheticLambda0.m(num3, ", actionSource=", str6, ", configKey=", sb);
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str7, ", configValue=", str8, ", keystoreType=");
        sb.append(str9);
        sb.append(", flags=");
        sb.append(map);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
