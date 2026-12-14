package com.amazon.rabbit.android.questionverification.presentation.textquestions;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextQuestionInteractor.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/presentation/textquestions/TextQuestionEvent;", "", "<init>", "()V", "PrimaryButtonClicked", "BackPressed", "Lcom/amazon/rabbit/android/questionverification/presentation/textquestions/TextQuestionEvent$BackPressed;", "Lcom/amazon/rabbit/android/questionverification/presentation/textquestions/TextQuestionEvent$PrimaryButtonClicked;", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class TextQuestionEvent {

    /* JADX INFO: compiled from: TextQuestionInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/presentation/textquestions/TextQuestionEvent$BackPressed;", "Lcom/amazon/rabbit/android/questionverification/presentation/textquestions/TextQuestionEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class BackPressed extends TextQuestionEvent {
        public static final BackPressed INSTANCE = new BackPressed();

        private BackPressed() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof BackPressed);
        }

        public int hashCode() {
            return -949793239;
        }

        public String toString() {
            return "BackPressed";
        }
    }

    /* JADX INFO: compiled from: TextQuestionInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/presentation/textquestions/TextQuestionEvent$PrimaryButtonClicked;", "Lcom/amazon/rabbit/android/questionverification/presentation/textquestions/TextQuestionEvent;", "textAnswer", "", "<init>", "(Ljava/lang/String;)V", "getTextAnswer$RabbitAndroidQuestionVerification_release", "()Ljava/lang/String;", "component1", "component1$RabbitAndroidQuestionVerification_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PrimaryButtonClicked extends TextQuestionEvent {
        private final String textAnswer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PrimaryButtonClicked(String textAnswer) {
            super(null);
            Intrinsics.checkNotNullParameter(textAnswer, "textAnswer");
            this.textAnswer = textAnswer;
        }

        public static /* synthetic */ PrimaryButtonClicked copy$default(PrimaryButtonClicked primaryButtonClicked, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = primaryButtonClicked.textAnswer;
            }
            return primaryButtonClicked.copy(str);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidQuestionVerification_release, reason: from getter */
        public final String getTextAnswer() {
            return this.textAnswer;
        }

        public final PrimaryButtonClicked copy(String textAnswer) {
            Intrinsics.checkNotNullParameter(textAnswer, "textAnswer");
            return new PrimaryButtonClicked(textAnswer);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PrimaryButtonClicked) && Intrinsics.areEqual(this.textAnswer, ((PrimaryButtonClicked) other).textAnswer);
        }

        public final String getTextAnswer$RabbitAndroidQuestionVerification_release() {
            return this.textAnswer;
        }

        public int hashCode() {
            return this.textAnswer.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("PrimaryButtonClicked(textAnswer=", this.textAnswer, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private TextQuestionEvent() {
    }

    public /* synthetic */ TextQuestionEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
