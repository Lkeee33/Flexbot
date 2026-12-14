package com.amazon.location.model.geofence;

import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeofenceStatusResult.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/location/model/geofence/GeofenceStatusResult;", "", "<init>", "()V", "getOrNull", "Lcom/amazon/location/model/geofence/GeofenceStatus;", "errorOrNull", "Lcom/amazon/location/model/geofence/CheckGeofenceStatusError;", CommunicationMetricFailedReason.SUCCESS, "Failure", "Lcom/amazon/location/model/geofence/GeofenceStatusResult$Failure;", "Lcom/amazon/location/model/geofence/GeofenceStatusResult$Success;", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class GeofenceStatusResult {

    /* JADX INFO: compiled from: GeofenceStatusResult.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/location/model/geofence/GeofenceStatusResult$Failure;", "Lcom/amazon/location/model/geofence/GeofenceStatusResult;", "error", "Lcom/amazon/location/model/geofence/CheckGeofenceStatusError;", "<init>", "(Lcom/amazon/location/model/geofence/CheckGeofenceStatusError;)V", "getError", "()Lcom/amazon/location/model/geofence/CheckGeofenceStatusError;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Failure extends GeofenceStatusResult {
        private final CheckGeofenceStatusError error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failure(CheckGeofenceStatusError error) {
            super(null);
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
        }

        public static /* synthetic */ Failure copy$default(Failure failure, CheckGeofenceStatusError checkGeofenceStatusError, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                checkGeofenceStatusError = failure.error;
            }
            return failure.copy(checkGeofenceStatusError);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CheckGeofenceStatusError getError() {
            return this.error;
        }

        public final Failure copy(CheckGeofenceStatusError error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new Failure(error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failure) && this.error == ((Failure) other).error;
        }

        public final CheckGeofenceStatusError getError() {
            return this.error;
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        public String toString() {
            return "Failure(error=" + this.error + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: GeofenceStatusResult.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/location/model/geofence/GeofenceStatusResult$Success;", "Lcom/amazon/location/model/geofence/GeofenceStatusResult;", "geofenceStatus", "Lcom/amazon/location/model/geofence/GeofenceStatus;", "<init>", "(Lcom/amazon/location/model/geofence/GeofenceStatus;)V", "getGeofenceStatus", "()Lcom/amazon/location/model/geofence/GeofenceStatus;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Success extends GeofenceStatusResult {
        private final GeofenceStatus geofenceStatus;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(GeofenceStatus geofenceStatus) {
            super(null);
            Intrinsics.checkNotNullParameter(geofenceStatus, "geofenceStatus");
            this.geofenceStatus = geofenceStatus;
        }

        public static /* synthetic */ Success copy$default(Success success, GeofenceStatus geofenceStatus, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                geofenceStatus = success.geofenceStatus;
            }
            return success.copy(geofenceStatus);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final GeofenceStatus getGeofenceStatus() {
            return this.geofenceStatus;
        }

        public final Success copy(GeofenceStatus geofenceStatus) {
            Intrinsics.checkNotNullParameter(geofenceStatus, "geofenceStatus");
            return new Success(geofenceStatus);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.areEqual(this.geofenceStatus, ((Success) other).geofenceStatus);
        }

        public final GeofenceStatus getGeofenceStatus() {
            return this.geofenceStatus;
        }

        public int hashCode() {
            return this.geofenceStatus.hashCode();
        }

        public String toString() {
            return "Success(geofenceStatus=" + this.geofenceStatus + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private GeofenceStatusResult() {
    }

    public /* synthetic */ GeofenceStatusResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final CheckGeofenceStatusError errorOrNull() {
        if (this instanceof Success) {
            return null;
        }
        if (this instanceof Failure) {
            return ((Failure) this).getError();
        }
        throw new NoWhenBranchMatchedException();
    }

    public final GeofenceStatus getOrNull() {
        if (this instanceof Success) {
            return ((Success) this).getGeofenceStatus();
        }
        if (this instanceof Failure) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }
}
