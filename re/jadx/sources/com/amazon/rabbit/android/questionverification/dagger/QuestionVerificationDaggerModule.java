package com.amazon.rabbit.android.questionverification.dagger;

import com.amazon.rabbit.android.questionverification.presentation.optionalquestions.OptionalQuestionBuilder;
import com.amazon.rabbit.android.questionverification.presentation.photoverification.reviewallphotos.ReviewAllPhotosBuilder;
import com.amazon.rabbit.android.questionverification.presentation.textquestions.TextQuestionBuilder;
import com.amazon.rabbit.android.questionverification.tasks.FetchVerificationQuestionsTask;
import com.amazon.rabbit.android.questionverification.tasks.GetValueAddedServicesTask;
import com.amazon.rabbit.android.questionverification.tasks.RetrieveQuestionVerificationResultTask;
import com.amazon.rabbit.android.questionverification.tasks.SaveQuestionVerificationResultTask;
import com.amazon.rabbit.android.questionverification.tasks.ShouldLaunchItemVerificationStateMachineTask;
import com.amazon.rabbit.android.questionverification.tasks.shim.ProcessPINVerificationFailureTask;
import com.amazon.rabbit.android.questionverification.tasks.shim.ProcessUpdatesTask;
import com.amazon.rabbit.android.questionverification.tasks.shim.VerificationStatusMapperTask;
import com.amazon.rabbit.android.questionverification.tasks.shim.translator.TranslateItemVerificationStopTaskHandlerBuilder;
import dagger.Module;
import kotlin.Metadata;

/* JADX INFO: compiled from: QuestionVerificationDaggerModule.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/dagger/QuestionVerificationDaggerModule;", "", "<init>", "()V", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module(complete = false, injects = {OptionalQuestionBuilder.class, ReviewAllPhotosBuilder.class, TextQuestionBuilder.class, ShouldLaunchItemVerificationStateMachineTask.class, FetchVerificationQuestionsTask.class, GetValueAddedServicesTask.class, SaveQuestionVerificationResultTask.class, RetrieveQuestionVerificationResultTask.class, ProcessUpdatesTask.class, TranslateItemVerificationStopTaskHandlerBuilder.class, VerificationStatusMapperTask.class, ProcessPINVerificationFailureTask.class}, library = true)
public final class QuestionVerificationDaggerModule {
}
