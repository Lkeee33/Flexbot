package com.amazon.rabbit.avd.presentation.challengerecipientage;

import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ChallengeRecipientAgeInteractor.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/avd/presentation/challengerecipientage/ChallengeRecipientAgeCommand;", "", "<init>", "()V", "CompleteWithValidAge", "CompleteWithInvalidAge", "CompleteWithIdCheckRequired", "Lcom/amazon/rabbit/avd/presentation/challengerecipientage/ChallengeRecipientAgeCommand$CompleteWithIdCheckRequired;", "Lcom/amazon/rabbit/avd/presentation/challengerecipientage/ChallengeRecipientAgeCommand$CompleteWithInvalidAge;", "Lcom/amazon/rabbit/avd/presentation/challengerecipientage/ChallengeRecipientAgeCommand$CompleteWithValidAge;", "RabbitAVDAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ChallengeRecipientAgeCommand {

    /* JADX INFO: compiled from: ChallengeRecipientAgeInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/avd/presentation/challengerecipientage/ChallengeRecipientAgeCommand$CompleteWithIdCheckRequired;", "Lcom/amazon/rabbit/avd/presentation/challengerecipientage/ChallengeRecipientAgeCommand;", "year", "", "<init>", "(I)V", "getYear", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "RabbitAVDAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CompleteWithIdCheckRequired extends ChallengeRecipientAgeCommand {
        private final int year;

        public CompleteWithIdCheckRequired() {
            this(0, 1, null);
        }

        public CompleteWithIdCheckRequired(int i2) {
            super(null);
            this.year = i2;
        }

        public /* synthetic */ CompleteWithIdCheckRequired(int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? -1 : i2);
        }

        public static /* synthetic */ CompleteWithIdCheckRequired copy$default(CompleteWithIdCheckRequired completeWithIdCheckRequired, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = completeWithIdCheckRequired.year;
            }
            return completeWithIdCheckRequired.copy(i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getYear() {
            return this.year;
        }

        public final CompleteWithIdCheckRequired copy(int year) {
            return new CompleteWithIdCheckRequired(year);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CompleteWithIdCheckRequired) && this.year == ((CompleteWithIdCheckRequired) other).year;
        }

        public final int getYear() {
            return this.year;
        }

        public int hashCode() {
            return Integer.hashCode(this.year);
        }

        public String toString() {
            return Transition$$ExternalSyntheticLambda2.m(this.year, "CompleteWithIdCheckRequired(year=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: ChallengeRecipientAgeInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/avd/presentation/challengerecipientage/ChallengeRecipientAgeCommand$CompleteWithInvalidAge;", "Lcom/amazon/rabbit/avd/presentation/challengerecipientage/ChallengeRecipientAgeCommand;", "<init>", "()V", "RabbitAVDAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CompleteWithInvalidAge extends ChallengeRecipientAgeCommand {
        public static final CompleteWithInvalidAge INSTANCE = new CompleteWithInvalidAge();

        private CompleteWithInvalidAge() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ChallengeRecipientAgeInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/avd/presentation/challengerecipientage/ChallengeRecipientAgeCommand$CompleteWithValidAge;", "Lcom/amazon/rabbit/avd/presentation/challengerecipientage/ChallengeRecipientAgeCommand;", "year", "", "<init>", "(I)V", "getYear", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "RabbitAVDAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CompleteWithValidAge extends ChallengeRecipientAgeCommand {
        private final int year;

        public CompleteWithValidAge() {
            this(0, 1, null);
        }

        public CompleteWithValidAge(int i2) {
            super(null);
            this.year = i2;
        }

        public /* synthetic */ CompleteWithValidAge(int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? -1 : i2);
        }

        public static /* synthetic */ CompleteWithValidAge copy$default(CompleteWithValidAge completeWithValidAge, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = completeWithValidAge.year;
            }
            return completeWithValidAge.copy(i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getYear() {
            return this.year;
        }

        public final CompleteWithValidAge copy(int year) {
            return new CompleteWithValidAge(year);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CompleteWithValidAge) && this.year == ((CompleteWithValidAge) other).year;
        }

        public final int getYear() {
            return this.year;
        }

        public int hashCode() {
            return Integer.hashCode(this.year);
        }

        public String toString() {
            return Transition$$ExternalSyntheticLambda2.m(this.year, "CompleteWithValidAge(year=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private ChallengeRecipientAgeCommand() {
    }

    public /* synthetic */ ChallengeRecipientAgeCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
