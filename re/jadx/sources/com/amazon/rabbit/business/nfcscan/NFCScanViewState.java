package com.amazon.rabbit.business.nfcscan;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NFCScanInteractor.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/business/nfcscan/NFCScanViewState;", "", "<init>", "()V", "Initialize", "HideLoader", "ShowLoader", "HideError", "TryAgain", "UnableToCheckIn", "UnsupportedDevice", "PoorInternetConnection", "Lcom/amazon/rabbit/business/nfcscan/NFCScanViewState$HideError;", "Lcom/amazon/rabbit/business/nfcscan/NFCScanViewState$HideLoader;", "Lcom/amazon/rabbit/business/nfcscan/NFCScanViewState$Initialize;", "Lcom/amazon/rabbit/business/nfcscan/NFCScanViewState$PoorInternetConnection;", "Lcom/amazon/rabbit/business/nfcscan/NFCScanViewState$ShowLoader;", "Lcom/amazon/rabbit/business/nfcscan/NFCScanViewState$TryAgain;", "Lcom/amazon/rabbit/business/nfcscan/NFCScanViewState$UnableToCheckIn;", "Lcom/amazon/rabbit/business/nfcscan/NFCScanViewState$UnsupportedDevice;", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class NFCScanViewState {

    /* JADX INFO: compiled from: NFCScanInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/business/nfcscan/NFCScanViewState$HideError;", "Lcom/amazon/rabbit/business/nfcscan/NFCScanViewState;", "<init>", "()V", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class HideError extends NFCScanViewState {
        public static final HideError INSTANCE = new HideError();

        private HideError() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: NFCScanInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/business/nfcscan/NFCScanViewState$HideLoader;", "Lcom/amazon/rabbit/business/nfcscan/NFCScanViewState;", "<init>", "()V", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class HideLoader extends NFCScanViewState {
        public static final HideLoader INSTANCE = new HideLoader();

        private HideLoader() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: NFCScanInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/business/nfcscan/NFCScanViewState$Initialize;", "Lcom/amazon/rabbit/business/nfcscan/NFCScanViewState;", "<init>", "()V", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Initialize extends NFCScanViewState {
        public static final Initialize INSTANCE = new Initialize();

        private Initialize() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: NFCScanInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/business/nfcscan/NFCScanViewState$PoorInternetConnection;", "Lcom/amazon/rabbit/business/nfcscan/NFCScanViewState;", "alertData", "Lcom/amazon/rabbit/business/nfcscan/NFCScanAlertData;", "<init>", "(Lcom/amazon/rabbit/business/nfcscan/NFCScanAlertData;)V", "getAlertData", "()Lcom/amazon/rabbit/business/nfcscan/NFCScanAlertData;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PoorInternetConnection extends NFCScanViewState {
        private final NFCScanAlertData alertData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PoorInternetConnection(NFCScanAlertData alertData) {
            super(null);
            Intrinsics.checkNotNullParameter(alertData, "alertData");
            this.alertData = alertData;
        }

        public static /* synthetic */ PoorInternetConnection copy$default(PoorInternetConnection poorInternetConnection, NFCScanAlertData nFCScanAlertData, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                nFCScanAlertData = poorInternetConnection.alertData;
            }
            return poorInternetConnection.copy(nFCScanAlertData);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final NFCScanAlertData getAlertData() {
            return this.alertData;
        }

        public final PoorInternetConnection copy(NFCScanAlertData alertData) {
            Intrinsics.checkNotNullParameter(alertData, "alertData");
            return new PoorInternetConnection(alertData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PoorInternetConnection) && Intrinsics.areEqual(this.alertData, ((PoorInternetConnection) other).alertData);
        }

        public final NFCScanAlertData getAlertData() {
            return this.alertData;
        }

        public int hashCode() {
            return this.alertData.hashCode();
        }

        public String toString() {
            return "PoorInternetConnection(alertData=" + this.alertData + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: NFCScanInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/business/nfcscan/NFCScanViewState$ShowLoader;", "Lcom/amazon/rabbit/business/nfcscan/NFCScanViewState;", "<init>", "()V", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ShowLoader extends NFCScanViewState {
        public static final ShowLoader INSTANCE = new ShowLoader();

        private ShowLoader() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: NFCScanInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/business/nfcscan/NFCScanViewState$TryAgain;", "Lcom/amazon/rabbit/business/nfcscan/NFCScanViewState;", "alertData", "Lcom/amazon/rabbit/business/nfcscan/NFCScanAlertData;", "<init>", "(Lcom/amazon/rabbit/business/nfcscan/NFCScanAlertData;)V", "getAlertData", "()Lcom/amazon/rabbit/business/nfcscan/NFCScanAlertData;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class TryAgain extends NFCScanViewState {
        private final NFCScanAlertData alertData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TryAgain(NFCScanAlertData alertData) {
            super(null);
            Intrinsics.checkNotNullParameter(alertData, "alertData");
            this.alertData = alertData;
        }

        public static /* synthetic */ TryAgain copy$default(TryAgain tryAgain, NFCScanAlertData nFCScanAlertData, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                nFCScanAlertData = tryAgain.alertData;
            }
            return tryAgain.copy(nFCScanAlertData);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final NFCScanAlertData getAlertData() {
            return this.alertData;
        }

        public final TryAgain copy(NFCScanAlertData alertData) {
            Intrinsics.checkNotNullParameter(alertData, "alertData");
            return new TryAgain(alertData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TryAgain) && Intrinsics.areEqual(this.alertData, ((TryAgain) other).alertData);
        }

        public final NFCScanAlertData getAlertData() {
            return this.alertData;
        }

        public int hashCode() {
            return this.alertData.hashCode();
        }

        public String toString() {
            return "TryAgain(alertData=" + this.alertData + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: NFCScanInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/business/nfcscan/NFCScanViewState$UnableToCheckIn;", "Lcom/amazon/rabbit/business/nfcscan/NFCScanViewState;", "alertData", "Lcom/amazon/rabbit/business/nfcscan/NFCScanAlertData;", "<init>", "(Lcom/amazon/rabbit/business/nfcscan/NFCScanAlertData;)V", "getAlertData", "()Lcom/amazon/rabbit/business/nfcscan/NFCScanAlertData;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UnableToCheckIn extends NFCScanViewState {
        private final NFCScanAlertData alertData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UnableToCheckIn(NFCScanAlertData alertData) {
            super(null);
            Intrinsics.checkNotNullParameter(alertData, "alertData");
            this.alertData = alertData;
        }

        public static /* synthetic */ UnableToCheckIn copy$default(UnableToCheckIn unableToCheckIn, NFCScanAlertData nFCScanAlertData, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                nFCScanAlertData = unableToCheckIn.alertData;
            }
            return unableToCheckIn.copy(nFCScanAlertData);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final NFCScanAlertData getAlertData() {
            return this.alertData;
        }

        public final UnableToCheckIn copy(NFCScanAlertData alertData) {
            Intrinsics.checkNotNullParameter(alertData, "alertData");
            return new UnableToCheckIn(alertData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UnableToCheckIn) && Intrinsics.areEqual(this.alertData, ((UnableToCheckIn) other).alertData);
        }

        public final NFCScanAlertData getAlertData() {
            return this.alertData;
        }

        public int hashCode() {
            return this.alertData.hashCode();
        }

        public String toString() {
            return "UnableToCheckIn(alertData=" + this.alertData + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: NFCScanInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/business/nfcscan/NFCScanViewState$UnsupportedDevice;", "Lcom/amazon/rabbit/business/nfcscan/NFCScanViewState;", "alertData", "Lcom/amazon/rabbit/business/nfcscan/NFCScanAlertData;", "<init>", "(Lcom/amazon/rabbit/business/nfcscan/NFCScanAlertData;)V", "getAlertData", "()Lcom/amazon/rabbit/business/nfcscan/NFCScanAlertData;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UnsupportedDevice extends NFCScanViewState {
        private final NFCScanAlertData alertData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UnsupportedDevice(NFCScanAlertData alertData) {
            super(null);
            Intrinsics.checkNotNullParameter(alertData, "alertData");
            this.alertData = alertData;
        }

        public static /* synthetic */ UnsupportedDevice copy$default(UnsupportedDevice unsupportedDevice, NFCScanAlertData nFCScanAlertData, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                nFCScanAlertData = unsupportedDevice.alertData;
            }
            return unsupportedDevice.copy(nFCScanAlertData);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final NFCScanAlertData getAlertData() {
            return this.alertData;
        }

        public final UnsupportedDevice copy(NFCScanAlertData alertData) {
            Intrinsics.checkNotNullParameter(alertData, "alertData");
            return new UnsupportedDevice(alertData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UnsupportedDevice) && Intrinsics.areEqual(this.alertData, ((UnsupportedDevice) other).alertData);
        }

        public final NFCScanAlertData getAlertData() {
            return this.alertData;
        }

        public int hashCode() {
            return this.alertData.hashCode();
        }

        public String toString() {
            return "UnsupportedDevice(alertData=" + this.alertData + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private NFCScanViewState() {
    }

    public /* synthetic */ NFCScanViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
