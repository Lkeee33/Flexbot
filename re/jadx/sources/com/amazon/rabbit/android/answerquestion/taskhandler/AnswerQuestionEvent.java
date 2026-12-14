package com.amazon.rabbit.android.answerquestion.taskhandler;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.instruction.client.kotlin.AnswerQuestionEventData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnswerQuestionInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/answerquestion/taskhandler/AnswerQuestionEvent;", "", "<init>", "()V", "SubmittedAnswer", "ExitQuestion", "NoAnswer", "Lcom/amazon/rabbit/android/answerquestion/taskhandler/AnswerQuestionEvent$ExitQuestion;", "Lcom/amazon/rabbit/android/answerquestion/taskhandler/AnswerQuestionEvent$NoAnswer;", "Lcom/amazon/rabbit/android/answerquestion/taskhandler/AnswerQuestionEvent$SubmittedAnswer;", "RabbitAndroidGenericMessages_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AnswerQuestionEvent {

    /* JADX INFO: compiled from: AnswerQuestionInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/answerquestion/taskhandler/AnswerQuestionEvent$ExitQuestion;", "Lcom/amazon/rabbit/android/answerquestion/taskhandler/AnswerQuestionEvent;", "<init>", "()V", "RabbitAndroidGenericMessages_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ExitQuestion extends AnswerQuestionEvent {
        public static final ExitQuestion INSTANCE = new ExitQuestion();

        private ExitQuestion() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AnswerQuestionInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/answerquestion/taskhandler/AnswerQuestionEvent$NoAnswer;", "Lcom/amazon/rabbit/android/answerquestion/taskhandler/AnswerQuestionEvent;", "<init>", "()V", "RabbitAndroidGenericMessages_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class NoAnswer extends AnswerQuestionEvent {
        public static final NoAnswer INSTANCE = new NoAnswer();

        private NoAnswer() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AnswerQuestionInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/answerquestion/taskhandler/AnswerQuestionEvent$SubmittedAnswer;", "Lcom/amazon/rabbit/android/answerquestion/taskhandler/AnswerQuestionEvent;", "answerQuestionEventData", "Lcom/amazon/rabbit/instruction/client/kotlin/AnswerQuestionEventData;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/AnswerQuestionEventData;)V", "getAnswerQuestionEventData", "()Lcom/amazon/rabbit/instruction/client/kotlin/AnswerQuestionEventData;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidGenericMessages_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SubmittedAnswer extends AnswerQuestionEvent {
        private final AnswerQuestionEventData answerQuestionEventData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SubmittedAnswer(AnswerQuestionEventData answerQuestionEventData) {
            super(null);
            Intrinsics.checkNotNullParameter(answerQuestionEventData, "answerQuestionEventData");
            this.answerQuestionEventData = answerQuestionEventData;
        }

        public static /* synthetic */ SubmittedAnswer copy$default(SubmittedAnswer submittedAnswer, AnswerQuestionEventData answerQuestionEventData, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                answerQuestionEventData = submittedAnswer.answerQuestionEventData;
            }
            return submittedAnswer.copy(answerQuestionEventData);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AnswerQuestionEventData getAnswerQuestionEventData() {
            return this.answerQuestionEventData;
        }

        public final SubmittedAnswer copy(AnswerQuestionEventData answerQuestionEventData) {
            Intrinsics.checkNotNullParameter(answerQuestionEventData, "answerQuestionEventData");
            return new SubmittedAnswer(answerQuestionEventData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SubmittedAnswer) && Intrinsics.areEqual(this.answerQuestionEventData, ((SubmittedAnswer) other).answerQuestionEventData);
        }

        public final AnswerQuestionEventData getAnswerQuestionEventData() {
            return this.answerQuestionEventData;
        }

        public int hashCode() {
            return this.answerQuestionEventData.hashCode();
        }

        public String toString() {
            return "SubmittedAnswer(answerQuestionEventData=" + this.answerQuestionEventData + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private AnswerQuestionEvent() {
    }

    public /* synthetic */ AnswerQuestionEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
