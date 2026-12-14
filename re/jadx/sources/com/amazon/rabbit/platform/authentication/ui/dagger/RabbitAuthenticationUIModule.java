package com.amazon.rabbit.platform.authentication.ui.dagger;

import com.amazon.rabbit.platform.authentication.ui.brics.challengeverification.ChallengeVerificationBuilder;
import com.amazon.rabbit.platform.authentication.ui.brics.challengeverification.ChallengeVerificationInteractor;
import com.amazon.rabbit.platform.authentication.ui.brics.evaluateinitailauthworkflow.taskhandler.EvaluateInitialAuthWorkflowTaskHandlerBuilder;
import com.amazon.rabbit.platform.authentication.ui.brics.mfaverificationoptions.MFAVerificationOptionsBuilder;
import com.amazon.rabbit.platform.authentication.ui.brics.securityquestions.SecurityQuestionsBuilder;
import com.amazon.rabbit.platform.authentication.ui.brics.securityquestions.taskhandler.SecurityQuestionsTaskHandlerBuilder;
import com.amazon.rabbit.platform.authentication.ui.brics.signinemail.SignInUsernameBuilder;
import com.amazon.rabbit.platform.authentication.ui.brics.signinpassword.SignInPasswordBuilder;
import com.amazon.rabbit.platform.authentication.ui.statemachine.RabbitAuthenticationUIStateMachineSynchronizer;
import dagger.Module;

/* JADX INFO: loaded from: classes16.dex */
@Module(complete = false, injects = {RabbitAuthenticationUIStateMachineSynchronizer.class, ChallengeVerificationBuilder.class, MFAVerificationOptionsBuilder.class, EvaluateInitialAuthWorkflowTaskHandlerBuilder.class, ChallengeVerificationInteractor.class, SignInPasswordBuilder.class, SignInUsernameBuilder.class, SecurityQuestionsBuilder.class, SecurityQuestionsTaskHandlerBuilder.class}, library = true)
public class RabbitAuthenticationUIModule {
}
