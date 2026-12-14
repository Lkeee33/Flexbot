package com.amazon.geospatial.offline.management_v3;

import com.amazon.geospatial.offline.shared.GuidanceTasks;
import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazon.rabbit.android.guidance.data.DriverGuidanceStateMachineDataSynchronizer;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RegionListManagerGuidanceResult.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/geospatial/offline/management_v3/RegionListManagerGuidanceResult;", "", "<init>", "()V", CommunicationMetricFailedReason.SUCCESS, "Error", "Lcom/amazon/geospatial/offline/management_v3/RegionListManagerGuidanceResult$Error;", "Lcom/amazon/geospatial/offline/management_v3/RegionListManagerGuidanceResult$Success;", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class RegionListManagerGuidanceResult {

    /* JADX INFO: compiled from: RegionListManagerGuidanceResult.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/geospatial/offline/management_v3/RegionListManagerGuidanceResult$Error;", "Lcom/amazon/geospatial/offline/management_v3/RegionListManagerGuidanceResult;", "error", "", "<init>", "(Ljava/lang/String;)V", "getError", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Error extends RegionListManagerGuidanceResult {
        private final String error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(String error) {
            super(null);
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
        }

        public static /* synthetic */ Error copy$default(Error error, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = error.error;
            }
            return error.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getError() {
            return this.error;
        }

        public final Error copy(String error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new Error(error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && Intrinsics.areEqual(this.error, ((Error) other).error);
        }

        public final String getError() {
            return this.error;
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Error(error=", this.error, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: RegionListManagerGuidanceResult.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/geospatial/offline/management_v3/RegionListManagerGuidanceResult$Success;", "Lcom/amazon/geospatial/offline/management_v3/RegionListManagerGuidanceResult;", DriverGuidanceStateMachineDataSynchronizer.DRIVER_GUIDANCE_STATE_MACHINE_PATH, "Lcom/amazon/geospatial/offline/shared/GuidanceTasks;", "<init>", "(Lcom/amazon/geospatial/offline/shared/GuidanceTasks;)V", "getGuidance", "()Lcom/amazon/geospatial/offline/shared/GuidanceTasks;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Success extends RegionListManagerGuidanceResult {
        private final GuidanceTasks guidance;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(GuidanceTasks guidance) {
            super(null);
            Intrinsics.checkNotNullParameter(guidance, "guidance");
            this.guidance = guidance;
        }

        public static /* synthetic */ Success copy$default(Success success, GuidanceTasks guidanceTasks, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                guidanceTasks = success.guidance;
            }
            return success.copy(guidanceTasks);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final GuidanceTasks getGuidance() {
            return this.guidance;
        }

        public final Success copy(GuidanceTasks guidance) {
            Intrinsics.checkNotNullParameter(guidance, "guidance");
            return new Success(guidance);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.areEqual(this.guidance, ((Success) other).guidance);
        }

        public final GuidanceTasks getGuidance() {
            return this.guidance;
        }

        public int hashCode() {
            return this.guidance.hashCode();
        }

        public String toString() {
            return "Success(guidance=" + this.guidance + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private RegionListManagerGuidanceResult() {
    }

    public /* synthetic */ RegionListManagerGuidanceResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
