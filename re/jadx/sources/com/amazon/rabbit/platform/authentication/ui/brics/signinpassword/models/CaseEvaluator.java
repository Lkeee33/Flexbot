package com.amazon.rabbit.platform.authentication.ui.brics.signinpassword.models;

import com.amazon.eva.core.config.secsv2.model.Keys;
import kotlin.Metadata;
import kotlin.text.Regex;

/* JADX INFO: compiled from: PasswordRequirement.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\tH\u0002J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/brics/signinpassword/models/CaseEvaluator;", "Lcom/amazon/rabbit/platform/authentication/ui/brics/signinpassword/models/PasswordCriteriaEvaluator;", "upperCaseRequired", "", "lowerCaseRequired", "<init>", "(ZZ)V", "evaluate", "password", "", "hasUpperCaseChar", Keys.STR, "hasLowerCaseChar", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CaseEvaluator implements PasswordCriteriaEvaluator {
    private final boolean lowerCaseRequired;
    private final boolean upperCaseRequired;

    public CaseEvaluator(boolean z2, boolean z3) {
        this.upperCaseRequired = z2;
        this.lowerCaseRequired = z3;
    }

    private final boolean hasLowerCaseChar(String str) {
        if (str != null) {
            return new Regex("[a-z]").containsMatchIn(str);
        }
        return false;
    }

    private final boolean hasUpperCaseChar(String str) {
        if (str != null) {
            return new Regex("[A-Z]").containsMatchIn(str);
        }
        return false;
    }

    @Override // com.amazon.rabbit.platform.authentication.ui.brics.signinpassword.models.PasswordCriteriaEvaluator
    public boolean evaluate(String password) {
        boolean z2 = this.lowerCaseRequired;
        if (!z2 && !z2) {
            return true;
        }
        if (password != null) {
            boolean z3 = this.upperCaseRequired;
            if (z3 && z2) {
                return hasUpperCaseChar(password) && hasLowerCaseChar(password);
            }
            if (z3) {
                return hasUpperCaseChar(password);
            }
            if (z2) {
                return hasLowerCaseChar(password);
            }
        }
        return false;
    }
}
