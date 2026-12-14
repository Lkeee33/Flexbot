package com.amazon.flex.rabbit.sentinel.biometricVerification.presentation.mvi;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.mvi.ViewEvent;
import kotlin.Metadata;

/* JADX INFO: compiled from: BiometricVerificationViewEvent.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/presentation/mvi/BiometricVerificationViewEvent;", "Lcom/amazon/flex/scheduling/mvi/ViewEvent;", "Initialize", "LivenessCompleted", "LivenessLegacySelfie", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/presentation/mvi/BiometricVerificationViewEvent$Initialize;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/presentation/mvi/BiometricVerificationViewEvent$LivenessCompleted;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/presentation/mvi/BiometricVerificationViewEvent$LivenessLegacySelfie;", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface BiometricVerificationViewEvent extends ViewEvent {

    /* JADX INFO: compiled from: BiometricVerificationViewEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/presentation/mvi/BiometricVerificationViewEvent$Initialize;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/presentation/mvi/BiometricVerificationViewEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Initialize implements BiometricVerificationViewEvent {
        public static final int $stable = 0;
        public static final Initialize INSTANCE = new Initialize();

        private Initialize() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Initialize);
        }

        public int hashCode() {
            return -2073096925;
        }

        public String toString() {
            return "Initialize";
        }
    }

    /* JADX INFO: compiled from: BiometricVerificationViewEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/presentation/mvi/BiometricVerificationViewEvent$LivenessCompleted;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/presentation/mvi/BiometricVerificationViewEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LivenessCompleted implements BiometricVerificationViewEvent {
        public static final int $stable = 0;
        public static final LivenessCompleted INSTANCE = new LivenessCompleted();

        private LivenessCompleted() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof LivenessCompleted);
        }

        public int hashCode() {
            return -706752683;
        }

        public String toString() {
            return "LivenessCompleted";
        }
    }

    /* JADX INFO: compiled from: BiometricVerificationViewEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/presentation/mvi/BiometricVerificationViewEvent$LivenessLegacySelfie;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/presentation/mvi/BiometricVerificationViewEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LivenessLegacySelfie implements BiometricVerificationViewEvent {
        public static final int $stable = 0;
        public static final LivenessLegacySelfie INSTANCE = new LivenessLegacySelfie();

        private LivenessLegacySelfie() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof LivenessLegacySelfie);
        }

        public int hashCode() {
            return 358379847;
        }

        public String toString() {
            return "LivenessLegacySelfie";
        }
    }
}
