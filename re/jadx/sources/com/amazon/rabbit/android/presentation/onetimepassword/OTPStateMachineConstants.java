package com.amazon.rabbit.android.presentation.onetimepassword;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.gallery.main.GalleryBricExtras;
import com.amazon.rabbit.android.minerva.JourneyIdentitySnapshotProvider;
import com.amazon.rabbit.android.presentation.avd.AgeVerifiedDeliveryActivity;
import kotlin.Metadata;

/* JADX INFO: compiled from: OTPStateMachineConstants.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b#\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/amazon/rabbit/android/presentation/onetimepassword/OTPStateMachineConstants;", "", "<init>", "()V", "OTP_DATA_RESOURCE", "", "ON_DEMAND_OTP_DATA_RESOURCE", "DO_NOT_DELIVER_PACKAGES_HEADER", "DO_NOT_DELIVER_PACKAGES_CONTENT", "ACKNOWLEDGEMENT_HEADER", "ACKNOWLEDGEMENT_CONTENT", "ACKNOWLEDGEMENT_CONSENT_TEXT", "ACKNOWLEDGEMENT_BUTTON_TEXT", "TOOLBAR_TITLE", "IS_FALLBACK_ENABLED", "ATTEMPTS_REMAINING", GalleryBricExtras.STOP_ID, AgeVerifiedDeliveryActivity.RECIPIENT_NAME, "HASHED_VERIFICATION_CODE", "SCANNABLE_ID", "ADDRESS_ID", "TR_ID", "OTP_DATA", "RETRIGGER_MESSAGE", "STRINGS", "EXPANDER_CONTENT", "HELP_MENU_OPTIONS", "UNABLE_TO_DELIVER", "USE_IN_APP_CHAT", "WORKFLOW_RESULT", "TR_DATA_LIST", "ON_DEMAND_OTP_GENERATION_REQUEST_DATA", "ON_DEMAND_OTP_GENERATION_RESPONSE_DATA", "STATUS", "WORKFLOW_TYPE", "CUSTOMER_ADDRESS_ID", "DIRECTED_CUSTOMER_ID", JourneyIdentitySnapshotProvider.KEY_MARKETPLACE_ID, "USE_CASE", "PACKAGE_INFO", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OTPStateMachineConstants {
    public static final int $stable = 0;
    public static final String ACKNOWLEDGEMENT_BUTTON_TEXT = "acknowledgementButtonText";
    public static final String ACKNOWLEDGEMENT_CONSENT_TEXT = "acknowledgementConsentText";
    public static final String ACKNOWLEDGEMENT_CONTENT = "acknowledgementContent";
    public static final String ACKNOWLEDGEMENT_HEADER = "acknowledgementHeader";
    public static final String ADDRESS_ID = "addressId";
    public static final String ATTEMPTS_REMAINING = "attemptsRemaining";
    public static final String CUSTOMER_ADDRESS_ID = "customerAddressId";
    public static final String DIRECTED_CUSTOMER_ID = "directedCustomerId";
    public static final String DO_NOT_DELIVER_PACKAGES_CONTENT = "doNotDeliverPackagesContent";
    public static final String DO_NOT_DELIVER_PACKAGES_HEADER = "doNotDeliverPackagesHeader";
    public static final String EXPANDER_CONTENT = "enterPasswordContents";
    public static final String HASHED_VERIFICATION_CODE = "hashedVerificationCode";
    public static final String HELP_MENU_OPTIONS = "helpMenuOptions";
    public static final OTPStateMachineConstants INSTANCE = new OTPStateMachineConstants();
    public static final String IS_FALLBACK_ENABLED = "isFallbackEnabled";
    public static final String MARKETPLACE_ID = "marketplaceId";
    public static final String ON_DEMAND_OTP_DATA_RESOURCE = "rabbit:doorstepservices:OnDemandOTPStateMachineDataSynchronizer";
    public static final String ON_DEMAND_OTP_GENERATION_REQUEST_DATA = "onDemandOtpGenerationRequestData";
    public static final String ON_DEMAND_OTP_GENERATION_RESPONSE_DATA = "onDemandOtpGenerationResponseData";
    public static final String OTP_DATA = "otpData";
    public static final String OTP_DATA_RESOURCE = "rabbit:doorstepservices:OTPStateMachineDataSynchronizer";
    public static final String PACKAGE_INFO = "packageInfoList";
    public static final String RECIPIENT_NAME = "recipientName";
    public static final String RETRIGGER_MESSAGE = "retriggerMessage";
    public static final String SCANNABLE_ID = "scannableId";
    public static final String STATUS = "status";
    public static final String STOP_ID = "stopId";
    public static final String STRINGS = "strings";
    public static final String TOOLBAR_TITLE = "toolbarTitle";
    public static final String TR_DATA_LIST = "trDataList";
    public static final String TR_ID = "trIdList";
    public static final String UNABLE_TO_DELIVER = "unableToDeliver";
    public static final String USE_CASE = "useCase";
    public static final String USE_IN_APP_CHAT = "useInAppChat";
    public static final String WORKFLOW_RESULT = "workflowResult";
    public static final String WORKFLOW_TYPE = "workflowType";

    private OTPStateMachineConstants() {
    }
}
