package com.amazon.maps.engagement.model.contextualfeedback;

import kotlin.Metadata;

/* JADX INFO: compiled from: ContextualFeedbackConstants.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0015\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/amazon/maps/engagement/model/contextualfeedback/ResponseOptionConstants;", "", "<init>", "()V", "AT_A_STOP_RESPONSE_ID", "", "ON_THE_WAY_TO_A_STOP_RESPONSE_ID", "YOUR_CURRENT_LOCATION_RESPONSE_ID", "ARRIVAL_RESPONSE_ID", "MULTI_LOCATION_FEEDBACK_ALL_LOCATIONS_ID", "MULTI_LOCATION_FEEDBACK_UNCERTAIN_ID", "HOURS_RESPONSE_ID", "ACCESS_RESPONSE_ID", "DELIVERY_INSTRUCTIONS_ID", "CODE_MISSING_RESPONSE_ID", "CODE_WRONG_RESPONSE_ID", "SPECIFIC_CODE_WRONG_RESPONSE_ID", "CODE_NOT_NEEDED_RESPONSE_ID", "HOURS_WRONG_RESPONSE_ID", "HOURS_DO_NOT_EXIST_RESPONSE_ID", "HOURS_MISSING_RESPONSE_ID", "CONFLICTS_WITH_DELIVERY_LOCATION_RESPONSE_ID", "RUDE_NOTE_RESPONSE_ID", "CONFUSING_OR_OUTDATED_RESPONSE_ID", "CONFLICTS_WITH_DELIVERY_INSTRUCTION_PREFIX_RESPONSE_ID", "CONFLICTS_WITH_ANOTHER_DELIVERY_INSTRUCTION_RESPONSE_ID", "MapsEngagementAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ResponseOptionConstants {
    public static final String ACCESS_RESPONSE_ID = "access";
    public static final String ARRIVAL_RESPONSE_ID = "arrival";
    public static final String AT_A_STOP_RESPONSE_ID = "at_a_stop";
    public static final String CODE_MISSING_RESPONSE_ID = "accessCodeIsMissing";
    public static final String CODE_NOT_NEEDED_RESPONSE_ID = "accessCodeAreNotNeeded";
    public static final String CODE_WRONG_RESPONSE_ID = "accessCodeIsWrong";
    public static final String CONFLICTS_WITH_ANOTHER_DELIVERY_INSTRUCTION_RESPONSE_ID = "conflictsWithAnotherDeliveryInstruction";
    public static final String CONFLICTS_WITH_DELIVERY_INSTRUCTION_PREFIX_RESPONSE_ID = "conflictsWithDeliveryInstruction_";
    public static final String CONFLICTS_WITH_DELIVERY_LOCATION_RESPONSE_ID = "conflictsWithDeliveryLocation";
    public static final String CONFUSING_OR_OUTDATED_RESPONSE_ID = "confusingOrOutdated";
    public static final String DELIVERY_INSTRUCTIONS_ID = "deliveryInstructions";
    public static final String HOURS_DO_NOT_EXIST_RESPONSE_ID = "businessHoursDoesNotExist";
    public static final String HOURS_MISSING_RESPONSE_ID = "businessHoursAreMissing";
    public static final String HOURS_RESPONSE_ID = "hours";
    public static final String HOURS_WRONG_RESPONSE_ID = "businessHoursAreWrong";
    public static final ResponseOptionConstants INSTANCE = new ResponseOptionConstants();
    public static final String MULTI_LOCATION_FEEDBACK_ALL_LOCATIONS_ID = "AllLocations";
    public static final String MULTI_LOCATION_FEEDBACK_UNCERTAIN_ID = "Uncertain";
    public static final String ON_THE_WAY_TO_A_STOP_RESPONSE_ID = "on_the_way_to_a_stop";
    public static final String RUDE_NOTE_RESPONSE_ID = "rudeNote";
    public static final String SPECIFIC_CODE_WRONG_RESPONSE_ID = "IsWrong";
    public static final String YOUR_CURRENT_LOCATION_RESPONSE_ID = "your_current_location";

    private ResponseOptionConstants() {
    }
}
