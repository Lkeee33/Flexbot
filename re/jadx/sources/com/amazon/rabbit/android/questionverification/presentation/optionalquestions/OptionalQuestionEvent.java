package com.amazon.rabbit.android.questionverification.presentation.optionalquestions;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OptionalQuestionInteractor.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/presentation/optionalquestions/OptionalQuestionEvent;", "", "<init>", "()V", "OptionSelected", "OnBackPressed", "NoOptionSelected", "Lcom/amazon/rabbit/android/questionverification/presentation/optionalquestions/OptionalQuestionEvent$NoOptionSelected;", "Lcom/amazon/rabbit/android/questionverification/presentation/optionalquestions/OptionalQuestionEvent$OnBackPressed;", "Lcom/amazon/rabbit/android/questionverification/presentation/optionalquestions/OptionalQuestionEvent$OptionSelected;", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class OptionalQuestionEvent {

    /* JADX INFO: compiled from: OptionalQuestionInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/presentation/optionalquestions/OptionalQuestionEvent$NoOptionSelected;", "Lcom/amazon/rabbit/android/questionverification/presentation/optionalquestions/OptionalQuestionEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NoOptionSelected extends OptionalQuestionEvent {
        public static final NoOptionSelected INSTANCE = new NoOptionSelected();

        private NoOptionSelected() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NoOptionSelected);
        }

        public int hashCode() {
            return 1115389257;
        }

        public String toString() {
            return "NoOptionSelected";
        }
    }

    /* JADX INFO: compiled from: OptionalQuestionInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/presentation/optionalquestions/OptionalQuestionEvent$OnBackPressed;", "Lcom/amazon/rabbit/android/questionverification/presentation/optionalquestions/OptionalQuestionEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OnBackPressed extends OptionalQuestionEvent {
        public static final OnBackPressed INSTANCE = new OnBackPressed();

        private OnBackPressed() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OnBackPressed);
        }

        public int hashCode() {
            return 327694820;
        }

        public String toString() {
            return "OnBackPressed";
        }
    }

    /* JADX INFO: compiled from: OptionalQuestionInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/presentation/optionalquestions/OptionalQuestionEvent$OptionSelected;", "Lcom/amazon/rabbit/android/questionverification/presentation/optionalquestions/OptionalQuestionEvent;", "selectedOption", "", "<init>", "(Ljava/lang/String;)V", "getSelectedOption", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OptionSelected extends OptionalQuestionEvent {
        private final String selectedOption;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OptionSelected(String selectedOption) {
            super(null);
            Intrinsics.checkNotNullParameter(selectedOption, "selectedOption");
            this.selectedOption = selectedOption;
        }

        public static /* synthetic */ OptionSelected copy$default(OptionSelected optionSelected, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = optionSelected.selectedOption;
            }
            return optionSelected.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSelectedOption() {
            return this.selectedOption;
        }

        public final OptionSelected copy(String selectedOption) {
            Intrinsics.checkNotNullParameter(selectedOption, "selectedOption");
            return new OptionSelected(selectedOption);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OptionSelected) && Intrinsics.areEqual(this.selectedOption, ((OptionSelected) other).selectedOption);
        }

        public final String getSelectedOption() {
            return this.selectedOption;
        }

        public int hashCode() {
            return this.selectedOption.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("OptionSelected(selectedOption=", this.selectedOption, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private OptionalQuestionEvent() {
    }

    public /* synthetic */ OptionalQuestionEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
