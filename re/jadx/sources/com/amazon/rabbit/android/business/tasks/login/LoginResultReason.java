package com.amazon.rabbit.android.business.tasks.login;

import com.amazon.rabbit.common.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'REAUTHENTICATION_SUCCESSFUL' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes28.dex */
public final class LoginResultReason {
    private static final /* synthetic */ LoginResultReason[] $VALUES;
    public static final LoginResultReason ACTIVE;
    public static final LoginResultReason AUTHENTICATION_ERROR;
    public static final LoginResultReason AUTHENTICATION_FAILED;
    public static final LoginResultReason AUTHENTICATION_FAILED_TAS;
    public static final LoginResultReason AUTHENTICATION_SUCCESSFUL;
    public static final LoginResultReason INACTIVE_DP;
    public static final LoginResultReason INACTIVE_DSP;
    public static final LoginResultReason INACTIVE_DSP_LEGACY;
    public static final LoginResultReason INELIGIBLE_ACCOUNT_TYPE;
    public static final LoginResultReason KEY_VALIDATED_AND_UPDATED;
    public static final LoginResultReason NETWORK_FAILURE;
    public static final LoginResultReason NOT_VALID_TRANSPORTER;
    public static final LoginResultReason OFFBOARDED_DP;
    public static final LoginResultReason OFFBOARDED_DSP;
    public static final LoginResultReason ONBOARDING_DP;
    public static final LoginResultReason ONBOARDING_DSP;
    public static final LoginResultReason ONBOARDING_DSP_LEGACY;
    public static final LoginResultReason REAUTHENTICATION_KEY_MISMATCH;
    public static final LoginResultReason REAUTHENTICATION_KEY_UPDATION_FAILS;
    public static final LoginResultReason REAUTHENTICATION_MIS_MATCH;
    public static final LoginResultReason REAUTHENTICATION_NULL_KEY;
    public static final LoginResultReason REAUTHENTICATION_SUCCESSFUL;
    public static final LoginResultReason REGION_NOT_UPDATED;
    public static final LoginResultReason REGISTRATION_FAILED;
    public static final LoginResultReason REGISTRATION_FAILED_TAS_400;
    public static final LoginResultReason REGISTRATION_FAILED_TAS_5XX;
    public static final LoginResultReason UNSUPPORTED_REGION;
    private final Integer errorRef;
    private final LoginResultCode loginResultCode;

    public enum LoginResultCode {
        ONBOARDING,
        REJECTED,
        VALID,
        REGISTER_FAILED,
        REGISTER_FAILED_TAS_5XX,
        REGISTER_FAILED_TAS_400
    }

    private static /* synthetic */ LoginResultReason[] $values() {
        return new LoginResultReason[]{REAUTHENTICATION_SUCCESSFUL, REAUTHENTICATION_MIS_MATCH, AUTHENTICATION_SUCCESSFUL, AUTHENTICATION_FAILED, AUTHENTICATION_ERROR, NETWORK_FAILURE, NOT_VALID_TRANSPORTER, REGION_NOT_UPDATED, UNSUPPORTED_REGION, REGISTRATION_FAILED_TAS_400, REGISTRATION_FAILED_TAS_5XX, REGISTRATION_FAILED, ACTIVE, INACTIVE_DP, INACTIVE_DSP_LEGACY, INACTIVE_DSP, OFFBOARDED_DP, OFFBOARDED_DSP, ONBOARDING_DP, ONBOARDING_DSP_LEGACY, ONBOARDING_DSP, REAUTHENTICATION_NULL_KEY, REAUTHENTICATION_KEY_MISMATCH, REAUTHENTICATION_KEY_UPDATION_FAILS, AUTHENTICATION_FAILED_TAS, KEY_VALIDATED_AND_UPDATED, INELIGIBLE_ACCOUNT_TYPE};
    }

    static {
        LoginResultCode loginResultCode = LoginResultCode.VALID;
        REAUTHENTICATION_SUCCESSFUL = new LoginResultReason("REAUTHENTICATION_SUCCESSFUL", 0, loginResultCode, null);
        LoginResultCode loginResultCode2 = LoginResultCode.REJECTED;
        REAUTHENTICATION_MIS_MATCH = new LoginResultReason("REAUTHENTICATION_MIS_MATCH", 1, loginResultCode2, Integer.valueOf(R.string.ratil_error_incorrect_login_credentials));
        AUTHENTICATION_SUCCESSFUL = new LoginResultReason("AUTHENTICATION_SUCCESSFUL", 2, loginResultCode, null);
        AUTHENTICATION_FAILED = new LoginResultReason("AUTHENTICATION_FAILED", 3, loginResultCode2, Integer.valueOf(R.string.ratil_error_incorrect_login_credentials));
        AUTHENTICATION_ERROR = new LoginResultReason("AUTHENTICATION_ERROR", 4, loginResultCode2, Integer.valueOf(R.string.ratil_authentication_server_error));
        NETWORK_FAILURE = new LoginResultReason("NETWORK_FAILURE", 5, loginResultCode2, Integer.valueOf(R.string.ratil_no_network_connectivity));
        LoginResultCode loginResultCode3 = LoginResultCode.ONBOARDING;
        NOT_VALID_TRANSPORTER = new LoginResultReason("NOT_VALID_TRANSPORTER", 6, loginResultCode3, null);
        REGION_NOT_UPDATED = new LoginResultReason("REGION_NOT_UPDATED", 7, loginResultCode2, Integer.valueOf(R.string.ratil_region_not_updated));
        UNSUPPORTED_REGION = new LoginResultReason("UNSUPPORTED_REGION", 8, loginResultCode2, Integer.valueOf(R.string.ratil_region_not_supported));
        REGISTRATION_FAILED_TAS_400 = new LoginResultReason("REGISTRATION_FAILED_TAS_400", 9, LoginResultCode.REGISTER_FAILED_TAS_400, null);
        REGISTRATION_FAILED_TAS_5XX = new LoginResultReason("REGISTRATION_FAILED_TAS_5XX", 10, LoginResultCode.REGISTER_FAILED_TAS_5XX, null);
        REGISTRATION_FAILED = new LoginResultReason("REGISTRATION_FAILED", 11, LoginResultCode.REGISTER_FAILED, null);
        ACTIVE = new LoginResultReason("ACTIVE", 12, loginResultCode, null);
        INACTIVE_DP = new LoginResultReason("INACTIVE_DP", 13, loginResultCode, null);
        INACTIVE_DSP_LEGACY = new LoginResultReason("INACTIVE_DSP_LEGACY", 14, loginResultCode2, Integer.valueOf(R.string.ratil_da_operational_status_inactive));
        INACTIVE_DSP = new LoginResultReason("INACTIVE_DSP", 15, loginResultCode, null);
        OFFBOARDED_DP = new LoginResultReason("OFFBOARDED_DP", 16, loginResultCode2, Integer.valueOf(R.string.ratil_dp_operational_status_error));
        OFFBOARDED_DSP = new LoginResultReason("OFFBOARDED_DSP", 17, loginResultCode2, Integer.valueOf(R.string.ratil_da_operational_status_offboarded));
        ONBOARDING_DP = new LoginResultReason("ONBOARDING_DP", 18, loginResultCode3, null);
        ONBOARDING_DSP_LEGACY = new LoginResultReason("ONBOARDING_DSP_LEGACY", 19, loginResultCode2, Integer.valueOf(R.string.ratil_da_operational_status_onboarding));
        ONBOARDING_DSP = new LoginResultReason("ONBOARDING_DSP", 20, loginResultCode3, null);
        REAUTHENTICATION_NULL_KEY = new LoginResultReason("REAUTHENTICATION_NULL_KEY", 21, loginResultCode2, null);
        REAUTHENTICATION_KEY_MISMATCH = new LoginResultReason("REAUTHENTICATION_KEY_MISMATCH", 22, loginResultCode2, null);
        REAUTHENTICATION_KEY_UPDATION_FAILS = new LoginResultReason("REAUTHENTICATION_KEY_UPDATION_FAILS", 23, loginResultCode2, null);
        AUTHENTICATION_FAILED_TAS = new LoginResultReason("AUTHENTICATION_FAILED_TAS", 24, loginResultCode2, Integer.valueOf(R.string.ratil_error_incorrect_login_credentials));
        KEY_VALIDATED_AND_UPDATED = new LoginResultReason("KEY_VALIDATED_AND_UPDATED", 25, loginResultCode, null);
        INELIGIBLE_ACCOUNT_TYPE = new LoginResultReason("INELIGIBLE_ACCOUNT_TYPE", 26, loginResultCode2, Integer.valueOf(R.string.ratil_ineligible_account_type));
        $VALUES = $values();
    }

    private LoginResultReason(String str, int i2, LoginResultCode loginResultCode, Integer num) {
        super(str, i2);
        this.loginResultCode = loginResultCode;
        this.errorRef = num;
    }

    public static LoginResultReason valueOf(String str) {
        return (LoginResultReason) Enum.valueOf(LoginResultReason.class, str);
    }

    public static LoginResultReason[] values() {
        return (LoginResultReason[]) $VALUES.clone();
    }

    public Integer getErrorRef() {
        return this.errorRef;
    }

    public LoginResultCode getLoginResultCode() {
        return this.loginResultCode;
    }
}
