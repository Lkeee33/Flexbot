package com.amazon.rabbit.android.presentation;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: LaunchCheckinStateMachine.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/presentation/CheckInStateMachineStates;", "", "<init>", "()V", "RETRIEVE_CHECKIN_SESSION_DOUCMENT_PRECHECK", "", "RETRIEVE_CHECKINTRAVEL_BEACON_DOCUMENT", "PRE_GO_TO_LOCATION", "GO_TO_LOCATION", "START_SESSION", "START_SEARCHING_FOR_BEACONS", "RETRIEVE_CHECKIN_SESSION_DOUCMENT", "PRESENT_MESSAGE", "FAILED_CHECKIN", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CheckInStateMachineStates {
    public static final int $stable = 0;
    public static final String FAILED_CHECKIN = "FailedCheckIn";
    public static final String GO_TO_LOCATION = "GoToLocation";
    public static final CheckInStateMachineStates INSTANCE = new CheckInStateMachineStates();
    public static final String PRESENT_MESSAGE = "PresentMessage";
    public static final String PRE_GO_TO_LOCATION = "TerminalStateChooser_PreGoToLocation";
    public static final String RETRIEVE_CHECKINTRAVEL_BEACON_DOCUMENT = "RetrieveCheckInTravelAndBeaconsDocuments";
    public static final String RETRIEVE_CHECKIN_SESSION_DOUCMENT = "RetrieveCheckInSessionDocument";
    public static final String RETRIEVE_CHECKIN_SESSION_DOUCMENT_PRECHECK = "RetrieveCheckInSessionDocument_PreCheck";
    public static final String START_SEARCHING_FOR_BEACONS = "StartSearchingForBeacons";
    public static final String START_SESSION = "StartSession";

    private CheckInStateMachineStates() {
    }
}
