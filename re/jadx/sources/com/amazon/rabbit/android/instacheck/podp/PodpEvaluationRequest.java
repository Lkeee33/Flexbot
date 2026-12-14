package com.amazon.rabbit.android.instacheck.podp;

import a.B$$ExternalSyntheticOutline0;
import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.LinearGradient$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PodpEvaluationClient.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/podp/PodpEvaluationRequest;", "", "photoId", "", "photoMetadataId", ExecutionEventDaoConstants.COLUMN_RELEVANT_SCANNABLE_IDS, "", "stopId", "addressId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getPhotoId", "()Ljava/lang/String;", "getPhotoMetadataId", "getScannableIds", "()Ljava/util/List;", "getStopId", "getAddressId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PodpEvaluationRequest {
    private final String addressId;
    private final String photoId;
    private final String photoMetadataId;
    private final List<String> scannableIds;
    private final String stopId;

    public PodpEvaluationRequest(String photoId, String str, List<String> scannableIds, String stopId, String str2) {
        Intrinsics.checkNotNullParameter(photoId, "photoId");
        Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        this.photoId = photoId;
        this.photoMetadataId = str;
        this.scannableIds = scannableIds;
        this.stopId = stopId;
        this.addressId = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PodpEvaluationRequest copy$default(PodpEvaluationRequest podpEvaluationRequest, String str, String str2, List list, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = podpEvaluationRequest.photoId;
        }
        if ((i2 & 2) != 0) {
            str2 = podpEvaluationRequest.photoMetadataId;
        }
        if ((i2 & 4) != 0) {
            list = podpEvaluationRequest.scannableIds;
        }
        if ((i2 & 8) != 0) {
            str3 = podpEvaluationRequest.stopId;
        }
        if ((i2 & 16) != 0) {
            str4 = podpEvaluationRequest.addressId;
        }
        String str5 = str4;
        List list2 = list;
        return podpEvaluationRequest.copy(str, str2, list2, str3, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPhotoId() {
        return this.photoId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPhotoMetadataId() {
        return this.photoMetadataId;
    }

    public final List<String> component3() {
        return this.scannableIds;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    public final PodpEvaluationRequest copy(String photoId, String photoMetadataId, List<String> scannableIds, String stopId, String addressId) {
        Intrinsics.checkNotNullParameter(photoId, "photoId");
        Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        return new PodpEvaluationRequest(photoId, photoMetadataId, scannableIds, stopId, addressId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PodpEvaluationRequest)) {
            return false;
        }
        PodpEvaluationRequest podpEvaluationRequest = (PodpEvaluationRequest) other;
        return Intrinsics.areEqual(this.photoId, podpEvaluationRequest.photoId) && Intrinsics.areEqual(this.photoMetadataId, podpEvaluationRequest.photoMetadataId) && Intrinsics.areEqual(this.scannableIds, podpEvaluationRequest.scannableIds) && Intrinsics.areEqual(this.stopId, podpEvaluationRequest.stopId) && Intrinsics.areEqual(this.addressId, podpEvaluationRequest.addressId);
    }

    public final String getAddressId() {
        return this.addressId;
    }

    public final String getPhotoId() {
        return this.photoId;
    }

    public final String getPhotoMetadataId() {
        return this.photoMetadataId;
    }

    public final List<String> getScannableIds() {
        return this.scannableIds;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public int hashCode() {
        int iHashCode = this.photoId.hashCode() * 31;
        String str = this.photoMetadataId;
        int iM = c$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.scannableIds), 31, this.stopId);
        String str2 = this.addressId;
        return iM + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        String str = this.photoId;
        String str2 = this.photoMetadataId;
        List<String> list = this.scannableIds;
        String str3 = this.stopId;
        String str4 = this.addressId;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("PodpEvaluationRequest(photoId=", str, ", photoMetadataId=", str2, ", scannableIds=");
        LinearGradient$$ExternalSyntheticOutline0.m(", stopId=", str3, ", addressId=", sbM, list);
        return G$$ExternalSyntheticOutline0.m(sbM, str4, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
