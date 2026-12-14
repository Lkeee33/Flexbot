package com.amazon.rabbit.android.pod.upload;

import a.Z$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.instacheck.bric.imageprocessing.taskhandler.AppAuditModelScore;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LaunchUploadPhotoOnDeliveryShimInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J_\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00052\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0001J\u0014\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010'\u001a\u00020(HÖ\u0081\u0004J\n\u0010)\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006*"}, d2 = {"Lcom/amazon/rabbit/android/pod/upload/UploadPhotoInstacheckResult;", "", "instacheckModelScore", "", "instacheckModelDecision", "", "instacheckModelThreshold", "instacheckModelLatency", "driverFeedback", "instacheckRetakeCount", "instacheckModelVersion", "modelScores", "", "Lcom/amazon/rabbit/android/instacheck/bric/imageprocessing/taskhandler/AppAuditModelScore;", "<init>", "(Ljava/lang/Number;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/String;Ljava/util/List;)V", "getInstacheckModelScore", "()Ljava/lang/Number;", "getInstacheckModelDecision", "()Ljava/lang/String;", "getInstacheckModelThreshold", "getInstacheckModelLatency", "getDriverFeedback", "getInstacheckRetakeCount", "getInstacheckModelVersion", "getModelScores", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UploadPhotoInstacheckResult {
    private final String driverFeedback;
    private final String instacheckModelDecision;
    private final Number instacheckModelLatency;
    private final Number instacheckModelScore;
    private final Number instacheckModelThreshold;
    private final String instacheckModelVersion;
    private final Number instacheckRetakeCount;
    private final List<AppAuditModelScore> modelScores;

    public UploadPhotoInstacheckResult(Number instacheckModelScore, String instacheckModelDecision, Number instacheckModelThreshold, Number instacheckModelLatency, String driverFeedback, Number instacheckRetakeCount, String instacheckModelVersion, List<AppAuditModelScore> modelScores) {
        Intrinsics.checkNotNullParameter(instacheckModelScore, "instacheckModelScore");
        Intrinsics.checkNotNullParameter(instacheckModelDecision, "instacheckModelDecision");
        Intrinsics.checkNotNullParameter(instacheckModelThreshold, "instacheckModelThreshold");
        Intrinsics.checkNotNullParameter(instacheckModelLatency, "instacheckModelLatency");
        Intrinsics.checkNotNullParameter(driverFeedback, "driverFeedback");
        Intrinsics.checkNotNullParameter(instacheckRetakeCount, "instacheckRetakeCount");
        Intrinsics.checkNotNullParameter(instacheckModelVersion, "instacheckModelVersion");
        Intrinsics.checkNotNullParameter(modelScores, "modelScores");
        this.instacheckModelScore = instacheckModelScore;
        this.instacheckModelDecision = instacheckModelDecision;
        this.instacheckModelThreshold = instacheckModelThreshold;
        this.instacheckModelLatency = instacheckModelLatency;
        this.driverFeedback = driverFeedback;
        this.instacheckRetakeCount = instacheckRetakeCount;
        this.instacheckModelVersion = instacheckModelVersion;
        this.modelScores = modelScores;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UploadPhotoInstacheckResult copy$default(UploadPhotoInstacheckResult uploadPhotoInstacheckResult, Number number, String str, Number number2, Number number3, String str2, Number number4, String str3, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            number = uploadPhotoInstacheckResult.instacheckModelScore;
        }
        if ((i2 & 2) != 0) {
            str = uploadPhotoInstacheckResult.instacheckModelDecision;
        }
        if ((i2 & 4) != 0) {
            number2 = uploadPhotoInstacheckResult.instacheckModelThreshold;
        }
        if ((i2 & 8) != 0) {
            number3 = uploadPhotoInstacheckResult.instacheckModelLatency;
        }
        if ((i2 & 16) != 0) {
            str2 = uploadPhotoInstacheckResult.driverFeedback;
        }
        if ((i2 & 32) != 0) {
            number4 = uploadPhotoInstacheckResult.instacheckRetakeCount;
        }
        if ((i2 & 64) != 0) {
            str3 = uploadPhotoInstacheckResult.instacheckModelVersion;
        }
        if ((i2 & 128) != 0) {
            list = uploadPhotoInstacheckResult.modelScores;
        }
        String str4 = str3;
        List list2 = list;
        String str5 = str2;
        Number number5 = number4;
        return uploadPhotoInstacheckResult.copy(number, str, number2, number3, str5, number5, str4, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Number getInstacheckModelScore() {
        return this.instacheckModelScore;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getInstacheckModelDecision() {
        return this.instacheckModelDecision;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Number getInstacheckModelThreshold() {
        return this.instacheckModelThreshold;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Number getInstacheckModelLatency() {
        return this.instacheckModelLatency;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDriverFeedback() {
        return this.driverFeedback;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Number getInstacheckRetakeCount() {
        return this.instacheckRetakeCount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getInstacheckModelVersion() {
        return this.instacheckModelVersion;
    }

    public final List<AppAuditModelScore> component8() {
        return this.modelScores;
    }

    public final UploadPhotoInstacheckResult copy(Number instacheckModelScore, String instacheckModelDecision, Number instacheckModelThreshold, Number instacheckModelLatency, String driverFeedback, Number instacheckRetakeCount, String instacheckModelVersion, List<AppAuditModelScore> modelScores) {
        Intrinsics.checkNotNullParameter(instacheckModelScore, "instacheckModelScore");
        Intrinsics.checkNotNullParameter(instacheckModelDecision, "instacheckModelDecision");
        Intrinsics.checkNotNullParameter(instacheckModelThreshold, "instacheckModelThreshold");
        Intrinsics.checkNotNullParameter(instacheckModelLatency, "instacheckModelLatency");
        Intrinsics.checkNotNullParameter(driverFeedback, "driverFeedback");
        Intrinsics.checkNotNullParameter(instacheckRetakeCount, "instacheckRetakeCount");
        Intrinsics.checkNotNullParameter(instacheckModelVersion, "instacheckModelVersion");
        Intrinsics.checkNotNullParameter(modelScores, "modelScores");
        return new UploadPhotoInstacheckResult(instacheckModelScore, instacheckModelDecision, instacheckModelThreshold, instacheckModelLatency, driverFeedback, instacheckRetakeCount, instacheckModelVersion, modelScores);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UploadPhotoInstacheckResult)) {
            return false;
        }
        UploadPhotoInstacheckResult uploadPhotoInstacheckResult = (UploadPhotoInstacheckResult) other;
        return Intrinsics.areEqual(this.instacheckModelScore, uploadPhotoInstacheckResult.instacheckModelScore) && Intrinsics.areEqual(this.instacheckModelDecision, uploadPhotoInstacheckResult.instacheckModelDecision) && Intrinsics.areEqual(this.instacheckModelThreshold, uploadPhotoInstacheckResult.instacheckModelThreshold) && Intrinsics.areEqual(this.instacheckModelLatency, uploadPhotoInstacheckResult.instacheckModelLatency) && Intrinsics.areEqual(this.driverFeedback, uploadPhotoInstacheckResult.driverFeedback) && Intrinsics.areEqual(this.instacheckRetakeCount, uploadPhotoInstacheckResult.instacheckRetakeCount) && Intrinsics.areEqual(this.instacheckModelVersion, uploadPhotoInstacheckResult.instacheckModelVersion) && Intrinsics.areEqual(this.modelScores, uploadPhotoInstacheckResult.modelScores);
    }

    public final String getDriverFeedback() {
        return this.driverFeedback;
    }

    public final String getInstacheckModelDecision() {
        return this.instacheckModelDecision;
    }

    public final Number getInstacheckModelLatency() {
        return this.instacheckModelLatency;
    }

    public final Number getInstacheckModelScore() {
        return this.instacheckModelScore;
    }

    public final Number getInstacheckModelThreshold() {
        return this.instacheckModelThreshold;
    }

    public final String getInstacheckModelVersion() {
        return this.instacheckModelVersion;
    }

    public final Number getInstacheckRetakeCount() {
        return this.instacheckRetakeCount;
    }

    public final List<AppAuditModelScore> getModelScores() {
        return this.modelScores;
    }

    public int hashCode() {
        return this.modelScores.hashCode() + c$$ExternalSyntheticOutline0.m((this.instacheckRetakeCount.hashCode() + c$$ExternalSyntheticOutline0.m((this.instacheckModelLatency.hashCode() + ((this.instacheckModelThreshold.hashCode() + c$$ExternalSyntheticOutline0.m(this.instacheckModelScore.hashCode() * 31, 31, this.instacheckModelDecision)) * 31)) * 31, 31, this.driverFeedback)) * 31, 31, this.instacheckModelVersion);
    }

    public String toString() {
        Number number = this.instacheckModelScore;
        String str = this.instacheckModelDecision;
        Number number2 = this.instacheckModelThreshold;
        Number number3 = this.instacheckModelLatency;
        String str2 = this.driverFeedback;
        Number number4 = this.instacheckRetakeCount;
        String str3 = this.instacheckModelVersion;
        List<AppAuditModelScore> list = this.modelScores;
        StringBuilder sb = new StringBuilder("UploadPhotoInstacheckResult(instacheckModelScore=");
        sb.append(number);
        sb.append(", instacheckModelDecision=");
        sb.append(str);
        sb.append(", instacheckModelThreshold=");
        sb.append(number2);
        sb.append(", instacheckModelLatency=");
        sb.append(number3);
        sb.append(", driverFeedback=");
        sb.append(str2);
        sb.append(", instacheckRetakeCount=");
        sb.append(number4);
        sb.append(", instacheckModelVersion=");
        return Z$$ExternalSyntheticOutline0.m(str3, ", modelScores=", CrashDetailKeys.CLOSED_PARENTHESIS, sb, list);
    }
}
