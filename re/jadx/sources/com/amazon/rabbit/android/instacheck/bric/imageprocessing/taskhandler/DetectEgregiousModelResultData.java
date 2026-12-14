package com.amazon.rabbit.android.instacheck.bric.imageprocessing.taskhandler;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DetectEgregiousImageProcessingTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J>\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0007HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/android/instacheck/bric/imageprocessing/taskhandler/DetectEgregiousModelResultData;", "", "modelConfidenceValue", "", "modelInferenceDuration", "", "modelDecision", "", "modelVersion", "<init>", "(Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V", "getModelConfidenceValue", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getModelInferenceDuration", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getModelDecision", "()Ljava/lang/String;", "getModelVersion", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)Lcom/amazon/rabbit/android/instacheck/bric/imageprocessing/taskhandler/DetectEgregiousModelResultData;", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DetectEgregiousModelResultData {
    private final Double modelConfidenceValue;
    private final String modelDecision;
    private final Long modelInferenceDuration;
    private final String modelVersion;

    public DetectEgregiousModelResultData(Double d2, Long l2, String str, String str2) {
        this.modelConfidenceValue = d2;
        this.modelInferenceDuration = l2;
        this.modelDecision = str;
        this.modelVersion = str2;
    }

    public static /* synthetic */ DetectEgregiousModelResultData copy$default(DetectEgregiousModelResultData detectEgregiousModelResultData, Double d2, Long l2, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d2 = detectEgregiousModelResultData.modelConfidenceValue;
        }
        if ((i2 & 2) != 0) {
            l2 = detectEgregiousModelResultData.modelInferenceDuration;
        }
        if ((i2 & 4) != 0) {
            str = detectEgregiousModelResultData.modelDecision;
        }
        if ((i2 & 8) != 0) {
            str2 = detectEgregiousModelResultData.modelVersion;
        }
        return detectEgregiousModelResultData.copy(d2, l2, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getModelConfidenceValue() {
        return this.modelConfidenceValue;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getModelInferenceDuration() {
        return this.modelInferenceDuration;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getModelDecision() {
        return this.modelDecision;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getModelVersion() {
        return this.modelVersion;
    }

    public final DetectEgregiousModelResultData copy(Double modelConfidenceValue, Long modelInferenceDuration, String modelDecision, String modelVersion) {
        return new DetectEgregiousModelResultData(modelConfidenceValue, modelInferenceDuration, modelDecision, modelVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetectEgregiousModelResultData)) {
            return false;
        }
        DetectEgregiousModelResultData detectEgregiousModelResultData = (DetectEgregiousModelResultData) other;
        return Intrinsics.areEqual((Object) this.modelConfidenceValue, (Object) detectEgregiousModelResultData.modelConfidenceValue) && Intrinsics.areEqual(this.modelInferenceDuration, detectEgregiousModelResultData.modelInferenceDuration) && Intrinsics.areEqual(this.modelDecision, detectEgregiousModelResultData.modelDecision) && Intrinsics.areEqual(this.modelVersion, detectEgregiousModelResultData.modelVersion);
    }

    public final Double getModelConfidenceValue() {
        return this.modelConfidenceValue;
    }

    public final String getModelDecision() {
        return this.modelDecision;
    }

    public final Long getModelInferenceDuration() {
        return this.modelInferenceDuration;
    }

    public final String getModelVersion() {
        return this.modelVersion;
    }

    public int hashCode() {
        Double d2 = this.modelConfidenceValue;
        int iHashCode = (d2 == null ? 0 : d2.hashCode()) * 31;
        Long l2 = this.modelInferenceDuration;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.modelDecision;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.modelVersion;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        Double d2 = this.modelConfidenceValue;
        Long l2 = this.modelInferenceDuration;
        String str = this.modelDecision;
        String str2 = this.modelVersion;
        StringBuilder sb = new StringBuilder("DetectEgregiousModelResultData(modelConfidenceValue=");
        sb.append(d2);
        sb.append(", modelInferenceDuration=");
        sb.append(l2);
        sb.append(", modelDecision=");
        return C0742g$$ExternalSyntheticOutline0.m(sb, str, ", modelVersion=", str2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
