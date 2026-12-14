package com.amazon.rabbit.business.nfcscan;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.business.nfcscan.util.NFCScanFailureReason;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NFCScanInteractor.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\f\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/business/nfcscan/NFCScanEvent;", "", "<init>", "()V", "UpdateToolbarTitle", "CheckIn", "ShowLoader", "CheckInSuccessfully", "NFCDisabled", "Refresh", "HandleTryAgain", "HandleUnableToCheckIn", "HandleUnSupportedDevice", "HandlePoorInternetConnection", "NetworkAvailable", "NFCEnabled", "Lcom/amazon/rabbit/business/nfcscan/NFCScanEvent$CheckIn;", "Lcom/amazon/rabbit/business/nfcscan/NFCScanEvent$CheckInSuccessfully;", "Lcom/amazon/rabbit/business/nfcscan/NFCScanEvent$HandlePoorInternetConnection;", "Lcom/amazon/rabbit/business/nfcscan/NFCScanEvent$HandleTryAgain;", "Lcom/amazon/rabbit/business/nfcscan/NFCScanEvent$HandleUnSupportedDevice;", "Lcom/amazon/rabbit/business/nfcscan/NFCScanEvent$HandleUnableToCheckIn;", "Lcom/amazon/rabbit/business/nfcscan/NFCScanEvent$NFCDisabled;", "Lcom/amazon/rabbit/business/nfcscan/NFCScanEvent$NFCEnabled;", "Lcom/amazon/rabbit/business/nfcscan/NFCScanEvent$NetworkAvailable;", "Lcom/amazon/rabbit/business/nfcscan/NFCScanEvent$Refresh;", "Lcom/amazon/rabbit/business/nfcscan/NFCScanEvent$ShowLoader;", "Lcom/amazon/rabbit/business/nfcscan/NFCScanEvent$UpdateToolbarTitle;", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class NFCScanEvent {

    /* JADX INFO: compiled from: NFCScanInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/business/nfcscan/NFCScanEvent$CheckIn;", "Lcom/amazon/rabbit/business/nfcscan/NFCScanEvent;", "alertData", "Lcom/amazon/rabbit/business/nfcscan/NFCScanAlertData;", "<init>", "(Lcom/amazon/rabbit/business/nfcscan/NFCScanAlertData;)V", "getAlertData", "()Lcom/amazon/rabbit/business/nfcscan/NFCScanAlertData;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CheckIn extends NFCScanEvent {
        private final NFCScanAlertData alertData;

        public CheckIn(NFCScanAlertData nFCScanAlertData) {
            super(null);
            this.alertData = nFCScanAlertData;
        }

        public static /* synthetic */ CheckIn copy$default(CheckIn checkIn, NFCScanAlertData nFCScanAlertData, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                nFCScanAlertData = checkIn.alertData;
            }
            return checkIn.copy(nFCScanAlertData);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final NFCScanAlertData getAlertData() {
            return this.alertData;
        }

        public final CheckIn copy(NFCScanAlertData alertData) {
            return new CheckIn(alertData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CheckIn) && Intrinsics.areEqual(this.alertData, ((CheckIn) other).alertData);
        }

        public final NFCScanAlertData getAlertData() {
            return this.alertData;
        }

        public int hashCode() {
            NFCScanAlertData nFCScanAlertData = this.alertData;
            if (nFCScanAlertData == null) {
                return 0;
            }
            return nFCScanAlertData.hashCode();
        }

        public String toString() {
            return "CheckIn(alertData=" + this.alertData + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: NFCScanInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/business/nfcscan/NFCScanEvent$CheckInSuccessfully;", "Lcom/amazon/rabbit/business/nfcscan/NFCScanEvent;", "<init>", "()V", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CheckInSuccessfully extends NFCScanEvent {
        public static final CheckInSuccessfully INSTANCE = new CheckInSuccessfully();

        private CheckInSuccessfully() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: NFCScanInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/business/nfcscan/NFCScanEvent$HandlePoorInternetConnection;", "Lcom/amazon/rabbit/business/nfcscan/NFCScanEvent;", "<init>", "()V", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class HandlePoorInternetConnection extends NFCScanEvent {
        public static final HandlePoorInternetConnection INSTANCE = new HandlePoorInternetConnection();

        private HandlePoorInternetConnection() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: NFCScanInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/business/nfcscan/NFCScanEvent$HandleTryAgain;", "Lcom/amazon/rabbit/business/nfcscan/NFCScanEvent;", "<init>", "()V", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class HandleTryAgain extends NFCScanEvent {
        public static final HandleTryAgain INSTANCE = new HandleTryAgain();

        private HandleTryAgain() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: NFCScanInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/business/nfcscan/NFCScanEvent$HandleUnSupportedDevice;", "Lcom/amazon/rabbit/business/nfcscan/NFCScanEvent;", "<init>", "()V", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class HandleUnSupportedDevice extends NFCScanEvent {
        public static final HandleUnSupportedDevice INSTANCE = new HandleUnSupportedDevice();

        private HandleUnSupportedDevice() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: NFCScanInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/business/nfcscan/NFCScanEvent$HandleUnableToCheckIn;", "Lcom/amazon/rabbit/business/nfcscan/NFCScanEvent;", "failureReason", "Lcom/amazon/rabbit/business/nfcscan/util/NFCScanFailureReason;", "<init>", "(Lcom/amazon/rabbit/business/nfcscan/util/NFCScanFailureReason;)V", "getFailureReason", "()Lcom/amazon/rabbit/business/nfcscan/util/NFCScanFailureReason;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class HandleUnableToCheckIn extends NFCScanEvent {
        private final NFCScanFailureReason failureReason;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HandleUnableToCheckIn(NFCScanFailureReason failureReason) {
            super(null);
            Intrinsics.checkNotNullParameter(failureReason, "failureReason");
            this.failureReason = failureReason;
        }

        public static /* synthetic */ HandleUnableToCheckIn copy$default(HandleUnableToCheckIn handleUnableToCheckIn, NFCScanFailureReason nFCScanFailureReason, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                nFCScanFailureReason = handleUnableToCheckIn.failureReason;
            }
            return handleUnableToCheckIn.copy(nFCScanFailureReason);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final NFCScanFailureReason getFailureReason() {
            return this.failureReason;
        }

        public final HandleUnableToCheckIn copy(NFCScanFailureReason failureReason) {
            Intrinsics.checkNotNullParameter(failureReason, "failureReason");
            return new HandleUnableToCheckIn(failureReason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HandleUnableToCheckIn) && this.failureReason == ((HandleUnableToCheckIn) other).failureReason;
        }

        public final NFCScanFailureReason getFailureReason() {
            return this.failureReason;
        }

        public int hashCode() {
            return this.failureReason.hashCode();
        }

        public String toString() {
            return "HandleUnableToCheckIn(failureReason=" + this.failureReason + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: NFCScanInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/business/nfcscan/NFCScanEvent$NFCDisabled;", "Lcom/amazon/rabbit/business/nfcscan/NFCScanEvent;", "<init>", "()V", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class NFCDisabled extends NFCScanEvent {
        public static final NFCDisabled INSTANCE = new NFCDisabled();

        private NFCDisabled() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: NFCScanInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/business/nfcscan/NFCScanEvent$NFCEnabled;", "Lcom/amazon/rabbit/business/nfcscan/NFCScanEvent;", "<init>", "()V", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class NFCEnabled extends NFCScanEvent {
        public static final NFCEnabled INSTANCE = new NFCEnabled();

        private NFCEnabled() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: NFCScanInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/business/nfcscan/NFCScanEvent$NetworkAvailable;", "Lcom/amazon/rabbit/business/nfcscan/NFCScanEvent;", "<init>", "()V", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class NetworkAvailable extends NFCScanEvent {
        public static final NetworkAvailable INSTANCE = new NetworkAvailable();

        private NetworkAvailable() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: NFCScanInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/business/nfcscan/NFCScanEvent$Refresh;", "Lcom/amazon/rabbit/business/nfcscan/NFCScanEvent;", "<init>", "()V", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Refresh extends NFCScanEvent {
        public static final Refresh INSTANCE = new Refresh();

        private Refresh() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: NFCScanInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/business/nfcscan/NFCScanEvent$ShowLoader;", "Lcom/amazon/rabbit/business/nfcscan/NFCScanEvent;", "<init>", "()V", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ShowLoader extends NFCScanEvent {
        public static final ShowLoader INSTANCE = new ShowLoader();

        private ShowLoader() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: NFCScanInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/business/nfcscan/NFCScanEvent$UpdateToolbarTitle;", "Lcom/amazon/rabbit/business/nfcscan/NFCScanEvent;", "<init>", "()V", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class UpdateToolbarTitle extends NFCScanEvent {
        public static final UpdateToolbarTitle INSTANCE = new UpdateToolbarTitle();

        private UpdateToolbarTitle() {
            super(null);
        }
    }

    private NFCScanEvent() {
    }

    public /* synthetic */ NFCScanEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
