package com.amazon.lastmile.incidentreport;

import a.F$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline1;
import a.J$$ExternalSyntheticOutline0;
import com.amazon.identity.auth.device.api.MAPActorManager;
import com.amazon.nav.triprequest.GraphLocation$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.protobuf.DescriptorProtos$$ExternalSyntheticOutline0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IncidentPhotoUploadService.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\b0\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010#\u001a\u00020\fHÆ\u0003J\u0015\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\b0\u000eHÆ\u0003J_\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\b0\u000eHÆ\u0001J\u0014\u0010&\u001a\u00020\u00032\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010(\u001a\u00020\bHÖ\u0081\u0004J\n\u0010)\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\b0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006*"}, d2 = {"Lcom/amazon/lastmile/incidentreport/PhotoUploadResult;", "", "isSuccess", "", "errorMessage", "", MAPActorManager.KEY_RETRYABLE, "failedCount", "", "urlsFailureReason", "Lcom/amazon/lastmile/incidentreport/PhotoUploadUrlsFailureReason;", "urlRequestDurationMillis", "", "putFailureReasons", "", "Lcom/amazon/lastmile/incidentreport/PhotoPutFailureReason;", "<init>", "(ZLjava/lang/String;ZILcom/amazon/lastmile/incidentreport/PhotoUploadUrlsFailureReason;JLjava/util/Map;)V", "()Z", "getErrorMessage", "()Ljava/lang/String;", "getRetryable", "getFailedCount", "()I", "getUrlsFailureReason", "()Lcom/amazon/lastmile/incidentreport/PhotoUploadUrlsFailureReason;", "getUrlRequestDurationMillis", "()J", "getPutFailureReasons", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "incident-service-client-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PhotoUploadResult {
    private final String errorMessage;
    private final int failedCount;
    private final boolean isSuccess;
    private final Map<PhotoPutFailureReason, Integer> putFailureReasons;
    private final boolean retryable;
    private final long urlRequestDurationMillis;
    private final PhotoUploadUrlsFailureReason urlsFailureReason;

    public PhotoUploadResult(boolean z2, String str, boolean z3, int i2, PhotoUploadUrlsFailureReason photoUploadUrlsFailureReason, long j2, Map<PhotoPutFailureReason, Integer> putFailureReasons) {
        Intrinsics.checkNotNullParameter(putFailureReasons, "putFailureReasons");
        this.isSuccess = z2;
        this.errorMessage = str;
        this.retryable = z3;
        this.failedCount = i2;
        this.urlsFailureReason = photoUploadUrlsFailureReason;
        this.urlRequestDurationMillis = j2;
        this.putFailureReasons = putFailureReasons;
    }

    public /* synthetic */ PhotoUploadResult(boolean z2, String str, boolean z3, int i2, PhotoUploadUrlsFailureReason photoUploadUrlsFailureReason, long j2, Map map, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(z2, (i3 & 2) != 0 ? null : str, (i3 & 4) != 0 ? false : z3, (i3 & 8) != 0 ? 0 : i2, (i3 & 16) != 0 ? null : photoUploadUrlsFailureReason, (i3 & 32) != 0 ? 0L : j2, (i3 & 64) != 0 ? MapsKt__MapsKt.emptyMap() : map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PhotoUploadResult copy$default(PhotoUploadResult photoUploadResult, boolean z2, String str, boolean z3, int i2, PhotoUploadUrlsFailureReason photoUploadUrlsFailureReason, long j2, Map map, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = photoUploadResult.isSuccess;
        }
        if ((i3 & 2) != 0) {
            str = photoUploadResult.errorMessage;
        }
        if ((i3 & 4) != 0) {
            z3 = photoUploadResult.retryable;
        }
        if ((i3 & 8) != 0) {
            i2 = photoUploadResult.failedCount;
        }
        if ((i3 & 16) != 0) {
            photoUploadUrlsFailureReason = photoUploadResult.urlsFailureReason;
        }
        if ((i3 & 32) != 0) {
            j2 = photoUploadResult.urlRequestDurationMillis;
        }
        if ((i3 & 64) != 0) {
            map = photoUploadResult.putFailureReasons;
        }
        Map map2 = map;
        long j3 = j2;
        PhotoUploadUrlsFailureReason photoUploadUrlsFailureReason2 = photoUploadUrlsFailureReason;
        boolean z4 = z3;
        return photoUploadResult.copy(z2, str, z4, i2, photoUploadUrlsFailureReason2, j3, map2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsSuccess() {
        return this.isSuccess;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getRetryable() {
        return this.retryable;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getFailedCount() {
        return this.failedCount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PhotoUploadUrlsFailureReason getUrlsFailureReason() {
        return this.urlsFailureReason;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getUrlRequestDurationMillis() {
        return this.urlRequestDurationMillis;
    }

    public final Map<PhotoPutFailureReason, Integer> component7() {
        return this.putFailureReasons;
    }

    public final PhotoUploadResult copy(boolean isSuccess, String errorMessage, boolean retryable, int failedCount, PhotoUploadUrlsFailureReason urlsFailureReason, long urlRequestDurationMillis, Map<PhotoPutFailureReason, Integer> putFailureReasons) {
        Intrinsics.checkNotNullParameter(putFailureReasons, "putFailureReasons");
        return new PhotoUploadResult(isSuccess, errorMessage, retryable, failedCount, urlsFailureReason, urlRequestDurationMillis, putFailureReasons);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoUploadResult)) {
            return false;
        }
        PhotoUploadResult photoUploadResult = (PhotoUploadResult) other;
        return this.isSuccess == photoUploadResult.isSuccess && Intrinsics.areEqual(this.errorMessage, photoUploadResult.errorMessage) && this.retryable == photoUploadResult.retryable && this.failedCount == photoUploadResult.failedCount && this.urlsFailureReason == photoUploadResult.urlsFailureReason && this.urlRequestDurationMillis == photoUploadResult.urlRequestDurationMillis && Intrinsics.areEqual(this.putFailureReasons, photoUploadResult.putFailureReasons);
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final int getFailedCount() {
        return this.failedCount;
    }

    public final Map<PhotoPutFailureReason, Integer> getPutFailureReasons() {
        return this.putFailureReasons;
    }

    public final boolean getRetryable() {
        return this.retryable;
    }

    public final long getUrlRequestDurationMillis() {
        return this.urlRequestDurationMillis;
    }

    public final PhotoUploadUrlsFailureReason getUrlsFailureReason() {
        return this.urlsFailureReason;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isSuccess) * 31;
        String str = this.errorMessage;
        int iM = F$$ExternalSyntheticOutline0.m(this.failedCount, J$$ExternalSyntheticOutline0.m((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.retryable), 31);
        PhotoUploadUrlsFailureReason photoUploadUrlsFailureReason = this.urlsFailureReason;
        return this.putFailureReasons.hashCode() + F$$ExternalSyntheticOutline1.m((iM + (photoUploadUrlsFailureReason != null ? photoUploadUrlsFailureReason.hashCode() : 0)) * 31, 31, this.urlRequestDurationMillis);
    }

    public final boolean isSuccess() {
        return this.isSuccess;
    }

    public String toString() {
        boolean z2 = this.isSuccess;
        String str = this.errorMessage;
        boolean z3 = this.retryable;
        int i2 = this.failedCount;
        PhotoUploadUrlsFailureReason photoUploadUrlsFailureReason = this.urlsFailureReason;
        long j2 = this.urlRequestDurationMillis;
        Map<PhotoPutFailureReason, Integer> map = this.putFailureReasons;
        StringBuilder sbM = GraphLocation$$ExternalSyntheticOutline0.m("PhotoUploadResult(isSuccess=", ", errorMessage=", str, ", retryable=", z2);
        DescriptorProtos$$ExternalSyntheticOutline0.m(i2, ", failedCount=", ", urlsFailureReason=", sbM, z3);
        sbM.append(photoUploadUrlsFailureReason);
        sbM.append(", urlRequestDurationMillis=");
        sbM.append(j2);
        sbM.append(", putFailureReasons=");
        sbM.append(map);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
