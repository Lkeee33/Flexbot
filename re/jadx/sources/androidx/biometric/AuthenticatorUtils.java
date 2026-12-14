package androidx.biometric;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
class AuthenticatorUtils {
    private static final int BIOMETRIC_CLASS_MASK = 32767;

    private AuthenticatorUtils() {
    }

    public static String convertToString(int i2) {
        if (i2 == 15) {
            return "BIOMETRIC_STRONG";
        }
        if (i2 == 255) {
            return "BIOMETRIC_WEAK";
        }
        if (i2 == 32768) {
            return "DEVICE_CREDENTIAL";
        }
        if (i2 != 32783) {
            return i2 != 33023 ? String.valueOf(i2) : "BIOMETRIC_WEAK | DEVICE_CREDENTIAL";
        }
        return "BIOMETRIC_STRONG | DEVICE_CREDENTIAL";
    }

    public static int getConsolidatedAuthenticators(@NonNull BiometricPrompt.PromptInfo promptInfo, @Nullable BiometricPrompt.CryptoObject cryptoObject) {
        if (promptInfo.getAllowedAuthenticators() != 0) {
            return promptInfo.getAllowedAuthenticators();
        }
        int i2 = cryptoObject != null ? 15 : 255;
        return promptInfo.isDeviceCredentialAllowed() ? 32768 | i2 : i2;
    }

    public static boolean isDeviceCredentialAllowed(int i2) {
        return (i2 & 32768) != 0;
    }

    public static boolean isSomeBiometricAllowed(int i2) {
        return (i2 & 32767) != 0;
    }

    public static boolean isSupportedCombination(int i2) {
        return i2 == 15 || i2 == 255 || i2 == 32768 || i2 == 32783 || i2 == 33023 || i2 == 0;
    }

    public static boolean isWeakBiometricAllowed(int i2) {
        return (i2 & 255) == 255;
    }
}
