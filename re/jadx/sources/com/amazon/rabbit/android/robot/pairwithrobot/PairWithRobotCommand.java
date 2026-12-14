package com.amazon.rabbit.android.robot.pairwithrobot;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.scanner.bric.ScanFeedback;
import com.amazon.rabbit.widgets.homescreen.navigation.Workflow;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PairWithRobotInteractor.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/robot/pairwithrobot/PairWithRobotCommand;", "", "<init>", "()V", "GetProviderDetails", "AttachScanner", "ShowFeedback", "ShowPairingError", "PairWithHelper", "RobotPaired", "Lcom/amazon/rabbit/android/robot/pairwithrobot/PairWithRobotCommand$AttachScanner;", "Lcom/amazon/rabbit/android/robot/pairwithrobot/PairWithRobotCommand$GetProviderDetails;", "Lcom/amazon/rabbit/android/robot/pairwithrobot/PairWithRobotCommand$PairWithHelper;", "Lcom/amazon/rabbit/android/robot/pairwithrobot/PairWithRobotCommand$RobotPaired;", "Lcom/amazon/rabbit/android/robot/pairwithrobot/PairWithRobotCommand$ShowFeedback;", "Lcom/amazon/rabbit/android/robot/pairwithrobot/PairWithRobotCommand$ShowPairingError;", "RabbitRobotDelivery-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PairWithRobotCommand {

    /* JADX INFO: compiled from: PairWithRobotInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/robot/pairwithrobot/PairWithRobotCommand$AttachScanner;", "Lcom/amazon/rabbit/android/robot/pairwithrobot/PairWithRobotCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitRobotDelivery-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AttachScanner extends PairWithRobotCommand {
        public static final AttachScanner INSTANCE = new AttachScanner();

        private AttachScanner() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof AttachScanner);
        }

        public int hashCode() {
            return 1731484266;
        }

        public String toString() {
            return "AttachScanner";
        }
    }

    /* JADX INFO: compiled from: PairWithRobotInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/robot/pairwithrobot/PairWithRobotCommand$GetProviderDetails;", "Lcom/amazon/rabbit/android/robot/pairwithrobot/PairWithRobotCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitRobotDelivery-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class GetProviderDetails extends PairWithRobotCommand {
        public static final GetProviderDetails INSTANCE = new GetProviderDetails();

        private GetProviderDetails() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof GetProviderDetails);
        }

        public int hashCode() {
            return -585010934;
        }

        public String toString() {
            return "GetProviderDetails";
        }
    }

    /* JADX INFO: compiled from: PairWithRobotInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000bJ\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/robot/pairwithrobot/PairWithRobotCommand$PairWithHelper;", "Lcom/amazon/rabbit/android/robot/pairwithrobot/PairWithRobotCommand;", "driverShortSessionId", "", "helperDeviceId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getDriverShortSessionId$RabbitRobotDelivery_Kotlin_release", "()Ljava/lang/String;", "getHelperDeviceId$RabbitRobotDelivery_Kotlin_release", "component1", "component1$RabbitRobotDelivery_Kotlin_release", "component2", "component2$RabbitRobotDelivery_Kotlin_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitRobotDelivery-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PairWithHelper extends PairWithRobotCommand {
        private final String driverShortSessionId;
        private final String helperDeviceId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PairWithHelper(String driverShortSessionId, String helperDeviceId) {
            super(null);
            Intrinsics.checkNotNullParameter(driverShortSessionId, "driverShortSessionId");
            Intrinsics.checkNotNullParameter(helperDeviceId, "helperDeviceId");
            this.driverShortSessionId = driverShortSessionId;
            this.helperDeviceId = helperDeviceId;
        }

        public static /* synthetic */ PairWithHelper copy$default(PairWithHelper pairWithHelper, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = pairWithHelper.driverShortSessionId;
            }
            if ((i2 & 2) != 0) {
                str2 = pairWithHelper.helperDeviceId;
            }
            return pairWithHelper.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1$RabbitRobotDelivery_Kotlin_release, reason: from getter */
        public final String getDriverShortSessionId() {
            return this.driverShortSessionId;
        }

        /* JADX INFO: renamed from: component2$RabbitRobotDelivery_Kotlin_release, reason: from getter */
        public final String getHelperDeviceId() {
            return this.helperDeviceId;
        }

        public final PairWithHelper copy(String driverShortSessionId, String helperDeviceId) {
            Intrinsics.checkNotNullParameter(driverShortSessionId, "driverShortSessionId");
            Intrinsics.checkNotNullParameter(helperDeviceId, "helperDeviceId");
            return new PairWithHelper(driverShortSessionId, helperDeviceId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PairWithHelper)) {
                return false;
            }
            PairWithHelper pairWithHelper = (PairWithHelper) other;
            return Intrinsics.areEqual(this.driverShortSessionId, pairWithHelper.driverShortSessionId) && Intrinsics.areEqual(this.helperDeviceId, pairWithHelper.helperDeviceId);
        }

        public final String getDriverShortSessionId$RabbitRobotDelivery_Kotlin_release() {
            return this.driverShortSessionId;
        }

        public final String getHelperDeviceId$RabbitRobotDelivery_Kotlin_release() {
            return this.helperDeviceId;
        }

        public int hashCode() {
            return this.helperDeviceId.hashCode() + (this.driverShortSessionId.hashCode() * 31);
        }

        public String toString() {
            return Q$$ExternalSyntheticOutline0.m("PairWithHelper(driverShortSessionId=", this.driverShortSessionId, ", helperDeviceId=", this.helperDeviceId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: PairWithRobotInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/robot/pairwithrobot/PairWithRobotCommand$RobotPaired;", "Lcom/amazon/rabbit/android/robot/pairwithrobot/PairWithRobotCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitRobotDelivery-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RobotPaired extends PairWithRobotCommand {
        public static final RobotPaired INSTANCE = new RobotPaired();

        private RobotPaired() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof RobotPaired);
        }

        public int hashCode() {
            return -455750988;
        }

        public String toString() {
            return "RobotPaired";
        }
    }

    /* JADX INFO: compiled from: PairWithRobotInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/robot/pairwithrobot/PairWithRobotCommand$ShowFeedback;", "Lcom/amazon/rabbit/android/robot/pairwithrobot/PairWithRobotCommand;", Workflow.FEEDBACK, "Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;", "<init>", "(Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;)V", "getFeedback$RabbitRobotDelivery_Kotlin_release", "()Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;", "component1", "component1$RabbitRobotDelivery_Kotlin_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitRobotDelivery-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ShowFeedback extends PairWithRobotCommand {
        private final ScanFeedback feedback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowFeedback(ScanFeedback feedback) {
            super(null);
            Intrinsics.checkNotNullParameter(feedback, "feedback");
            this.feedback = feedback;
        }

        public static /* synthetic */ ShowFeedback copy$default(ShowFeedback showFeedback, ScanFeedback scanFeedback, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                scanFeedback = showFeedback.feedback;
            }
            return showFeedback.copy(scanFeedback);
        }

        /* JADX INFO: renamed from: component1$RabbitRobotDelivery_Kotlin_release, reason: from getter */
        public final ScanFeedback getFeedback() {
            return this.feedback;
        }

        public final ShowFeedback copy(ScanFeedback feedback) {
            Intrinsics.checkNotNullParameter(feedback, "feedback");
            return new ShowFeedback(feedback);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowFeedback) && Intrinsics.areEqual(this.feedback, ((ShowFeedback) other).feedback);
        }

        public final ScanFeedback getFeedback$RabbitRobotDelivery_Kotlin_release() {
            return this.feedback;
        }

        public int hashCode() {
            return this.feedback.hashCode();
        }

        public String toString() {
            return "ShowFeedback(feedback=" + this.feedback + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: PairWithRobotInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/robot/pairwithrobot/PairWithRobotCommand$ShowPairingError;", "Lcom/amazon/rabbit/android/robot/pairwithrobot/PairWithRobotCommand;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage$RabbitRobotDelivery_Kotlin_release", "()Ljava/lang/String;", "component1", "component1$RabbitRobotDelivery_Kotlin_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitRobotDelivery-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ShowPairingError extends PairWithRobotCommand {
        private final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowPairingError(String message) {
            super(null);
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
        }

        public static /* synthetic */ ShowPairingError copy$default(ShowPairingError showPairingError, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = showPairingError.message;
            }
            return showPairingError.copy(str);
        }

        /* JADX INFO: renamed from: component1$RabbitRobotDelivery_Kotlin_release, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final ShowPairingError copy(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new ShowPairingError(message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowPairingError) && Intrinsics.areEqual(this.message, ((ShowPairingError) other).message);
        }

        public final String getMessage$RabbitRobotDelivery_Kotlin_release() {
            return this.message;
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("ShowPairingError(message=", this.message, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private PairWithRobotCommand() {
    }

    public /* synthetic */ PairWithRobotCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
