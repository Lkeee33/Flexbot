package com.amplifyframework.auth.result.step;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.ObjectsCompat;
import com.amplifyframework.auth.AuthCodeDeliveryDetails;
import com.amplifyframework.auth.AuthFactorType;
import com.amplifyframework.auth.MFAType;
import com.amplifyframework.auth.TOTPSetupDetails;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes18.dex */
public final class AuthNextSignInStep {
    private final Map<String, String> additionalInfo;
    private final Set<MFAType> allowedMFATypes;
    private final Set<AuthFactorType> availableFactors;
    private final AuthCodeDeliveryDetails codeDeliveryDetails;
    private final AuthSignInStep signInStep;
    private final TOTPSetupDetails totpSetupDetails;

    public AuthNextSignInStep(@NonNull AuthSignInStep authSignInStep, @NonNull Map<String, String> map, @Nullable AuthCodeDeliveryDetails authCodeDeliveryDetails, @Nullable TOTPSetupDetails tOTPSetupDetails, @Nullable Set<MFAType> set, @Nullable Set<AuthFactorType> set2) {
        Objects.requireNonNull(authSignInStep);
        this.signInStep = authSignInStep;
        HashMap map2 = new HashMap();
        this.additionalInfo = map2;
        Objects.requireNonNull(map);
        map2.putAll(map);
        this.codeDeliveryDetails = authCodeDeliveryDetails;
        this.totpSetupDetails = tOTPSetupDetails;
        this.allowedMFATypes = set;
        this.availableFactors = set2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && AuthNextSignInStep.class == obj.getClass()) {
            AuthNextSignInStep authNextSignInStep = (AuthNextSignInStep) obj;
            if (ObjectsCompat.equals(getSignInStep(), authNextSignInStep.getSignInStep()) && ObjectsCompat.equals(getAdditionalInfo(), authNextSignInStep.getAdditionalInfo()) && ObjectsCompat.equals(getCodeDeliveryDetails(), authNextSignInStep.getCodeDeliveryDetails()) && ObjectsCompat.equals(getTotpSetupDetails(), authNextSignInStep.getTotpSetupDetails()) && ObjectsCompat.equals(getAllowedMFATypes(), authNextSignInStep.getAllowedMFATypes()) && ObjectsCompat.equals(getAvailableFactors(), authNextSignInStep.getAvailableFactors())) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public Map<String, String> getAdditionalInfo() {
        return this.additionalInfo;
    }

    @Nullable
    public Set<MFAType> getAllowedMFATypes() {
        return this.allowedMFATypes;
    }

    @Nullable
    public Set<AuthFactorType> getAvailableFactors() {
        return this.availableFactors;
    }

    @Nullable
    public AuthCodeDeliveryDetails getCodeDeliveryDetails() {
        return this.codeDeliveryDetails;
    }

    @NonNull
    public AuthSignInStep getSignInStep() {
        return this.signInStep;
    }

    @Nullable
    public TOTPSetupDetails getTotpSetupDetails() {
        return this.totpSetupDetails;
    }

    public int hashCode() {
        return ObjectsCompat.hash(getSignInStep(), getAdditionalInfo(), getCodeDeliveryDetails(), getTotpSetupDetails(), getAllowedMFATypes(), getAvailableFactors());
    }

    public String toString() {
        return "AuthNextSignInStep{signInStep=" + getSignInStep() + ", additionalInfo=" + getAdditionalInfo() + ", codeDeliveryDetails=" + getCodeDeliveryDetails() + ", totpSetupDetails=" + getTotpSetupDetails() + ", allowedMFATypes=" + getAllowedMFATypes() + ", availableFactors=" + getAvailableFactors() + AbstractJsonLexerKt.END_OBJ;
    }
}
