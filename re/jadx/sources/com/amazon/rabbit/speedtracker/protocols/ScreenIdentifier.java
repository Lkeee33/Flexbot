package com.amazon.rabbit.speedtracker.protocols;

import com.amazon.rabbit.android.geofence.statemachineutil.GeofenceMetricsUtility;
import com.amazon.rabbit.android.lasthundredyards.overview.taskhandlers.DetermineFulfillmentStateMachineOutcomeTask;
import com.amazon.rabbit.android.lasthundredyards.substopselection.checkifstagingscreentoskip.CheckIfStagingScreenToSkipTask;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.presentation.core.BaseHelpOptions;
import com.amazon.rabbit.android.presentation.pickup.loadingguidance.LoadingGuidanceMetricsHelper;
import com.amazon.rabbit.android.presentation.scan.barcode.ManualBarcodeEntryActivity;
import com.amazon.rabbit.doorstepservices.metrics.exchange.ExchangeMetricsHelper;
import com.amazon.rabbit.metrics.AutoAssignMetricsHelper;
import com.amazon.rabbit.pickup.dasegrocery.metrics.DASEGroceryMetricsDelegate;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ScreenIdentifier.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b9\b\u0086\u0081\u0002\u0018\u0000 ;2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001;B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:¨\u0006<"}, d2 = {"Lcom/amazon/rabbit/speedtracker/protocols/ScreenIdentifier;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "HOME_SCREEN", "ITINERARY", "DRAWER", "TRAVEL", "AGE_VERIFICATION", "OVERVIEW", "DELIVERY_SCAN", ManualBarcodeEntryActivity.DELIVER, "DELIVERY_REASON_SELECTION", "UTD_REASON_SELECTION", "RETURN_REASON_SELECTION", "RECIPIENT", "DOOR_NUMBER", "DELIVERY_BOX", "DELIVERY_SIGNATURE", CheckIfStagingScreenToSkipTask.REASON_CODE_POD, "EGREGIOUS_SOFT_BLOCK", "DELIVERY_SUMMARY", GeofenceMetricsUtility.WORKFLOW_NAME, "STANDBY_TRAVEL", DASEGroceryMetricsDelegate.UIELEMENT.RETURN_TO_STATION, "UNABLE_TO_RETURN", "RETURN_SUMMARY", "OTP", "ONE_CLICK_ACCESS", "START_ROBOT_MISSION", "TRACK_ROBOT_MISSION", "FINISH_ROBOT_MISSION", "DISPATCH_ROUTES", "ROUTE_SUMMARY", "CONFIRM_ROUTE_DISPATCH", "EQUIPMENT_COLLECTION_REMINDER", "PICKUP_SUMMARY", LoadingGuidanceMetricsHelper.LOADING_GUIDANCE, "SCANNER", "UNKNOWN", "ITINERARY_OVERVIEW", "MILEAGE", "PICKUP_OVERVIEW", "GATHER_PACKAGES", "PICKEDUP_SUMMARY", "IRONHIDE_CHECKIN_PROMPT", "IRONHIDE_CHECKIN_SCANNER", "IRONHIDE_PAIRING_RESULT", "IRONHIDE_QR_GENERATOR", "AVD_SCAN_ID", "AVD_MANUAL_ENTRY", "AVD_CHALLENGE_RECIPIENT_AGE", "AVD_ID_CHECK", "ITEM_VERIFICATION_LEGACY", ExchangeMetricsHelper.WORKFLOW_TYPE_ITEM_VERIFICATION, "Companion", "RabbitSpeedTracker-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ScreenIdentifier {
    HOME_SCREEN("HomeScreen"),
    ITINERARY("Itinerary"),
    DRAWER("Drawer"),
    TRAVEL("Travel"),
    AGE_VERIFICATION("AgeVerification"),
    OVERVIEW(DetermineFulfillmentStateMachineOutcomeTask.OVERVIEW_SCREEN),
    DELIVERY_SCAN("Delivery_Scan"),
    DELIVER("Deliver"),
    DELIVERY_REASON_SELECTION("ReasonSelection"),
    UTD_REASON_SELECTION("UtdReasonSelection"),
    RETURN_REASON_SELECTION("ReturnReasonSelection"),
    RECIPIENT("RecipientInfoName"),
    DOOR_NUMBER(CheckIfStagingScreenToSkipTask.REASON_CODE_DOOR_NUMBER),
    DELIVERY_BOX("DeliveryBox"),
    DELIVERY_SIGNATURE("DeliverySignature"),
    POD(CheckIfStagingScreenToSkipTask.REASON_CODE_POD),
    EGREGIOUS_SOFT_BLOCK("EgregiousSoftBlock"),
    DELIVERY_SUMMARY("DeliverySummary"),
    GEOFENCE("Geofence"),
    STANDBY_TRAVEL("StandbyTravel"),
    RETURN_TO_STATION(BaseHelpOptions.RETURN_TO_STATION_OPTION_TAG),
    UNABLE_TO_RETURN("UTD"),
    RETURN_SUMMARY("ReturnSummary"),
    OTP("OneTimePassword"),
    ONE_CLICK_ACCESS("OneClickAccess"),
    START_ROBOT_MISSION("StartRobotMission"),
    TRACK_ROBOT_MISSION("TrackRobotMission"),
    FINISH_ROBOT_MISSION("FinishRobotMission"),
    DISPATCH_ROUTES("DispatchRoutes"),
    ROUTE_SUMMARY("DispatchRouteSummary"),
    CONFIRM_ROUTE_DISPATCH("ConfirmRouteDispatch"),
    EQUIPMENT_COLLECTION_REMINDER("EquipmentCollectionReminder"),
    PICKUP_SUMMARY("PickupSummary"),
    LOADING_GUIDANCE("LoadingGuidance"),
    SCANNER("Scanner"),
    UNKNOWN("Unknown"),
    ITINERARY_OVERVIEW("ItineraryOverview"),
    MILEAGE("Mileage"),
    PICKUP_OVERVIEW(AutoAssignMetricsHelper.PAGE.PICKUP_OVERVIEW),
    GATHER_PACKAGES("GatherPackages"),
    PICKEDUP_SUMMARY("PickedupSummary"),
    IRONHIDE_CHECKIN_PROMPT("IronhideCheckinPrompt"),
    IRONHIDE_CHECKIN_SCANNER("IronhideCheckinScanner"),
    IRONHIDE_PAIRING_RESULT("IronhidePairingResult"),
    IRONHIDE_QR_GENERATOR("IronhideQRGenerator"),
    AVD_SCAN_ID("AvdScanId"),
    AVD_MANUAL_ENTRY("AvdManualEntry"),
    AVD_CHALLENGE_RECIPIENT_AGE("AvdChallengeRecipientAge"),
    AVD_ID_CHECK("AvdIdCheck"),
    ITEM_VERIFICATION_LEGACY("ItemVerificationLegacy"),
    ITEM_VERIFICATION("ItemVerification");

    private final String value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: ScreenIdentifier.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/speedtracker/protocols/ScreenIdentifier$Companion;", "", "<init>", "()V", "ofString", "Lcom/amazon/rabbit/speedtracker/protocols/ScreenIdentifier;", "name", "", "RabbitSpeedTracker-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ScreenIdentifier ofString(String name) {
            if (name == null) {
                return null;
            }
            try {
                return ScreenIdentifier.valueOf(name);
            } catch (IllegalArgumentException e2) {
                Companion companion = ScreenIdentifier.INSTANCE;
                RLog.e(Companion.class.getSimpleName(), "SpeedTracker: This ScreenIdentifier enum does not exist", e2);
                return null;
            }
        }
    }

    ScreenIdentifier(String str) {
        this.value = str;
    }

    public static EnumEntries<ScreenIdentifier> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
