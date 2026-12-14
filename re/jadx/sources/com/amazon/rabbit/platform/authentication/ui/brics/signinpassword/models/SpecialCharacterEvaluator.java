package com.amazon.rabbit.platform.authentication.ui.brics.signinpassword.models;

import kotlin.Metadata;
import kotlin.text.Regex;

/* JADX INFO: compiled from: PasswordRequirement.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/brics/signinpassword/models/SpecialCharacterEvaluator;", "Lcom/amazon/rabbit/platform/authentication/ui/brics/signinpassword/models/PasswordCriteriaEvaluator;", "specialCharacterRequired", "", "<init>", "(Z)V", "evaluate", "password", "", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SpecialCharacterEvaluator implements PasswordCriteriaEvaluator {
    private final boolean specialCharacterRequired;

    public SpecialCharacterEvaluator(boolean z2) {
        this.specialCharacterRequired = z2;
    }

    @Override // com.amazon.rabbit.platform.authentication.ui.brics.signinpassword.models.PasswordCriteriaEvaluator
    public boolean evaluate(String password) {
        if (!this.specialCharacterRequired) {
            return true;
        }
        if (password != null) {
            return new Regex(this.specialCharacterRequired ? "[^0-9a-zA-Z]" : "*").containsMatchIn(password);
        }
        return false;
    }
}
