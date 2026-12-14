package com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.mvi;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.data.model.SessionInfo;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigationEvent.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0005\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\u0006\u001a\u00020\u0003H\u0096\u0080\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/mvi/NavigationEvent;", "", "name", "", "<init>", "(Ljava/lang/String;)V", "toString", "LaunchLiveness", "NavigateToLegacySelfie", "NavigateToFinish", "NavigateToContactSupport", "NavigateToHome", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/mvi/NavigationEvent$LaunchLiveness;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/mvi/NavigationEvent$NavigateToContactSupport;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/mvi/NavigationEvent$NavigateToFinish;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/mvi/NavigationEvent$NavigateToHome;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/mvi/NavigationEvent$NavigateToLegacySelfie;", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class NavigationEvent {
    public static final int $stable = 0;
    private final String name;

    /* JADX INFO: compiled from: NavigationEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/mvi/NavigationEvent$LaunchLiveness;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/mvi/NavigationEvent;", "sessionInfo", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/SessionInfo;", "<init>", "(Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/SessionInfo;)V", "getSessionInfo", "()Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/SessionInfo;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LaunchLiveness extends NavigationEvent {
        public static final int $stable = 0;
        private final SessionInfo sessionInfo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LaunchLiveness(SessionInfo sessionInfo) {
            super("LaunchLiveness", null);
            Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
            this.sessionInfo = sessionInfo;
        }

        public static /* synthetic */ LaunchLiveness copy$default(LaunchLiveness launchLiveness, SessionInfo sessionInfo, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                sessionInfo = launchLiveness.sessionInfo;
            }
            return launchLiveness.copy(sessionInfo);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SessionInfo getSessionInfo() {
            return this.sessionInfo;
        }

        public final LaunchLiveness copy(SessionInfo sessionInfo) {
            Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
            return new LaunchLiveness(sessionInfo);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LaunchLiveness) && Intrinsics.areEqual(this.sessionInfo, ((LaunchLiveness) other).sessionInfo);
        }

        public final SessionInfo getSessionInfo() {
            return this.sessionInfo;
        }

        public int hashCode() {
            return this.sessionInfo.hashCode();
        }

        @Override // com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.mvi.NavigationEvent
        /* JADX INFO: renamed from: toString */
        public String getName() {
            return "LaunchLiveness(sessionInfo=" + this.sessionInfo + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: NavigationEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/mvi/NavigationEvent$NavigateToContactSupport;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/mvi/NavigationEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NavigateToContactSupport extends NavigationEvent {
        public static final int $stable = 0;
        public static final NavigateToContactSupport INSTANCE = new NavigateToContactSupport();

        private NavigateToContactSupport() {
            super("NavigateToContactSupport", null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NavigateToContactSupport);
        }

        public int hashCode() {
            return 1051878638;
        }

        @Override // com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.mvi.NavigationEvent
        /* JADX INFO: renamed from: toString */
        public String getName() {
            return "NavigateToContactSupport";
        }
    }

    /* JADX INFO: compiled from: NavigationEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/mvi/NavigationEvent$NavigateToFinish;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/mvi/NavigationEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NavigateToFinish extends NavigationEvent {
        public static final int $stable = 0;
        public static final NavigateToFinish INSTANCE = new NavigateToFinish();

        private NavigateToFinish() {
            super("NavigateToFinish", null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NavigateToFinish);
        }

        public int hashCode() {
            return 2133962994;
        }

        @Override // com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.mvi.NavigationEvent
        /* JADX INFO: renamed from: toString */
        public String getName() {
            return "NavigateToFinish";
        }
    }

    /* JADX INFO: compiled from: NavigationEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/mvi/NavigationEvent$NavigateToHome;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/mvi/NavigationEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NavigateToHome extends NavigationEvent {
        public static final int $stable = 0;
        public static final NavigateToHome INSTANCE = new NavigateToHome();

        private NavigateToHome() {
            super("NavigateToHome", null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NavigateToHome);
        }

        public int hashCode() {
            return -779836162;
        }

        @Override // com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.mvi.NavigationEvent
        /* JADX INFO: renamed from: toString */
        public String getName() {
            return "NavigateToHome";
        }
    }

    /* JADX INFO: compiled from: NavigationEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/mvi/NavigationEvent$NavigateToLegacySelfie;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/mvi/NavigationEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NavigateToLegacySelfie extends NavigationEvent {
        public static final int $stable = 0;
        public static final NavigateToLegacySelfie INSTANCE = new NavigateToLegacySelfie();

        private NavigateToLegacySelfie() {
            super("NavigateToLegacySelfie", null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NavigateToLegacySelfie);
        }

        public int hashCode() {
            return 64913328;
        }

        @Override // com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.mvi.NavigationEvent
        /* JADX INFO: renamed from: toString */
        public String getName() {
            return "NavigateToLegacySelfie";
        }
    }

    private NavigationEvent(String str) {
        this.name = str;
    }

    public /* synthetic */ NavigationEvent(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    /* JADX INFO: renamed from: toString, reason: from getter */
    public String getName() {
        return this.name;
    }
}
