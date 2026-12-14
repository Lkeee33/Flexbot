package com.amazon.rabbit.android.dvic.common.constants;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: PostTripDVICStateMachineStates.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/common/constants/PostTripDVICStateMachineStates;", "", "<init>", "()V", "FETCH_POST_TRIP_INSPECTION_CHECKLIST", "", "POST_TRIP_VEHICLE_INSPECTION", "SUBMIT_VEHICLE_INSPECTION", "PAPER_INSPECTION", "END_IN_PAPER_INSPECTION", "PRESENT_INSPECTED_VEHICLE_STATUS", "END_WITH_INTERNAL_FAILURE", "END_IN_SUCCESS", "END_FOR_POST_TRIP_DVIC_NOT_NEEDED", "END_IN_REQUEST_FAILURE_WITHOUT_PAPER_INSPECTION", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PostTripDVICStateMachineStates {
    public static final int $stable = 0;
    public static final String END_FOR_POST_TRIP_DVIC_NOT_NEEDED = "EndForPostTripDVICNotNeeded";
    public static final String END_IN_PAPER_INSPECTION = "EndInPaperInspection";
    public static final String END_IN_REQUEST_FAILURE_WITHOUT_PAPER_INSPECTION = "EndInRequestFailureWithoutPaperInspection";
    public static final String END_IN_SUCCESS = "EndInSuccess";
    public static final String END_WITH_INTERNAL_FAILURE = "EndWithInternalFailure";
    public static final String FETCH_POST_TRIP_INSPECTION_CHECKLIST = "FetchPostTripInspectionChecklist";
    public static final PostTripDVICStateMachineStates INSTANCE = new PostTripDVICStateMachineStates();
    public static final String PAPER_INSPECTION = "PaperInspection";
    public static final String POST_TRIP_VEHICLE_INSPECTION = "PostTripVehicleInspection";
    public static final String PRESENT_INSPECTED_VEHICLE_STATUS = "PresentInspectedVehicleStatus";
    public static final String SUBMIT_VEHICLE_INSPECTION = "SubmitPostTripVehicleInspection";

    private PostTripDVICStateMachineStates() {
    }
}
