package com.amazon.rabbit.android.keyforbusiness.lockbox.unlockprompt.overlay;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.nebulasdk.operationmanagers.IloqAccessPointConfiguration;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.TimeMark;

/* JADX INFO: compiled from: LockboxUnlockPromptOverlayContract.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockprompt/overlay/LockboxUnlockPromptOverlayViewState;", "", "Initialising", "ReadyToScan", "Unlocking", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockprompt/overlay/LockboxUnlockPromptOverlayViewState$Initialising;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockprompt/overlay/LockboxUnlockPromptOverlayViewState$ReadyToScan;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockprompt/overlay/LockboxUnlockPromptOverlayViewState$Unlocking;", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LockboxUnlockPromptOverlayViewState {

    /* JADX INFO: compiled from: LockboxUnlockPromptOverlayContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockprompt/overlay/LockboxUnlockPromptOverlayViewState$Initialising;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockprompt/overlay/LockboxUnlockPromptOverlayViewState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Initialising implements LockboxUnlockPromptOverlayViewState {
        public static final int $stable = 0;
        public static final Initialising INSTANCE = new Initialising();

        private Initialising() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Initialising);
        }

        public int hashCode() {
            return -1080779514;
        }

        public String toString() {
            return "Initialising";
        }
    }

    /* JADX INFO: compiled from: LockboxUnlockPromptOverlayContract.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockprompt/overlay/LockboxUnlockPromptOverlayViewState$ReadyToScan;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockprompt/overlay/LockboxUnlockPromptOverlayViewState;", "configuration", "Lcom/amazon/nebulasdk/operationmanagers/IloqAccessPointConfiguration;", "timeMark", "Lkotlin/time/TimeMark;", "nfcAntennaeLocation", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/nfc/NfcAntennaeLocation;", "isAfterError", "", "<init>", "(Lcom/amazon/nebulasdk/operationmanagers/IloqAccessPointConfiguration;Lkotlin/time/TimeMark;Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/nfc/NfcAntennaeLocation;Z)V", "getConfiguration", "()Lcom/amazon/nebulasdk/operationmanagers/IloqAccessPointConfiguration;", "getTimeMark", "()Lkotlin/time/TimeMark;", "getNfcAntennaeLocation", "()Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/nfc/NfcAntennaeLocation;", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ReadyToScan implements LockboxUnlockPromptOverlayViewState {
        public static final int $stable = 8;
        private final IloqAccessPointConfiguration configuration;
        private final boolean isAfterError;
        private final NfcAntennaeLocation nfcAntennaeLocation;
        private final TimeMark timeMark;

        public ReadyToScan(IloqAccessPointConfiguration configuration, TimeMark timeMark, NfcAntennaeLocation nfcAntennaeLocation, boolean z2) {
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            Intrinsics.checkNotNullParameter(timeMark, "timeMark");
            Intrinsics.checkNotNullParameter(nfcAntennaeLocation, "nfcAntennaeLocation");
            this.configuration = configuration;
            this.timeMark = timeMark;
            this.nfcAntennaeLocation = nfcAntennaeLocation;
            this.isAfterError = z2;
        }

        public /* synthetic */ ReadyToScan(IloqAccessPointConfiguration iloqAccessPointConfiguration, TimeMark timeMark, NfcAntennaeLocation nfcAntennaeLocation, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(iloqAccessPointConfiguration, timeMark, nfcAntennaeLocation, (i2 & 8) != 0 ? false : z2);
        }

        public static /* synthetic */ ReadyToScan copy$default(ReadyToScan readyToScan, IloqAccessPointConfiguration iloqAccessPointConfiguration, TimeMark timeMark, NfcAntennaeLocation nfcAntennaeLocation, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                iloqAccessPointConfiguration = readyToScan.configuration;
            }
            if ((i2 & 2) != 0) {
                timeMark = readyToScan.timeMark;
            }
            if ((i2 & 4) != 0) {
                nfcAntennaeLocation = readyToScan.nfcAntennaeLocation;
            }
            if ((i2 & 8) != 0) {
                z2 = readyToScan.isAfterError;
            }
            return readyToScan.copy(iloqAccessPointConfiguration, timeMark, nfcAntennaeLocation, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final IloqAccessPointConfiguration getConfiguration() {
            return this.configuration;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TimeMark getTimeMark() {
            return this.timeMark;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final NfcAntennaeLocation getNfcAntennaeLocation() {
            return this.nfcAntennaeLocation;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getIsAfterError() {
            return this.isAfterError;
        }

        public final ReadyToScan copy(IloqAccessPointConfiguration configuration, TimeMark timeMark, NfcAntennaeLocation nfcAntennaeLocation, boolean isAfterError) {
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            Intrinsics.checkNotNullParameter(timeMark, "timeMark");
            Intrinsics.checkNotNullParameter(nfcAntennaeLocation, "nfcAntennaeLocation");
            return new ReadyToScan(configuration, timeMark, nfcAntennaeLocation, isAfterError);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReadyToScan)) {
                return false;
            }
            ReadyToScan readyToScan = (ReadyToScan) other;
            return Intrinsics.areEqual(this.configuration, readyToScan.configuration) && Intrinsics.areEqual(this.timeMark, readyToScan.timeMark) && this.nfcAntennaeLocation == readyToScan.nfcAntennaeLocation && this.isAfterError == readyToScan.isAfterError;
        }

        public final IloqAccessPointConfiguration getConfiguration() {
            return this.configuration;
        }

        public final NfcAntennaeLocation getNfcAntennaeLocation() {
            return this.nfcAntennaeLocation;
        }

        public final TimeMark getTimeMark() {
            return this.timeMark;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isAfterError) + ((this.nfcAntennaeLocation.hashCode() + ((this.timeMark.hashCode() + (this.configuration.hashCode() * 31)) * 31)) * 31);
        }

        public final boolean isAfterError() {
            return this.isAfterError;
        }

        public String toString() {
            return "ReadyToScan(configuration=" + this.configuration + ", timeMark=" + this.timeMark + ", nfcAntennaeLocation=" + this.nfcAntennaeLocation + ", isAfterError=" + this.isAfterError + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: LockboxUnlockPromptOverlayContract.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockprompt/overlay/LockboxUnlockPromptOverlayViewState$Unlocking;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockprompt/overlay/LockboxUnlockPromptOverlayViewState;", "configuration", "Lcom/amazon/nebulasdk/operationmanagers/IloqAccessPointConfiguration;", "nfcAntennaeLocation", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/nfc/NfcAntennaeLocation;", "unlockingStatus", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockprompt/overlay/UnlockingProgressStatus;", "<init>", "(Lcom/amazon/nebulasdk/operationmanagers/IloqAccessPointConfiguration;Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/nfc/NfcAntennaeLocation;Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockprompt/overlay/UnlockingProgressStatus;)V", "getConfiguration", "()Lcom/amazon/nebulasdk/operationmanagers/IloqAccessPointConfiguration;", "getNfcAntennaeLocation", "()Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/nfc/NfcAntennaeLocation;", "getUnlockingStatus", "()Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockprompt/overlay/UnlockingProgressStatus;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Unlocking implements LockboxUnlockPromptOverlayViewState {
        public static final int $stable = 8;
        private final IloqAccessPointConfiguration configuration;
        private final NfcAntennaeLocation nfcAntennaeLocation;
        private final UnlockingProgressStatus unlockingStatus;

        public Unlocking(IloqAccessPointConfiguration configuration, NfcAntennaeLocation nfcAntennaeLocation, UnlockingProgressStatus unlockingStatus) {
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            Intrinsics.checkNotNullParameter(nfcAntennaeLocation, "nfcAntennaeLocation");
            Intrinsics.checkNotNullParameter(unlockingStatus, "unlockingStatus");
            this.configuration = configuration;
            this.nfcAntennaeLocation = nfcAntennaeLocation;
            this.unlockingStatus = unlockingStatus;
        }

        public static /* synthetic */ Unlocking copy$default(Unlocking unlocking, IloqAccessPointConfiguration iloqAccessPointConfiguration, NfcAntennaeLocation nfcAntennaeLocation, UnlockingProgressStatus unlockingProgressStatus, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                iloqAccessPointConfiguration = unlocking.configuration;
            }
            if ((i2 & 2) != 0) {
                nfcAntennaeLocation = unlocking.nfcAntennaeLocation;
            }
            if ((i2 & 4) != 0) {
                unlockingProgressStatus = unlocking.unlockingStatus;
            }
            return unlocking.copy(iloqAccessPointConfiguration, nfcAntennaeLocation, unlockingProgressStatus);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final IloqAccessPointConfiguration getConfiguration() {
            return this.configuration;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final NfcAntennaeLocation getNfcAntennaeLocation() {
            return this.nfcAntennaeLocation;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final UnlockingProgressStatus getUnlockingStatus() {
            return this.unlockingStatus;
        }

        public final Unlocking copy(IloqAccessPointConfiguration configuration, NfcAntennaeLocation nfcAntennaeLocation, UnlockingProgressStatus unlockingStatus) {
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            Intrinsics.checkNotNullParameter(nfcAntennaeLocation, "nfcAntennaeLocation");
            Intrinsics.checkNotNullParameter(unlockingStatus, "unlockingStatus");
            return new Unlocking(configuration, nfcAntennaeLocation, unlockingStatus);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Unlocking)) {
                return false;
            }
            Unlocking unlocking = (Unlocking) other;
            return Intrinsics.areEqual(this.configuration, unlocking.configuration) && this.nfcAntennaeLocation == unlocking.nfcAntennaeLocation && this.unlockingStatus == unlocking.unlockingStatus;
        }

        public final IloqAccessPointConfiguration getConfiguration() {
            return this.configuration;
        }

        public final NfcAntennaeLocation getNfcAntennaeLocation() {
            return this.nfcAntennaeLocation;
        }

        public final UnlockingProgressStatus getUnlockingStatus() {
            return this.unlockingStatus;
        }

        public int hashCode() {
            return this.unlockingStatus.hashCode() + ((this.nfcAntennaeLocation.hashCode() + (this.configuration.hashCode() * 31)) * 31);
        }

        public String toString() {
            return "Unlocking(configuration=" + this.configuration + ", nfcAntennaeLocation=" + this.nfcAntennaeLocation + ", unlockingStatus=" + this.unlockingStatus + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }
}
