package com.amazon.rabbit.doorstepservices.business.otp;

import android.content.SharedPreferences;
import com.amazon.rabbit.android.auth.MAPAuthenticator$3$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.RLog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BaseOTPVerificationStore.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0007\bf\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016J\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\u0010\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\u0014\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\tH\u0016J\u0018\u0010\u0016\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\tH\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/business/otp/BaseOTPVerificationStore;", "", "sharedPreferences", "Landroid/content/SharedPreferences;", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "storeOtpRetryAttemptsInSharedPref", "", "addressId", "", "otpRetryAttempts", "", "fetchOtpRetryAttemptsFromSharedPref", "storeResendAttemptsInSharedPref", "attempts", "fetchResendAttemptsFromSharedPref", "storeLastResendAttemptTimeInSharedPref", "timeInMillis", "", "fetchLastResendAttemptTimeInSharedPref", "storeOTPWorkflowStateMachineResult", "otpResult", "fetchOTPWorkflowStateMachineResult", "defaultValue", "Companion", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface BaseOTPVerificationStore {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final int MAX_RESEND_ATTEMPTS = 3;
    public static final int MAX_RETRIES = 3;
    public static final String OTP_RESEND_ATTEMPTS_REMAINING = "otpResendAttemptsRemaining";
    public static final String OTP_RETRY_ATTEMPTS_REMAINING = "otpRetryAttemptsRemaining";
    public static final String OTP_VERIFICATION_RESULT = "otpVerificationResult";

    /* JADX INFO: compiled from: BaseOTPVerificationStore.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/business/otp/BaseOTPVerificationStore$Companion;", "", "<init>", "()V", "MAX_RETRIES", "", "MAX_RESEND_ATTEMPTS", "OTP_RETRY_ATTEMPTS_REMAINING", "", "OTP_VERIFICATION_RESULT", "OTP_RESEND_ATTEMPTS_REMAINING", "OTP_LAST_RESEND_ATTEMPT_TIME", "DEFAULT_TIME", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final long DEFAULT_TIME = 0;
        public static final int MAX_RESEND_ATTEMPTS = 3;
        public static final int MAX_RETRIES = 3;
        private static final String OTP_LAST_RESEND_ATTEMPT_TIME = "otpLastResendAttemptTime";
        public static final String OTP_RESEND_ATTEMPTS_REMAINING = "otpResendAttemptsRemaining";
        public static final String OTP_RETRY_ATTEMPTS_REMAINING = "otpRetryAttemptsRemaining";
        public static final String OTP_VERIFICATION_RESULT = "otpVerificationResult";

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: BaseOTPVerificationStore.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static long fetchLastResendAttemptTimeInSharedPref(BaseOTPVerificationStore baseOTPVerificationStore, String addressId) {
            Intrinsics.checkNotNullParameter(addressId, "addressId");
            return BaseOTPVerificationStore.super.fetchLastResendAttemptTimeInSharedPref(addressId);
        }

        @Deprecated
        public static String fetchOTPWorkflowStateMachineResult(BaseOTPVerificationStore baseOTPVerificationStore, String addressId, String defaultValue) {
            Intrinsics.checkNotNullParameter(addressId, "addressId");
            Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
            return BaseOTPVerificationStore.super.fetchOTPWorkflowStateMachineResult(addressId, defaultValue);
        }

        @Deprecated
        public static int fetchOtpRetryAttemptsFromSharedPref(BaseOTPVerificationStore baseOTPVerificationStore, String addressId) {
            Intrinsics.checkNotNullParameter(addressId, "addressId");
            return BaseOTPVerificationStore.super.fetchOtpRetryAttemptsFromSharedPref(addressId);
        }

        @Deprecated
        public static int fetchResendAttemptsFromSharedPref(BaseOTPVerificationStore baseOTPVerificationStore, String addressId) {
            Intrinsics.checkNotNullParameter(addressId, "addressId");
            return BaseOTPVerificationStore.super.fetchResendAttemptsFromSharedPref(addressId);
        }

        @Deprecated
        public static void storeLastResendAttemptTimeInSharedPref(BaseOTPVerificationStore baseOTPVerificationStore, String addressId, long j2) {
            Intrinsics.checkNotNullParameter(addressId, "addressId");
            BaseOTPVerificationStore.super.storeLastResendAttemptTimeInSharedPref(addressId, j2);
        }

        @Deprecated
        public static void storeOTPWorkflowStateMachineResult(BaseOTPVerificationStore baseOTPVerificationStore, String addressId, String otpResult) {
            Intrinsics.checkNotNullParameter(addressId, "addressId");
            Intrinsics.checkNotNullParameter(otpResult, "otpResult");
            BaseOTPVerificationStore.super.storeOTPWorkflowStateMachineResult(addressId, otpResult);
        }

        @Deprecated
        public static void storeOtpRetryAttemptsInSharedPref(BaseOTPVerificationStore baseOTPVerificationStore, String addressId, int i2) {
            Intrinsics.checkNotNullParameter(addressId, "addressId");
            BaseOTPVerificationStore.super.storeOtpRetryAttemptsInSharedPref(addressId, i2);
        }

        @Deprecated
        public static void storeResendAttemptsInSharedPref(BaseOTPVerificationStore baseOTPVerificationStore, String addressId, int i2) {
            Intrinsics.checkNotNullParameter(addressId, "addressId");
            BaseOTPVerificationStore.super.storeResendAttemptsInSharedPref(addressId, i2);
        }
    }

    default long fetchLastResendAttemptTimeInSharedPref(String addressId) {
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        long j2 = getSharedPreferences().getLong(addressId + "otpLastResendAttemptTime", 0L);
        RLog.i("BaseOTPVerificationStore", "Retrieved " + j2 + " as last resend attempt time for address id " + addressId, (Throwable) null);
        return j2;
    }

    default String fetchOTPWorkflowStateMachineResult(String addressId, String defaultValue) {
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        String string = getSharedPreferences().getString(addressId + "otpVerificationResult", defaultValue);
        StringBuilder sb = new StringBuilder("Fetching OTP Verification result: ");
        sb.append(string);
        RLog.i("BaseOTPVerificationStore", sb.toString(), (Throwable) null);
        Intrinsics.checkNotNull(string);
        return string;
    }

    default int fetchOtpRetryAttemptsFromSharedPref(String addressId) {
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        int i2 = getSharedPreferences().getInt(addressId + "otpRetryAttemptsRemaining", 3);
        RLog.i("BaseOTPVerificationStore", MAPAuthenticator$3$$ExternalSyntheticOutline0.m(i2, "Fetching OTP Attempts for addressId ", addressId, ": "), (Throwable) null);
        return i2;
    }

    default int fetchResendAttemptsFromSharedPref(String addressId) {
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        int i2 = getSharedPreferences().getInt(addressId + "otpResendAttemptsRemaining", 3);
        RLog.i("BaseOTPVerificationStore", MAPAuthenticator$3$$ExternalSyntheticOutline0.m(i2, "Fetching OTP resend attempts for addressId ", addressId, ": "), (Throwable) null);
        return i2;
    }

    SharedPreferences getSharedPreferences();

    default void storeLastResendAttemptTimeInSharedPref(String addressId, long timeInMillis) {
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        getSharedPreferences().edit().putLong(addressId + "otpLastResendAttemptTime", timeInMillis).apply();
    }

    default void storeOTPWorkflowStateMachineResult(String addressId, String otpResult) {
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(otpResult, "otpResult");
        getSharedPreferences().edit().putString(addressId + "otpVerificationResult", otpResult).apply();
    }

    default void storeOtpRetryAttemptsInSharedPref(String addressId, int otpRetryAttempts) {
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        getSharedPreferences().edit().putInt(addressId + "otpRetryAttemptsRemaining", otpRetryAttempts).apply();
    }

    default void storeResendAttemptsInSharedPref(String addressId, int attempts) {
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        getSharedPreferences().edit().putInt(addressId + "otpResendAttemptsRemaining", attempts).apply();
    }
}
