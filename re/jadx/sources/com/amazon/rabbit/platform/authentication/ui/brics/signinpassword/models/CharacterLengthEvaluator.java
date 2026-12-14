package com.amazon.rabbit.platform.authentication.ui.brics.signinpassword.models;

import kotlin.Metadata;

/* JADX INFO: compiled from: PasswordRequirement.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/brics/signinpassword/models/CharacterLengthEvaluator;", "Lcom/amazon/rabbit/platform/authentication/ui/brics/signinpassword/models/PasswordCriteriaEvaluator;", "minPasswordLength", "", "<init>", "(I)V", "evaluate", "", "password", "", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CharacterLengthEvaluator implements PasswordCriteriaEvaluator {
    private final int minPasswordLength;

    public CharacterLengthEvaluator(int i2) {
        this.minPasswordLength = i2;
    }

    @Override // com.amazon.rabbit.platform.authentication.ui.brics.signinpassword.models.PasswordCriteriaEvaluator
    public boolean evaluate(String password) {
        return password != null && password.length() >= this.minPasswordLength;
    }
}
