package com.amazon.rabbit.android.answerquestion.freeform;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FreeformAnswerQuestionInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/answerquestion/freeform/FreeformAnswerEvent;", "", "<init>", "()V", "SubmitAnswer", "AnswerChanged", "Lcom/amazon/rabbit/android/answerquestion/freeform/FreeformAnswerEvent$AnswerChanged;", "Lcom/amazon/rabbit/android/answerquestion/freeform/FreeformAnswerEvent$SubmitAnswer;", "RabbitAndroidGenericMessages_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class FreeformAnswerEvent {

    /* JADX INFO: compiled from: FreeformAnswerQuestionInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/answerquestion/freeform/FreeformAnswerEvent$AnswerChanged;", "Lcom/amazon/rabbit/android/answerquestion/freeform/FreeformAnswerEvent;", "answer", "", "<init>", "(Ljava/lang/String;)V", "getAnswer", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidGenericMessages_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AnswerChanged extends FreeformAnswerEvent {
        private final String answer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnswerChanged(String answer) {
            super(null);
            Intrinsics.checkNotNullParameter(answer, "answer");
            this.answer = answer;
        }

        public static /* synthetic */ AnswerChanged copy$default(AnswerChanged answerChanged, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = answerChanged.answer;
            }
            return answerChanged.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAnswer() {
            return this.answer;
        }

        public final AnswerChanged copy(String answer) {
            Intrinsics.checkNotNullParameter(answer, "answer");
            return new AnswerChanged(answer);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AnswerChanged) && Intrinsics.areEqual(this.answer, ((AnswerChanged) other).answer);
        }

        public final String getAnswer() {
            return this.answer;
        }

        public int hashCode() {
            return this.answer.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("AnswerChanged(answer=", this.answer, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: FreeformAnswerQuestionInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/answerquestion/freeform/FreeformAnswerEvent$SubmitAnswer;", "Lcom/amazon/rabbit/android/answerquestion/freeform/FreeformAnswerEvent;", "<init>", "()V", "RabbitAndroidGenericMessages_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SubmitAnswer extends FreeformAnswerEvent {
        public static final SubmitAnswer INSTANCE = new SubmitAnswer();

        private SubmitAnswer() {
            super(null);
        }
    }

    private FreeformAnswerEvent() {
    }

    public /* synthetic */ FreeformAnswerEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
