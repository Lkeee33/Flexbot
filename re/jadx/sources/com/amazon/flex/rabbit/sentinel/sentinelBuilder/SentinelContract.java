package com.amazon.flex.rabbit.sentinel.sentinelBuilder;

import a.B$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.rabbit.sentinel.model.DeviceTaskStatus;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.android.datatransport.runtime.TransportImpl$$ExternalSyntheticLambda0;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SentinelContract.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\u0010\u0010&\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u000eHÆ\u0003Jt\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010*J\u0014\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010.\u001a\u00020\bHÖ\u0081\u0004J\n\u0010/\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u00060"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/sentinelBuilder/SentinelContract;", "", "title", "", "directions", "photoTips", "", "requiredWidth", "", "requiredHeight", "faceDetectionTimeLimitBeforeFallbackSeconds", "autoSelfieRetriesBeforeFallback", "selfieCaptureType", "deviceTaskStatus", "Lcom/amazon/flex/rabbit/sentinel/model/DeviceTaskStatus;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;IIILjava/lang/Integer;Ljava/lang/String;Lcom/amazon/flex/rabbit/sentinel/model/DeviceTaskStatus;)V", "getTitle", "()Ljava/lang/String;", "getDirections", "getPhotoTips", "()Ljava/util/List;", "getRequiredWidth", "()I", "getRequiredHeight", "getFaceDetectionTimeLimitBeforeFallbackSeconds", "getAutoSelfieRetriesBeforeFallback", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSelfieCaptureType", "getDeviceTaskStatus", "()Lcom/amazon/flex/rabbit/sentinel/model/DeviceTaskStatus;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;IIILjava/lang/Integer;Ljava/lang/String;Lcom/amazon/flex/rabbit/sentinel/model/DeviceTaskStatus;)Lcom/amazon/flex/rabbit/sentinel/sentinelBuilder/SentinelContract;", "equals", "", "other", "hashCode", "toString", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SentinelContract {
    public static final int $stable = 8;
    private final Integer autoSelfieRetriesBeforeFallback;
    private final DeviceTaskStatus deviceTaskStatus;
    private final String directions;
    private final int faceDetectionTimeLimitBeforeFallbackSeconds;
    private final List<String> photoTips;
    private final int requiredHeight;
    private final int requiredWidth;
    private final String selfieCaptureType;
    private final String title;

    public SentinelContract(String title, String directions, List<String> photoTips, int i2, int i3, int i4, Integer num, String str, DeviceTaskStatus deviceTaskStatus) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(directions, "directions");
        Intrinsics.checkNotNullParameter(photoTips, "photoTips");
        this.title = title;
        this.directions = directions;
        this.photoTips = photoTips;
        this.requiredWidth = i2;
        this.requiredHeight = i3;
        this.faceDetectionTimeLimitBeforeFallbackSeconds = i4;
        this.autoSelfieRetriesBeforeFallback = num;
        this.selfieCaptureType = str;
        this.deviceTaskStatus = deviceTaskStatus;
    }

    public /* synthetic */ SentinelContract(String str, String str2, List list, int i2, int i3, int i4, Integer num, String str3, DeviceTaskStatus deviceTaskStatus, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, list, i2, (i5 & 16) != 0 ? i2 : i3, i4, num, str3, deviceTaskStatus);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SentinelContract copy$default(SentinelContract sentinelContract, String str, String str2, List list, int i2, int i3, int i4, Integer num, String str3, DeviceTaskStatus deviceTaskStatus, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = sentinelContract.title;
        }
        if ((i5 & 2) != 0) {
            str2 = sentinelContract.directions;
        }
        if ((i5 & 4) != 0) {
            list = sentinelContract.photoTips;
        }
        if ((i5 & 8) != 0) {
            i2 = sentinelContract.requiredWidth;
        }
        if ((i5 & 16) != 0) {
            i3 = sentinelContract.requiredHeight;
        }
        if ((i5 & 32) != 0) {
            i4 = sentinelContract.faceDetectionTimeLimitBeforeFallbackSeconds;
        }
        if ((i5 & 64) != 0) {
            num = sentinelContract.autoSelfieRetriesBeforeFallback;
        }
        if ((i5 & 128) != 0) {
            str3 = sentinelContract.selfieCaptureType;
        }
        if ((i5 & 256) != 0) {
            deviceTaskStatus = sentinelContract.deviceTaskStatus;
        }
        String str4 = str3;
        DeviceTaskStatus deviceTaskStatus2 = deviceTaskStatus;
        int i6 = i4;
        Integer num2 = num;
        int i7 = i3;
        List list2 = list;
        return sentinelContract.copy(str, str2, list2, i2, i7, i6, num2, str4, deviceTaskStatus2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDirections() {
        return this.directions;
    }

    public final List<String> component3() {
        return this.photoTips;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getRequiredWidth() {
        return this.requiredWidth;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getRequiredHeight() {
        return this.requiredHeight;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getFaceDetectionTimeLimitBeforeFallbackSeconds() {
        return this.faceDetectionTimeLimitBeforeFallbackSeconds;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getAutoSelfieRetriesBeforeFallback() {
        return this.autoSelfieRetriesBeforeFallback;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSelfieCaptureType() {
        return this.selfieCaptureType;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final DeviceTaskStatus getDeviceTaskStatus() {
        return this.deviceTaskStatus;
    }

    public final SentinelContract copy(String title, String directions, List<String> photoTips, int requiredWidth, int requiredHeight, int faceDetectionTimeLimitBeforeFallbackSeconds, Integer autoSelfieRetriesBeforeFallback, String selfieCaptureType, DeviceTaskStatus deviceTaskStatus) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(directions, "directions");
        Intrinsics.checkNotNullParameter(photoTips, "photoTips");
        return new SentinelContract(title, directions, photoTips, requiredWidth, requiredHeight, faceDetectionTimeLimitBeforeFallbackSeconds, autoSelfieRetriesBeforeFallback, selfieCaptureType, deviceTaskStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SentinelContract)) {
            return false;
        }
        SentinelContract sentinelContract = (SentinelContract) other;
        return Intrinsics.areEqual(this.title, sentinelContract.title) && Intrinsics.areEqual(this.directions, sentinelContract.directions) && Intrinsics.areEqual(this.photoTips, sentinelContract.photoTips) && this.requiredWidth == sentinelContract.requiredWidth && this.requiredHeight == sentinelContract.requiredHeight && this.faceDetectionTimeLimitBeforeFallbackSeconds == sentinelContract.faceDetectionTimeLimitBeforeFallbackSeconds && Intrinsics.areEqual(this.autoSelfieRetriesBeforeFallback, sentinelContract.autoSelfieRetriesBeforeFallback) && Intrinsics.areEqual(this.selfieCaptureType, sentinelContract.selfieCaptureType) && Intrinsics.areEqual(this.deviceTaskStatus, sentinelContract.deviceTaskStatus);
    }

    public final Integer getAutoSelfieRetriesBeforeFallback() {
        return this.autoSelfieRetriesBeforeFallback;
    }

    public final DeviceTaskStatus getDeviceTaskStatus() {
        return this.deviceTaskStatus;
    }

    public final String getDirections() {
        return this.directions;
    }

    public final int getFaceDetectionTimeLimitBeforeFallbackSeconds() {
        return this.faceDetectionTimeLimitBeforeFallbackSeconds;
    }

    public final List<String> getPhotoTips() {
        return this.photoTips;
    }

    public final int getRequiredHeight() {
        return this.requiredHeight;
    }

    public final int getRequiredWidth() {
        return this.requiredWidth;
    }

    public final String getSelfieCaptureType() {
        return this.selfieCaptureType;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iM = F$$ExternalSyntheticOutline0.m(this.faceDetectionTimeLimitBeforeFallbackSeconds, F$$ExternalSyntheticOutline0.m(this.requiredHeight, F$$ExternalSyntheticOutline0.m(this.requiredWidth, B$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.directions), 31, this.photoTips), 31), 31), 31);
        Integer num = this.autoSelfieRetriesBeforeFallback;
        int iHashCode = (iM + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.selfieCaptureType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        DeviceTaskStatus deviceTaskStatus = this.deviceTaskStatus;
        return iHashCode2 + (deviceTaskStatus != null ? deviceTaskStatus.hashCode() : 0);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.directions;
        List<String> list = this.photoTips;
        int i2 = this.requiredWidth;
        int i3 = this.requiredHeight;
        int i4 = this.faceDetectionTimeLimitBeforeFallbackSeconds;
        Integer num = this.autoSelfieRetriesBeforeFallback;
        String str3 = this.selfieCaptureType;
        DeviceTaskStatus deviceTaskStatus = this.deviceTaskStatus;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("SentinelContract(title=", str, ", directions=", str2, ", photoTips=");
        sbM.append(list);
        sbM.append(", requiredWidth=");
        sbM.append(i2);
        sbM.append(", requiredHeight=");
        MetricSchema$$ExternalSyntheticOutline1.m(i3, i4, ", faceDetectionTimeLimitBeforeFallbackSeconds=", ", autoSelfieRetriesBeforeFallback=", sbM);
        TransportImpl$$ExternalSyntheticLambda0.m(num, ", selfieCaptureType=", str3, ", deviceTaskStatus=", sbM);
        sbM.append(deviceTaskStatus);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
