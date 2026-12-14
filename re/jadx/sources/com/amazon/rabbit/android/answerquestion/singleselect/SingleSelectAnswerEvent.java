package com.amazon.rabbit.android.answerquestion.singleselect;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SingleSelectAnswerQuestionInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/answerquestion/singleselect/SingleSelectAnswerEvent;", "", "<init>", "()V", "AnswerSelected", "SubmitAnswer", "Lcom/amazon/rabbit/android/answerquestion/singleselect/SingleSelectAnswerEvent$AnswerSelected;", "Lcom/amazon/rabbit/android/answerquestion/singleselect/SingleSelectAnswerEvent$SubmitAnswer;", "RabbitAndroidGenericMessages_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SingleSelectAnswerEvent {

    /* JADX INFO: compiled from: SingleSelectAnswerQuestionInteractor.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/answerquestion/singleselect/SingleSelectAnswerEvent$AnswerSelected;", "Lcom/amazon/rabbit/android/answerquestion/singleselect/SingleSelectAnswerEvent;", "answerId", "", "<init>", "(Ljava/lang/String;)V", "getAnswerId", "()Ljava/lang/String;", "RabbitAndroidGenericMessages_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AnswerSelected extends SingleSelectAnswerEvent {
        private final String answerId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnswerSelected(String answerId) {
            super(null);
            Intrinsics.checkNotNullParameter(answerId, "answerId");
            this.answerId = answerId;
        }

        public final String getAnswerId() {
            return this.answerId;
        }
    }

    /* JADX INFO: compiled from: SingleSelectAnswerQuestionInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/answerquestion/singleselect/SingleSelectAnswerEvent$SubmitAnswer;", "Lcom/amazon/rabbit/android/answerquestion/singleselect/SingleSelectAnswerEvent;", "<init>", "()V", "RabbitAndroidGenericMessages_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SubmitAnswer extends SingleSelectAnswerEvent {
        public static final SubmitAnswer INSTANCE = new SubmitAnswer();

        private SubmitAnswer() {
            super(null);
        }
    }

    private SingleSelectAnswerEvent() {
    }

    public /* synthetic */ SingleSelectAnswerEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
