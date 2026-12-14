package com.amazon.rabbit.platform.authentication.ui.business.authentication;

import android.app.Activity;
import androidx.autofill.HintConstants;
import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import com.amazon.rabbit.platform.authentication.ui.business.authentication.models.Results;
import java.util.List;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AuthenticatorImpl.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0016J,\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\tH\u0016J\b\u0010\f\u001a\u00020\u0006H\u0016J\u0016\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\u000fJ&\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010\u0016J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\u000fJ\u001e\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\u001bJ\u001e\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\u001bJ\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010\u000e\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\u000fJ\u000e\u0010 \u001a\u00020\u0006H\u0096@¢\u0006\u0002\u0010!J\u0010\u0010\"\u001a\u0004\u0018\u00010#H\u0096@¢\u0006\u0002\u0010!J\u0016\u0010$\u001a\u00020%2\u0006\u0010\u000e\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\u000fJ\u0018\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010\u000e\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\u000fJ\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001eH\u0096@¢\u0006\u0002\u0010!J$\u0010)\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u000b2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\u001eH\u0096@¢\u0006\u0002\u0010,J,\u0010-\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020+0\u001eH\u0096@¢\u0006\u0002\u0010/J&\u00100\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u00104J\u001e\u00105\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u00101\u001a\u000202H\u0096@¢\u0006\u0002\u00106¨\u00067"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/AuthenticatorImpl;", "Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator;", "<init>", "()V", "createNewAccount", "Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/models/Results$Result;", "", "forgotPassword", "mfaCallback", "Lkotlin/Function0;", "newPasswordCallback", "", "isUserLoggedIn", "isCognitoAuthenticationTreatment", RabbitAuthenticationUIStateMachineActivity.USER_IDENTIFIER, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "login", "Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$LoginResponse;", HintConstants.AUTOFILL_HINT_USERNAME, "password", "activity", "Landroid/app/Activity;", "(Ljava/lang/String;Ljava/lang/String;Landroid/app/Activity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendResetPasswordCode", "", "confirmForgotPasswordCode", EzetapConstants.CODE, "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updatePassword", "getUserMFAPreference", "", "Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$MFAOption;", "mfaRequired", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUser", "Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$User;", "getAuthMethod", "Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$AuthMethod;", "getUserAccountStatus", "Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$AccountStatus;", "getSecurityQuestions", "updateSecurityQuestionsAndAnswers", "questionAndAnswers", "Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$SecurityQuestionAndAnswer;", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateAccountInfo", "questionsAndAnswers", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmAccountVerificationCode", "type", "Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$MFAType;", "confirmationCode", "(Ljava/lang/String;Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$MFAType;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resendConfirmationCode", "(Ljava/lang/String;Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/Authenticator$MFAType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AuthenticatorImpl implements Authenticator {
    @Override // com.amazon.rabbit.platform.authentication.ui.business.authentication.Authenticator
    public Object confirmAccountVerificationCode(String str, Authenticator.MFAType mFAType, String str2, Continuation<? super Boolean> continuation) {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.amazon.rabbit.platform.authentication.ui.business.authentication.Authenticator
    public Object confirmForgotPasswordCode(String str, String str2, Continuation<? super Unit> continuation) {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.amazon.rabbit.platform.authentication.ui.business.authentication.Authenticator
    public Results.Result<Boolean> createNewAccount() {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.amazon.rabbit.platform.authentication.ui.business.authentication.Authenticator
    public Results.Result<Boolean> forgotPassword(Function0<Boolean> mfaCallback, Function0<String> newPasswordCallback) {
        Intrinsics.checkNotNullParameter(mfaCallback, "mfaCallback");
        Intrinsics.checkNotNullParameter(newPasswordCallback, "newPasswordCallback");
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.amazon.rabbit.platform.authentication.ui.business.authentication.Authenticator
    public Object getAuthMethod(String str, Continuation<? super Authenticator.AuthMethod> continuation) {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.amazon.rabbit.platform.authentication.ui.business.authentication.Authenticator
    public Object getSecurityQuestions(Continuation<? super List<String>> continuation) {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.amazon.rabbit.platform.authentication.ui.business.authentication.Authenticator
    public Object getUser(Continuation<? super Authenticator.User> continuation) {
        return null;
    }

    @Override // com.amazon.rabbit.platform.authentication.ui.business.authentication.Authenticator
    public Object getUserAccountStatus(String str, Continuation<? super Authenticator.AccountStatus> continuation) {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.amazon.rabbit.platform.authentication.ui.business.authentication.Authenticator
    public Object getUserMFAPreference(String str, Continuation<? super List<Authenticator.MFAOption>> continuation) {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.amazon.rabbit.platform.authentication.ui.business.authentication.Authenticator
    public Object isCognitoAuthenticationTreatment(String str, Continuation<? super Boolean> continuation) {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.amazon.rabbit.platform.authentication.ui.business.authentication.Authenticator
    public boolean isUserLoggedIn() {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.amazon.rabbit.platform.authentication.ui.business.authentication.Authenticator
    public Object login(String str, String str2, Activity activity, Continuation<? super Authenticator.LoginResponse> continuation) {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.amazon.rabbit.platform.authentication.ui.business.authentication.Authenticator
    public Object mfaRequired(Continuation<? super Boolean> continuation) {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.amazon.rabbit.platform.authentication.ui.business.authentication.Authenticator
    public Object resendConfirmationCode(String str, Authenticator.MFAType mFAType, Continuation<? super Unit> continuation) {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.amazon.rabbit.platform.authentication.ui.business.authentication.Authenticator
    public Object sendResetPasswordCode(String str, Continuation<? super Unit> continuation) {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.amazon.rabbit.platform.authentication.ui.business.authentication.Authenticator
    public Object updateAccountInfo(String str, String str2, List<Authenticator.SecurityQuestionAndAnswer> list, Continuation<? super Unit> continuation) {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.amazon.rabbit.platform.authentication.ui.business.authentication.Authenticator
    public Object updatePassword(String str, String str2, Continuation<? super Unit> continuation) {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.amazon.rabbit.platform.authentication.ui.business.authentication.Authenticator
    public Object updateSecurityQuestionsAndAnswers(String str, List<Authenticator.SecurityQuestionAndAnswer> list, Continuation<? super Unit> continuation) {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }
}
