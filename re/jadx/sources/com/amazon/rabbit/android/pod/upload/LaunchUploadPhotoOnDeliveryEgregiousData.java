package com.amazon.rabbit.android.pod.upload;

import a.D$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.instacheck.bric.imageprocessing.taskhandler.AppAuditModelScore;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LaunchUploadPhotoOnDeliveryShimContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bw\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010 \u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0004\b!\u0010\u0013J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0005HÀ\u0003¢\u0006\u0002\b#J\u0010\u0010$\u001a\u0004\u0018\u00010\u0005HÀ\u0003¢\u0006\u0002\b%J\u0010\u0010&\u001a\u0004\u0018\u00010\bHÀ\u0003¢\u0006\u0002\b'J\u0010\u0010(\u001a\u0004\u0018\u00010\u0005HÀ\u0003¢\u0006\u0002\b)J\u0010\u0010*\u001a\u0004\u0018\u00010\u0005HÀ\u0003¢\u0006\u0002\b+J\u0010\u0010,\u001a\u0004\u0018\u00010\bHÀ\u0003¢\u0006\u0002\b-J\u0010\u0010.\u001a\u0004\u0018\u00010\bHÀ\u0003¢\u0006\u0002\b/J\u0016\u00100\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÀ\u0003¢\u0006\u0002\b1J\u0080\u0001\u00102\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u00103J\u0014\u00104\u001a\u00020\u00032\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00106\u001a\u000207HÖ\u0081\u0004J\n\u00108\u001a\u00020\bHÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0016\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0016\u0010\f\u001a\u0004\u0018\u00010\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u001c\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u00069"}, d2 = {"Lcom/amazon/rabbit/android/pod/upload/LaunchUploadPhotoOnDeliveryEgregiousData;", "", "isInstacheckEgregiousEnabled", "", "modelScore", "", "modelInferenceTime", "modelDecision", "", "modelThreshold", "retakeCount", "modelVersion", "driverFeedbackKey", "modelScores", "", "Lcom/amazon/rabbit/android/instacheck/bric/imageprocessing/taskhandler/AppAuditModelScore;", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "isInstacheckEgregiousEnabled$RabbitAndroidStandardDelivery_release", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getModelScore$RabbitAndroidStandardDelivery_release", "()Ljava/lang/Number;", "getModelInferenceTime$RabbitAndroidStandardDelivery_release", "getModelDecision$RabbitAndroidStandardDelivery_release", "()Ljava/lang/String;", "getModelThreshold$RabbitAndroidStandardDelivery_release", "getRetakeCount$RabbitAndroidStandardDelivery_release", "getModelVersion$RabbitAndroidStandardDelivery_release", "getDriverFeedbackKey$RabbitAndroidStandardDelivery_release", "getModelScores$RabbitAndroidStandardDelivery_release", "()Ljava/util/List;", "component1", "component1$RabbitAndroidStandardDelivery_release", "component2", "component2$RabbitAndroidStandardDelivery_release", "component3", "component3$RabbitAndroidStandardDelivery_release", "component4", "component4$RabbitAndroidStandardDelivery_release", "component5", "component5$RabbitAndroidStandardDelivery_release", "component6", "component6$RabbitAndroidStandardDelivery_release", "component7", "component7$RabbitAndroidStandardDelivery_release", "component8", "component8$RabbitAndroidStandardDelivery_release", "component9", "component9$RabbitAndroidStandardDelivery_release", "copy", "(Ljava/lang/Boolean;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/amazon/rabbit/android/pod/upload/LaunchUploadPhotoOnDeliveryEgregiousData;", "equals", "other", "hashCode", "", "toString", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LaunchUploadPhotoOnDeliveryEgregiousData {
    private final String driverFeedbackKey;
    private final Boolean isInstacheckEgregiousEnabled;
    private final String modelDecision;
    private final Number modelInferenceTime;
    private final Number modelScore;
    private final List<AppAuditModelScore> modelScores;
    private final Number modelThreshold;
    private final String modelVersion;
    private final Number retakeCount;

    public LaunchUploadPhotoOnDeliveryEgregiousData(Boolean bool, Number number, Number number2, String str, Number number3, Number number4, String str2, String str3, List<AppAuditModelScore> list) {
        this.isInstacheckEgregiousEnabled = bool;
        this.modelScore = number;
        this.modelInferenceTime = number2;
        this.modelDecision = str;
        this.modelThreshold = number3;
        this.retakeCount = number4;
        this.modelVersion = str2;
        this.driverFeedbackKey = str3;
        this.modelScores = list;
    }

    public /* synthetic */ LaunchUploadPhotoOnDeliveryEgregiousData(Boolean bool, Number number, Number number2, String str, Number number3, Number number4, String str2, String str3, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(bool, (i2 & 2) != 0 ? null : number, (i2 & 4) != 0 ? null : number2, (i2 & 8) != 0 ? null : str, (i2 & 16) != 0 ? null : number3, (i2 & 32) != 0 ? null : number4, (i2 & 64) != 0 ? null : str2, (i2 & 128) != 0 ? null : str3, (i2 & 256) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LaunchUploadPhotoOnDeliveryEgregiousData copy$default(LaunchUploadPhotoOnDeliveryEgregiousData launchUploadPhotoOnDeliveryEgregiousData, Boolean bool, Number number, Number number2, String str, Number number3, Number number4, String str2, String str3, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            bool = launchUploadPhotoOnDeliveryEgregiousData.isInstacheckEgregiousEnabled;
        }
        if ((i2 & 2) != 0) {
            number = launchUploadPhotoOnDeliveryEgregiousData.modelScore;
        }
        if ((i2 & 4) != 0) {
            number2 = launchUploadPhotoOnDeliveryEgregiousData.modelInferenceTime;
        }
        if ((i2 & 8) != 0) {
            str = launchUploadPhotoOnDeliveryEgregiousData.modelDecision;
        }
        if ((i2 & 16) != 0) {
            number3 = launchUploadPhotoOnDeliveryEgregiousData.modelThreshold;
        }
        if ((i2 & 32) != 0) {
            number4 = launchUploadPhotoOnDeliveryEgregiousData.retakeCount;
        }
        if ((i2 & 64) != 0) {
            str2 = launchUploadPhotoOnDeliveryEgregiousData.modelVersion;
        }
        if ((i2 & 128) != 0) {
            str3 = launchUploadPhotoOnDeliveryEgregiousData.driverFeedbackKey;
        }
        if ((i2 & 256) != 0) {
            list = launchUploadPhotoOnDeliveryEgregiousData.modelScores;
        }
        String str4 = str3;
        List list2 = list;
        Number number5 = number4;
        String str5 = str2;
        Number number6 = number3;
        Number number7 = number2;
        return launchUploadPhotoOnDeliveryEgregiousData.copy(bool, number, number7, str, number6, number5, str5, str4, list2);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidStandardDelivery_release, reason: from getter */
    public final Boolean getIsInstacheckEgregiousEnabled() {
        return this.isInstacheckEgregiousEnabled;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidStandardDelivery_release, reason: from getter */
    public final Number getModelScore() {
        return this.modelScore;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidStandardDelivery_release, reason: from getter */
    public final Number getModelInferenceTime() {
        return this.modelInferenceTime;
    }

    /* JADX INFO: renamed from: component4$RabbitAndroidStandardDelivery_release, reason: from getter */
    public final String getModelDecision() {
        return this.modelDecision;
    }

    /* JADX INFO: renamed from: component5$RabbitAndroidStandardDelivery_release, reason: from getter */
    public final Number getModelThreshold() {
        return this.modelThreshold;
    }

    /* JADX INFO: renamed from: component6$RabbitAndroidStandardDelivery_release, reason: from getter */
    public final Number getRetakeCount() {
        return this.retakeCount;
    }

    /* JADX INFO: renamed from: component7$RabbitAndroidStandardDelivery_release, reason: from getter */
    public final String getModelVersion() {
        return this.modelVersion;
    }

    /* JADX INFO: renamed from: component8$RabbitAndroidStandardDelivery_release, reason: from getter */
    public final String getDriverFeedbackKey() {
        return this.driverFeedbackKey;
    }

    public final List<AppAuditModelScore> component9$RabbitAndroidStandardDelivery_release() {
        return this.modelScores;
    }

    public final LaunchUploadPhotoOnDeliveryEgregiousData copy(Boolean isInstacheckEgregiousEnabled, Number modelScore, Number modelInferenceTime, String modelDecision, Number modelThreshold, Number retakeCount, String modelVersion, String driverFeedbackKey, List<AppAuditModelScore> modelScores) {
        return new LaunchUploadPhotoOnDeliveryEgregiousData(isInstacheckEgregiousEnabled, modelScore, modelInferenceTime, modelDecision, modelThreshold, retakeCount, modelVersion, driverFeedbackKey, modelScores);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LaunchUploadPhotoOnDeliveryEgregiousData)) {
            return false;
        }
        LaunchUploadPhotoOnDeliveryEgregiousData launchUploadPhotoOnDeliveryEgregiousData = (LaunchUploadPhotoOnDeliveryEgregiousData) other;
        return Intrinsics.areEqual(this.isInstacheckEgregiousEnabled, launchUploadPhotoOnDeliveryEgregiousData.isInstacheckEgregiousEnabled) && Intrinsics.areEqual(this.modelScore, launchUploadPhotoOnDeliveryEgregiousData.modelScore) && Intrinsics.areEqual(this.modelInferenceTime, launchUploadPhotoOnDeliveryEgregiousData.modelInferenceTime) && Intrinsics.areEqual(this.modelDecision, launchUploadPhotoOnDeliveryEgregiousData.modelDecision) && Intrinsics.areEqual(this.modelThreshold, launchUploadPhotoOnDeliveryEgregiousData.modelThreshold) && Intrinsics.areEqual(this.retakeCount, launchUploadPhotoOnDeliveryEgregiousData.retakeCount) && Intrinsics.areEqual(this.modelVersion, launchUploadPhotoOnDeliveryEgregiousData.modelVersion) && Intrinsics.areEqual(this.driverFeedbackKey, launchUploadPhotoOnDeliveryEgregiousData.driverFeedbackKey) && Intrinsics.areEqual(this.modelScores, launchUploadPhotoOnDeliveryEgregiousData.modelScores);
    }

    public final String getDriverFeedbackKey$RabbitAndroidStandardDelivery_release() {
        return this.driverFeedbackKey;
    }

    public final String getModelDecision$RabbitAndroidStandardDelivery_release() {
        return this.modelDecision;
    }

    public final Number getModelInferenceTime$RabbitAndroidStandardDelivery_release() {
        return this.modelInferenceTime;
    }

    public final Number getModelScore$RabbitAndroidStandardDelivery_release() {
        return this.modelScore;
    }

    public final List<AppAuditModelScore> getModelScores$RabbitAndroidStandardDelivery_release() {
        return this.modelScores;
    }

    public final Number getModelThreshold$RabbitAndroidStandardDelivery_release() {
        return this.modelThreshold;
    }

    public final String getModelVersion$RabbitAndroidStandardDelivery_release() {
        return this.modelVersion;
    }

    public final Number getRetakeCount$RabbitAndroidStandardDelivery_release() {
        return this.retakeCount;
    }

    public int hashCode() {
        Boolean bool = this.isInstacheckEgregiousEnabled;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Number number = this.modelScore;
        int iHashCode2 = (iHashCode + (number == null ? 0 : number.hashCode())) * 31;
        Number number2 = this.modelInferenceTime;
        int iHashCode3 = (iHashCode2 + (number2 == null ? 0 : number2.hashCode())) * 31;
        String str = this.modelDecision;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Number number3 = this.modelThreshold;
        int iHashCode5 = (iHashCode4 + (number3 == null ? 0 : number3.hashCode())) * 31;
        Number number4 = this.retakeCount;
        int iHashCode6 = (iHashCode5 + (number4 == null ? 0 : number4.hashCode())) * 31;
        String str2 = this.modelVersion;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.driverFeedbackKey;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<AppAuditModelScore> list = this.modelScores;
        return iHashCode8 + (list != null ? list.hashCode() : 0);
    }

    public final Boolean isInstacheckEgregiousEnabled$RabbitAndroidStandardDelivery_release() {
        return this.isInstacheckEgregiousEnabled;
    }

    public String toString() {
        Boolean bool = this.isInstacheckEgregiousEnabled;
        Number number = this.modelScore;
        Number number2 = this.modelInferenceTime;
        String str = this.modelDecision;
        Number number3 = this.modelThreshold;
        Number number4 = this.retakeCount;
        String str2 = this.modelVersion;
        String str3 = this.driverFeedbackKey;
        List<AppAuditModelScore> list = this.modelScores;
        StringBuilder sb = new StringBuilder("LaunchUploadPhotoOnDeliveryEgregiousData(isInstacheckEgregiousEnabled=");
        sb.append(bool);
        sb.append(", modelScore=");
        sb.append(number);
        sb.append(", modelInferenceTime=");
        sb.append(number2);
        sb.append(", modelDecision=");
        sb.append(str);
        sb.append(", modelThreshold=");
        sb.append(number3);
        sb.append(", retakeCount=");
        sb.append(number4);
        sb.append(", modelVersion=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str2, ", driverFeedbackKey=", str3, ", modelScores=");
        return D$$ExternalSyntheticOutline0.m(sb, list, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
