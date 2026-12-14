package com.amazon.rabbit.platform.authentication.ui.brics.securityquestions;

import com.amazon.rabbit.platform.authentication.ui.brics.securityquestions.models.SecurityQuestion;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SecurityQuestionsContract.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/brics/securityquestions/SecurityQuestionsContract;", "", "password", "", "securityQuestions", "", "Lcom/amazon/rabbit/platform/authentication/ui/brics/securityquestions/models/SecurityQuestion;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getPassword", "()Ljava/lang/String;", "getSecurityQuestions", "()Ljava/util/List;", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SecurityQuestionsContract {
    private final String password;
    private final List<SecurityQuestion> securityQuestions;

    public SecurityQuestionsContract(String password, List<SecurityQuestion> securityQuestions) {
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(securityQuestions, "securityQuestions");
        this.password = password;
        this.securityQuestions = securityQuestions;
    }

    public final String getPassword() {
        return this.password;
    }

    public final List<SecurityQuestion> getSecurityQuestions() {
        return this.securityQuestions;
    }
}
