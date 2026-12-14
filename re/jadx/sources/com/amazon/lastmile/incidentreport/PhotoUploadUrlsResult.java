package com.amazon.lastmile.incidentreport;

import com.amazon.lastmile.incidentreport.models.GetIncidentPhotoUploadUrlsResponse;
import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IncidentReportService.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/incidentreport/PhotoUploadUrlsResult;", "", CommunicationMetricFailedReason.SUCCESS, "Failure", "Lcom/amazon/lastmile/incidentreport/PhotoUploadUrlsResult$Failure;", "Lcom/amazon/lastmile/incidentreport/PhotoUploadUrlsResult$Success;", "incident-service-client-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PhotoUploadUrlsResult {

    /* JADX INFO: compiled from: IncidentReportService.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/lastmile/incidentreport/PhotoUploadUrlsResult$Failure;", "Lcom/amazon/lastmile/incidentreport/PhotoUploadUrlsResult;", "reason", "Lcom/amazon/lastmile/incidentreport/PhotoUploadUrlsFailureReason;", "<init>", "(Lcom/amazon/lastmile/incidentreport/PhotoUploadUrlsFailureReason;)V", "getReason", "()Lcom/amazon/lastmile/incidentreport/PhotoUploadUrlsFailureReason;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "incident-service-client-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Failure implements PhotoUploadUrlsResult {
        private final PhotoUploadUrlsFailureReason reason;

        public Failure(PhotoUploadUrlsFailureReason reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.reason = reason;
        }

        public static /* synthetic */ Failure copy$default(Failure failure, PhotoUploadUrlsFailureReason photoUploadUrlsFailureReason, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                photoUploadUrlsFailureReason = failure.reason;
            }
            return failure.copy(photoUploadUrlsFailureReason);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PhotoUploadUrlsFailureReason getReason() {
            return this.reason;
        }

        public final Failure copy(PhotoUploadUrlsFailureReason reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Failure(reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failure) && this.reason == ((Failure) other).reason;
        }

        public final PhotoUploadUrlsFailureReason getReason() {
            return this.reason;
        }

        public int hashCode() {
            return this.reason.hashCode();
        }

        public String toString() {
            return "Failure(reason=" + this.reason + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: IncidentReportService.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/lastmile/incidentreport/PhotoUploadUrlsResult$Success;", "Lcom/amazon/lastmile/incidentreport/PhotoUploadUrlsResult;", "response", "Lcom/amazon/lastmile/incidentreport/models/GetIncidentPhotoUploadUrlsResponse;", "<init>", "(Lcom/amazon/lastmile/incidentreport/models/GetIncidentPhotoUploadUrlsResponse;)V", "getResponse", "()Lcom/amazon/lastmile/incidentreport/models/GetIncidentPhotoUploadUrlsResponse;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "incident-service-client-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Success implements PhotoUploadUrlsResult {
        private final GetIncidentPhotoUploadUrlsResponse response;

        public Success(GetIncidentPhotoUploadUrlsResponse response) {
            Intrinsics.checkNotNullParameter(response, "response");
            this.response = response;
        }

        public static /* synthetic */ Success copy$default(Success success, GetIncidentPhotoUploadUrlsResponse getIncidentPhotoUploadUrlsResponse, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                getIncidentPhotoUploadUrlsResponse = success.response;
            }
            return success.copy(getIncidentPhotoUploadUrlsResponse);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final GetIncidentPhotoUploadUrlsResponse getResponse() {
            return this.response;
        }

        public final Success copy(GetIncidentPhotoUploadUrlsResponse response) {
            Intrinsics.checkNotNullParameter(response, "response");
            return new Success(response);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.areEqual(this.response, ((Success) other).response);
        }

        public final GetIncidentPhotoUploadUrlsResponse getResponse() {
            return this.response;
        }

        public int hashCode() {
            return this.response.hashCode();
        }

        public String toString() {
            return "Success(response=" + this.response + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }
}
