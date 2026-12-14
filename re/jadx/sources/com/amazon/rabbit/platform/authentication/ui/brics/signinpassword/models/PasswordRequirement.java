package com.amazon.rabbit.platform.authentication.ui.brics.signinpassword.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PasswordRequirement.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/brics/signinpassword/models/PasswordRequirement;", "", "criteriaLabel", "", "evaluatorFunction", "Lcom/amazon/rabbit/platform/authentication/ui/brics/signinpassword/models/PasswordCriteriaEvaluator;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/platform/authentication/ui/brics/signinpassword/models/PasswordCriteriaEvaluator;)V", "getCriteriaLabel", "()Ljava/lang/String;", "getEvaluatorFunction", "()Lcom/amazon/rabbit/platform/authentication/ui/brics/signinpassword/models/PasswordCriteriaEvaluator;", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PasswordRequirement {
    private final String criteriaLabel;
    private final PasswordCriteriaEvaluator evaluatorFunction;

    public PasswordRequirement(String criteriaLabel, PasswordCriteriaEvaluator evaluatorFunction) {
        Intrinsics.checkNotNullParameter(criteriaLabel, "criteriaLabel");
        Intrinsics.checkNotNullParameter(evaluatorFunction, "evaluatorFunction");
        this.criteriaLabel = criteriaLabel;
        this.evaluatorFunction = evaluatorFunction;
    }

    public final String getCriteriaLabel() {
        return this.criteriaLabel;
    }

    public final PasswordCriteriaEvaluator getEvaluatorFunction() {
        return this.evaluatorFunction;
    }
}
