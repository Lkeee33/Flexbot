package com.amazon.rabbit.android.annotations;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: DestinationPackage.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\bI\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bK¨\u0006L"}, d2 = {"Lcom/amazon/rabbit/android/annotations/DestinationPackage;", "", "fullName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getFullName", "()Ljava/lang/String;", "RabbitAMXLOnroad", "RabbitAstrotrain", "RabbitIronhideHelper", "RabbitPaymentsSDK", "RabbitAndroidAccessPoints", "RabbitAndroidAccessInformation", "RabbitSecureAccessFeedbackAndroid", "RabbitAndroidNewsfeed", "RabbitCommunicationAndroid", "RabbitDeepLinkingAndroid", "RabbitAndroidPushNotification", "RabbitLocalRushRetailKotlin", "RabbitUnifiedPickupsKotlin", "RabbitAndroidDoorStepServices", "RabbitAndroidQuestionVerification", "LhyCommonPublic", "LhyCommonImpl", "RabbitAndroidOnRoad", "LastHundredYardsAndroid", "MapsEngagementAndroidModel", "ItineraryCommonPublic", "ItineraryCommonImpl", "RabbitAndroidItinerary", "RabbitAndroidNavigation", "RabbitAndroidNavigationPublic", "RabbitAndroidNavigationImpl", "RabbitGuidance", "RabbitBreaks", "RabbitAndroidRoutePause", "RabbitTransporterMotivation", "RabbitWorkHoursEnforcement", "RabbitAVDAndroid", "RabbitForwardNodeKotlin", "RabbitCheckinKotlin", "RabbitTransporterDutySessionKotlin", "RabbitUTRUIKotlin", "RabbitPickupKotlin", "RabbitPickupModelsKotlin", "RabbitPickupUtilitiesKotlin", "RabbitPickupPrerequisitesKotlin", "RabbitRouteAssignmentKotlin", "RabbitReturnsKotlin", "RabbitUTRGatingKotlin", "RabbitUTRTelemetryKotlin", "RabbitReasonSelectionKotlin", "RabbitAndroidStandardDelivery", "RabbitAndroidSecureDelivery", "RabbitPhotoOnDeliveryKotlin", "RabbitReusablePhotoComponent", "RabbitAndroidGeofenceKotlin", "RabbitRobotDeliveryKotlin", "RabbitContextualFeedbackAndroid", "RabbitDeliveryInstructionFeedbackIngressKotlin", "RabbitInAppQuestionsKotlin", "RabbitFeedbackAndroid", "RabbitWorkloadFeedbackKotlin", "RabbitAndroidDarkMode", "RabbitMapsMessageBusIntegrationAndroid", "RabbitMessageBrokerIntegrationAndroid", "RabbitExecutionEventsServiceAndroid", "RabbitAndroidPolaroid", "RabbitAndroidTextTranslation", "RabbitSafeguard", "RabbitBunnyIntegrationAndroid", "FlexSchedulingKotlin", "RabbitJJAndroid", "TBD", "DEPRECATE", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum DestinationPackage {
    RabbitAMXLOnroad("RabbitAMXLOnroad-Kotlin"),
    RabbitAstrotrain("RabbitAstrotrain-Kotlin"),
    RabbitIronhideHelper("RabbitIronhideHelper-Kotlin"),
    RabbitPaymentsSDK("RabbitPaymentsSDK"),
    RabbitAndroidAccessPoints("RabbitAndroidAccessPoints"),
    RabbitAndroidAccessInformation("RabbitAndroidAccessInformation"),
    RabbitSecureAccessFeedbackAndroid("RabbitSecureAccessFeedback-Android"),
    RabbitAndroidNewsfeed("RabbitAndroidNewsfeed"),
    RabbitCommunicationAndroid("RabbitCommunication-android"),
    RabbitDeepLinkingAndroid("RabbitDeepLinking-Android"),
    RabbitAndroidPushNotification("RabbitAndroidPushNotification"),
    RabbitLocalRushRetailKotlin("RabbitLocalRushRetail-Kotlin"),
    RabbitUnifiedPickupsKotlin("RabbitUnifiedPickups-Kotlin"),
    RabbitAndroidDoorStepServices("RabbitAndroidDoorStepServices"),
    RabbitAndroidQuestionVerification("RabbitAndroidQuestionVerification"),
    LhyCommonPublic("RabbitAndroidLhyCommon-Public"),
    LhyCommonImpl("RabbitAndroidLhyCommon-Impl"),
    RabbitAndroidOnRoad("RabbitAndroidOnRoad"),
    LastHundredYardsAndroid("LastHundredYardsAndroid"),
    MapsEngagementAndroidModel("MapsEngagementAndroidModel"),
    ItineraryCommonPublic("RabbitAndroidItineraryCommon-Public"),
    ItineraryCommonImpl("RabbitAndroidItineraryCommon-Impl"),
    RabbitAndroidItinerary("RabbitAndroidItinerary"),
    RabbitAndroidNavigation("RabbitAndroidNavigation-UI"),
    RabbitAndroidNavigationPublic("RabbitAndroidNavigationCommon-Public"),
    RabbitAndroidNavigationImpl("RabbitAndroidNavigationCommon-Impl"),
    RabbitGuidance("RabbitGuidance-Kotlin"),
    RabbitBreaks("RabbitBreaks-Kotlin"),
    RabbitAndroidRoutePause("RabbitAndroidRoutePause"),
    RabbitTransporterMotivation("RabbitTransporterMotivation-Kotlin"),
    RabbitWorkHoursEnforcement("RabbitWorkHoursEnforcement-Kotlin"),
    RabbitAVDAndroid("RabbitAVDAndroid"),
    RabbitForwardNodeKotlin("RabbitForwardNode-Kotlin"),
    RabbitCheckinKotlin("RabbitCheckin-Kotlin"),
    RabbitTransporterDutySessionKotlin("RabbitTransporterDutySession-Kotlin"),
    RabbitUTRUIKotlin("RabbitUTRUI-Kotlin"),
    RabbitPickupKotlin("RabbitPickup-Kotlin"),
    RabbitPickupModelsKotlin("RabbitPickupModels-Kotlin"),
    RabbitPickupUtilitiesKotlin("RabbitPickupUtilities-Kotlin"),
    RabbitPickupPrerequisitesKotlin("RabbitPickupPrerequisites-Kotlin"),
    RabbitRouteAssignmentKotlin("RabbitRouteAssignment-Kotlin"),
    RabbitReturnsKotlin("RabbitReturns-Kotlin"),
    RabbitUTRGatingKotlin("RabbitUTRGating-Kotlin"),
    RabbitUTRTelemetryKotlin("RabbitUTRTelemetry-Kotlin"),
    RabbitReasonSelectionKotlin("RabbitReasonSelection-Kotlin"),
    RabbitAndroidStandardDelivery("RabbitAndroidStandardDelivery"),
    RabbitAndroidSecureDelivery("RabbitAndroidSecureDelivery"),
    RabbitPhotoOnDeliveryKotlin("RabbitPhotoOnDelivery-Kotlin"),
    RabbitReusablePhotoComponent("RabbitReusablePhotoComponent-Kotlin"),
    RabbitAndroidGeofenceKotlin("RabbitAndroidGeofence-Kotlin"),
    RabbitRobotDeliveryKotlin("RabbitRobotDelivery-Kotlin"),
    RabbitContextualFeedbackAndroid("RabbitContextualFeedbackAndroid"),
    RabbitDeliveryInstructionFeedbackIngressKotlin("RabbitDeliveryInstructionFeedbackIngress-Kotlin"),
    RabbitInAppQuestionsKotlin("RabbitInAppQuestions-Kotlin"),
    RabbitFeedbackAndroid("RabbitFeedback-Android"),
    RabbitWorkloadFeedbackKotlin("RabbitWorkloadFeedback-Kotlin"),
    RabbitAndroidDarkMode("RabbitAndroidDarkMode"),
    RabbitMapsMessageBusIntegrationAndroid("RabbitMapsMessageBusIntegration-Android"),
    RabbitMessageBrokerIntegrationAndroid("RabbitMessageBrokerIntegration-Android"),
    RabbitExecutionEventsServiceAndroid("RabbitExecutionEventsService-Android"),
    RabbitAndroidPolaroid("RabbitAndroidPolaroid"),
    RabbitAndroidTextTranslation("RabbitAndroidTextTranslation"),
    RabbitSafeguard("RabbitSafeguard-Android"),
    RabbitBunnyIntegrationAndroid("RabbitBunnyIntegration-Android"),
    FlexSchedulingKotlin("FlexScheduling-Kotlin"),
    RabbitJJAndroid("RabbitJJAndroid"),
    TBD("TBD"),
    DEPRECATE("DEPRECATE");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String fullName;

    DestinationPackage(String str) {
        this.fullName = str;
    }

    public static EnumEntries<DestinationPackage> getEntries() {
        return $ENTRIES;
    }

    public final String getFullName() {
        return this.fullName;
    }
}
