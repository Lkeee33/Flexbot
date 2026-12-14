package com.amazon.rabbit.android.questionverification.dagger;

import dagger.internal.ModuleAdapter;

/* JADX INFO: loaded from: classes10.dex */
public final class QuestionVerificationDaggerModule$$ModuleAdapter extends ModuleAdapter<QuestionVerificationDaggerModule> {
    private static final String[] INJECTS = {"members/com.amazon.rabbit.android.questionverification.presentation.optionalquestions.OptionalQuestionBuilder", "members/com.amazon.rabbit.android.questionverification.presentation.photoverification.reviewallphotos.ReviewAllPhotosBuilder", "members/com.amazon.rabbit.android.questionverification.presentation.textquestions.TextQuestionBuilder", "members/com.amazon.rabbit.android.questionverification.tasks.ShouldLaunchItemVerificationStateMachineTask", "members/com.amazon.rabbit.android.questionverification.tasks.FetchVerificationQuestionsTask", "members/com.amazon.rabbit.android.questionverification.tasks.GetValueAddedServicesTask", "members/com.amazon.rabbit.android.questionverification.tasks.SaveQuestionVerificationResultTask", "members/com.amazon.rabbit.android.questionverification.tasks.RetrieveQuestionVerificationResultTask", "members/com.amazon.rabbit.android.questionverification.tasks.shim.ProcessUpdatesTask", "members/com.amazon.rabbit.android.questionverification.tasks.shim.translator.TranslateItemVerificationStopTaskHandlerBuilder", "members/com.amazon.rabbit.android.questionverification.tasks.shim.VerificationStatusMapperTask", "members/com.amazon.rabbit.android.questionverification.tasks.shim.ProcessPINVerificationFailureTask"};
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public QuestionVerificationDaggerModule$$ModuleAdapter() {
        super(QuestionVerificationDaggerModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public QuestionVerificationDaggerModule newModule() {
        return new QuestionVerificationDaggerModule();
    }
}
