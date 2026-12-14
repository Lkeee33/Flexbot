package com.amazon.rabbit.widgets.homescreen.navigation;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.pickup.dasegrocery.metrics.DASEGroceryMetricsDelegate;
import kotlin.Metadata;

/* JADX INFO: compiled from: Workflow.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/widgets/homescreen/navigation/Workflow;", "", "<init>", "()V", "BREAKS", "", "CURRENT_STOP", "ITINERARY", "PICKUP", "GO_ON_DUTY", "GO_OFF_DUTY", DASEGroceryMetricsDelegate.UIELEMENT.END_WORK, "SCHEDULED_DRIVER_HOMESCREEN", "CALENDAR", "EARNINGS", "FEEDBACK", "HEALTHCARE_SUBSIDY", "LEARNING_PORTAL", "OFFERS", "YOUR_DASHBOARD", "STANDINGS", "REWARDS", "CHALLENGES", "COMPLIMENTS", "DRIVER_SUPPORT", "EMERGENCY_HELP", "FAQ", "PROFILE", "SIGN_OUT", "CONNECTED_VEHICLE", "SETTINGS", "DEBUG_CONFIG", "widgets-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Workflow {
    public static final int $stable = 0;
    public static final String BREAKS = "breaks";
    public static final String CALENDAR = "calendar";
    public static final String CHALLENGES = "challenges";
    public static final String COMPLIMENTS = "compliments";
    public static final String CONNECTED_VEHICLE = "connectedVehicle";
    public static final String CURRENT_STOP = "currentStop";
    public static final String DEBUG_CONFIG = "debugConfig";
    public static final String DRIVER_SUPPORT = "driverSupport";
    public static final String EARNINGS = "earnings";
    public static final String EMERGENCY_HELP = "emergencyHelp";
    public static final String END_WORK = "endWork";
    public static final String FAQ = "faq";
    public static final String FEEDBACK = "feedback";
    public static final String GO_OFF_DUTY = "goOffDuty";
    public static final String GO_ON_DUTY = "goOnDuty";
    public static final String HEALTHCARE_SUBSIDY = "healthcareSubsidy";
    public static final Workflow INSTANCE = new Workflow();
    public static final String ITINERARY = "itinerary";
    public static final String LEARNING_PORTAL = "learningPortal";
    public static final String OFFERS = "offers";
    public static final String PICKUP = "pickup";
    public static final String PROFILE = "profile";
    public static final String REWARDS = "rewards";
    public static final String SCHEDULED_DRIVER_HOMESCREEN = "scheduled_driver_homescreen";
    public static final String SETTINGS = "settings";
    public static final String SIGN_OUT = "signOut";
    public static final String STANDINGS = "standings";
    public static final String YOUR_DASHBOARD = "yourDashboard";

    private Workflow() {
    }
}
