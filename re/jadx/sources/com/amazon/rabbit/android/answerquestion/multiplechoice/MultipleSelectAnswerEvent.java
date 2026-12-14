package com.amazon.rabbit.android.answerquestion.multiplechoice;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MultipleSelectAnswerQuestionInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/answerquestion/multiplechoice/MultipleSelectAnswerEvent;", "", "<init>", "()V", "SubmitAnswers", "ToggleAnswer", "Lcom/amazon/rabbit/android/answerquestion/multiplechoice/MultipleSelectAnswerEvent$SubmitAnswers;", "Lcom/amazon/rabbit/android/answerquestion/multiplechoice/MultipleSelectAnswerEvent$ToggleAnswer;", "RabbitAndroidGenericMessages_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class MultipleSelectAnswerEvent {

    /* JADX INFO: compiled from: MultipleSelectAnswerQuestionInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/answerquestion/multiplechoice/MultipleSelectAnswerEvent$SubmitAnswers;", "Lcom/amazon/rabbit/android/answerquestion/multiplechoice/MultipleSelectAnswerEvent;", "<init>", "()V", "RabbitAndroidGenericMessages_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SubmitAnswers extends MultipleSelectAnswerEvent {
        public static final SubmitAnswers INSTANCE = new SubmitAnswers();

        private SubmitAnswers() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MultipleSelectAnswerQuestionInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/answerquestion/multiplechoice/MultipleSelectAnswerEvent$ToggleAnswer;", "Lcom/amazon/rabbit/android/answerquestion/multiplechoice/MultipleSelectAnswerEvent;", "answerId", "", "<init>", "(Ljava/lang/String;)V", "getAnswerId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidGenericMessages_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ToggleAnswer extends MultipleSelectAnswerEvent {
        private final String answerId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ToggleAnswer(String answerId) {
            super(null);
            Intrinsics.checkNotNullParameter(answerId, "answerId");
            this.answerId = answerId;
        }

        public static /* synthetic */ ToggleAnswer copy$default(ToggleAnswer toggleAnswer, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = toggleAnswer.answerId;
            }
            return toggleAnswer.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAnswerId() {
            return this.answerId;
        }

        public final ToggleAnswer copy(String answerId) {
            Intrinsics.checkNotNullParameter(answerId, "answerId");
            return new ToggleAnswer(answerId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ToggleAnswer) && Intrinsics.areEqual(this.answerId, ((ToggleAnswer) other).answerId);
        }

        public final String getAnswerId() {
            return this.answerId;
        }

        public int hashCode() {
            return this.answerId.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("ToggleAnswer(answerId=", this.answerId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private MultipleSelectAnswerEvent() {
    }

    public /* synthetic */ MultipleSelectAnswerEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
