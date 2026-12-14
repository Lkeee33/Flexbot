package com.amazon.rabbit.android.keyforbusiness.lockbox.unlockinformation;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LockboxUnlockInformationContract.kt */
/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockinformation/LockboxUnlockInformationViewState;", "", "<init>", "()V", "Loading", "Loaded", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockinformation/LockboxUnlockInformationViewState$Loaded;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockinformation/LockboxUnlockInformationViewState$Loading;", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class LockboxUnlockInformationViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: LockboxUnlockInformationContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockinformation/LockboxUnlockInformationViewState$Loaded;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockinformation/LockboxUnlockInformationViewState;", "nfcAntennaeLocation", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/nfc/NfcAntennaeLocation;", "<init>", "(Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/nfc/NfcAntennaeLocation;)V", "getNfcAntennaeLocation", "()Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/nfc/NfcAntennaeLocation;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Loaded extends LockboxUnlockInformationViewState {
        public static final int $stable = 0;
        private final NfcAntennaeLocation nfcAntennaeLocation;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Loaded(NfcAntennaeLocation nfcAntennaeLocation) {
            super(null);
            Intrinsics.checkNotNullParameter(nfcAntennaeLocation, "nfcAntennaeLocation");
            this.nfcAntennaeLocation = nfcAntennaeLocation;
        }

        public static /* synthetic */ Loaded copy$default(Loaded loaded, NfcAntennaeLocation nfcAntennaeLocation, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                nfcAntennaeLocation = loaded.nfcAntennaeLocation;
            }
            return loaded.copy(nfcAntennaeLocation);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final NfcAntennaeLocation getNfcAntennaeLocation() {
            return this.nfcAntennaeLocation;
        }

        public final Loaded copy(NfcAntennaeLocation nfcAntennaeLocation) {
            Intrinsics.checkNotNullParameter(nfcAntennaeLocation, "nfcAntennaeLocation");
            return new Loaded(nfcAntennaeLocation);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Loaded) && this.nfcAntennaeLocation == ((Loaded) other).nfcAntennaeLocation;
        }

        public final NfcAntennaeLocation getNfcAntennaeLocation() {
            return this.nfcAntennaeLocation;
        }

        public int hashCode() {
            return this.nfcAntennaeLocation.hashCode();
        }

        public String toString() {
            return "Loaded(nfcAntennaeLocation=" + this.nfcAntennaeLocation + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: LockboxUnlockInformationContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÁ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockinformation/LockboxUnlockInformationViewState$Loading;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockinformation/LockboxUnlockInformationViewState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Loading extends LockboxUnlockInformationViewState {
        public static final int $stable = 0;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Loading);
        }

        public int hashCode() {
            return 1951560112;
        }

        public String toString() {
            return "Loading";
        }
    }

    private LockboxUnlockInformationViewState() {
    }

    public /* synthetic */ LockboxUnlockInformationViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
