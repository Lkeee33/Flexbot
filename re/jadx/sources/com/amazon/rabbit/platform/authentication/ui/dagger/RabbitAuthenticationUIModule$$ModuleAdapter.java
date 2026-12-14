package com.amazon.rabbit.platform.authentication.ui.dagger;

import dagger.internal.ModuleAdapter;

/* JADX INFO: loaded from: classes16.dex */
public final class RabbitAuthenticationUIModule$$ModuleAdapter extends ModuleAdapter<RabbitAuthenticationUIModule> {
    private static final String[] INJECTS = {"members/com.amazon.rabbit.platform.authentication.ui.statemachine.RabbitAuthenticationUIStateMachineSynchronizer", "members/com.amazon.rabbit.platform.authentication.ui.brics.challengeverification.ChallengeVerificationBuilder", "members/com.amazon.rabbit.platform.authentication.ui.brics.mfaverificationoptions.MFAVerificationOptionsBuilder", "members/com.amazon.rabbit.platform.authentication.ui.brics.evaluateinitailauthworkflow.taskhandler.EvaluateInitialAuthWorkflowTaskHandlerBuilder", "members/com.amazon.rabbit.platform.authentication.ui.brics.challengeverification.ChallengeVerificationInteractor", "members/com.amazon.rabbit.platform.authentication.ui.brics.signinpassword.SignInPasswordBuilder", "members/com.amazon.rabbit.platform.authentication.ui.brics.signinemail.SignInUsernameBuilder", "members/com.amazon.rabbit.platform.authentication.ui.brics.securityquestions.SecurityQuestionsBuilder", "members/com.amazon.rabbit.platform.authentication.ui.brics.securityquestions.taskhandler.SecurityQuestionsTaskHandlerBuilder"};
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public RabbitAuthenticationUIModule$$ModuleAdapter() {
        super(RabbitAuthenticationUIModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public RabbitAuthenticationUIModule newModule() {
        return new RabbitAuthenticationUIModule();
    }
}
