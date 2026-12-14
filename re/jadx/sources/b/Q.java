package b;

import com.iloq.lock.communication.sdk.api.data.LockOpenFailureReason;
import com.iloq.lock.communication.sdk.api.data.NfcDeviceType;
import com.iloq.mobile.keyupdater.IloqMobileKeyUpdaterImpl;
import l.d;

/* JADX INFO: loaded from: classes22.dex */
public abstract /* synthetic */ class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f483c;

    static {
        int[] iArr = new int[d.values().length];
        try {
            iArr[2] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            d dVar = d.f8943a;
            iArr[0] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            d dVar2 = d.f8943a;
            iArr[1] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            d dVar3 = d.f8943a;
            iArr[4] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            d dVar4 = d.f8943a;
            iArr[3] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        int[] iArr2 = new int[NfcDeviceType.values().length];
        try {
            iArr2[NfcDeviceType.K5_KEY.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[NfcDeviceType.K55S_2_KEY.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[NfcDeviceType.NFC_READER.ordinal()] = 3;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr2[NfcDeviceType.NFC_LOCK.ordinal()] = 4;
        } catch (NoSuchFieldError unused9) {
        }
        f481a = iArr2;
        int[] iArr3 = new int[LockOpenFailureReason.values().length];
        try {
            iArr3[LockOpenFailureReason.GeneralFailure.ordinal()] = 1;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr3[LockOpenFailureReason.ReaderPinRequired.ordinal()] = 2;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr3[LockOpenFailureReason.ReaderStatusNotAvailable.ordinal()] = 3;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr3[LockOpenFailureReason.TimeRestrictionsExceeded.ordinal()] = 4;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr3[LockOpenFailureReason.OnlineCheckFailedInvalidKeyPacket.ordinal()] = 5;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            iArr3[LockOpenFailureReason.OnlineCheckFailedConnectionFailure.ordinal()] = 6;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            iArr3[LockOpenFailureReason.TimeChanged.ordinal()] = 7;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            iArr3[LockOpenFailureReason.NoKeys.ordinal()] = 8;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            iArr3[LockOpenFailureReason.NoAccess.ordinal()] = 9;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            iArr3[LockOpenFailureReason.KeyExpired.ordinal()] = 10;
        } catch (NoSuchFieldError unused19) {
        }
        try {
            iArr3[LockOpenFailureReason.CredentialSyncRunning.ordinal()] = 11;
        } catch (NoSuchFieldError unused20) {
        }
        try {
            iArr3[LockOpenFailureReason.ConnectionFailure.ordinal()] = 12;
        } catch (NoSuchFieldError unused21) {
        }
        try {
            iArr3[LockOpenFailureReason.LockGroupChanged.ordinal()] = 13;
        } catch (NoSuchFieldError unused22) {
        }
        try {
            iArr3[LockOpenFailureReason.EmptyLock.ordinal()] = 14;
        } catch (NoSuchFieldError unused23) {
        }
        try {
            iArr3[LockOpenFailureReason.KeyGroupNotAllowed.ordinal()] = 15;
        } catch (NoSuchFieldError unused24) {
        }
        try {
            iArr3[LockOpenFailureReason.KeyInBlockList.ordinal()] = 16;
        } catch (NoSuchFieldError unused25) {
        }
        try {
            iArr3[LockOpenFailureReason.KeyNotValid.ordinal()] = 17;
        } catch (NoSuchFieldError unused26) {
        }
        try {
            iArr3[LockOpenFailureReason.NoValidAccessRights.ordinal()] = 18;
        } catch (NoSuchFieldError unused27) {
        }
        try {
            iArr3[LockOpenFailureReason.TimeRestrictionsExceedStartOrEndTimeNotValid.ordinal()] = 19;
        } catch (NoSuchFieldError unused28) {
        }
        try {
            iArr3[LockOpenFailureReason.WeekCalendarNotAnymoreValid.ordinal()] = 20;
        } catch (NoSuchFieldError unused29) {
        }
        try {
            iArr3[LockOpenFailureReason.WeekCalendarNotYetValid.ordinal()] = 21;
        } catch (NoSuchFieldError unused30) {
        }
        try {
            iArr3[LockOpenFailureReason.LockNotSupported.ordinal()] = 22;
        } catch (NoSuchFieldError unused31) {
        }
        f482b = iArr3;
        int[] iArr4 = new int[IloqMobileKeyUpdaterImpl.KeyUpdateResult.values().length];
        try {
            iArr4[IloqMobileKeyUpdaterImpl.KeyUpdateResult.RESULT_UPDATE_OK.ordinal()] = 1;
        } catch (NoSuchFieldError unused32) {
        }
        try {
            iArr4[IloqMobileKeyUpdaterImpl.KeyUpdateResult.RESULT_NFC_DEVICE_NOT_PROVIDED.ordinal()] = 2;
        } catch (NoSuchFieldError unused33) {
        }
        try {
            iArr4[IloqMobileKeyUpdaterImpl.KeyUpdateResult.RESULT_NETWORK_NOT_AVAILABLE.ordinal()] = 3;
        } catch (NoSuchFieldError unused34) {
        }
        try {
            iArr4[IloqMobileKeyUpdaterImpl.KeyUpdateResult.RESULT_CONNECTION_SUSPENDED.ordinal()] = 4;
        } catch (NoSuchFieldError unused35) {
        }
        try {
            iArr4[IloqMobileKeyUpdaterImpl.KeyUpdateResult.RESULT_PROGRAMMED_STATUS_MEMORY_FULL.ordinal()] = 5;
        } catch (NoSuchFieldError unused36) {
        }
        try {
            iArr4[IloqMobileKeyUpdaterImpl.KeyUpdateResult.RESULT_PROGRAMMED_STATUS_GENERAL_FAIL.ordinal()] = 6;
        } catch (NoSuchFieldError unused37) {
        }
        try {
            iArr4[IloqMobileKeyUpdaterImpl.KeyUpdateResult.RESULT_FACTORY_STATE_KEY.ordinal()] = 7;
        } catch (NoSuchFieldError unused38) {
        }
        try {
            iArr4[IloqMobileKeyUpdaterImpl.KeyUpdateResult.RESULT_NOT_AUTHENTICATED.ordinal()] = 8;
        } catch (NoSuchFieldError unused39) {
        }
        f483c = iArr4;
    }
}
