package com.amazon.rabbit.android.accessinformation.accessdialog;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.keygatewayservice.constants.AccessPointType;
import com.amazon.rabbit.android.accessinformation.usecase.OneClickAccessUnlockStatus;
import com.amazon.rabbit.android.accessinformation.usecase.OneClickAccessUnlockUseCaseStatus;
import com.amazon.rabbit.android.accessinformation.usecase.UnlockFailureReason;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LockActionTaskStatusEventTranslator.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 1)
@Singleton
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0002J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/accessdialog/LockActionTaskStatusEventTranslator;", "", "<init>", "()V", "getLockActionTaskStatusEvent", "Lcom/amazon/rabbit/android/accessinformation/accessdialog/AccessEvent;", "oneClickAccessUnlockUseCaseStatus", "Lcom/amazon/rabbit/android/accessinformation/usecase/OneClickAccessUnlockUseCaseStatus;", "onLockActionTaskStatusFailure", "status", "Lcom/amazon/rabbit/android/accessinformation/usecase/OneClickAccessUnlockUseCaseStatus$Failure;", "onLockActionTaskStatusInProgress", "onLockActionTaskStatusSuccess", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LockActionTaskStatusEventTranslator {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: LockActionTaskStatusEventTranslator.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[OneClickAccessUnlockStatus.values().length];
            try {
                iArr[OneClickAccessUnlockStatus.IN_PROGRESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OneClickAccessUnlockStatus.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OneClickAccessUnlockStatus.FAILURE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[AccessPointType.values().length];
            try {
                iArr2[AccessPointType.RINGTERCOMv1_R2O.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Inject
    public LockActionTaskStatusEventTranslator() {
    }

    private final AccessEvent onLockActionTaskStatusFailure(OneClickAccessUnlockUseCaseStatus.Failure status) {
        UnlockFailureReason reason = status.getReason();
        if (reason instanceof UnlockFailureReason.BleConnectivity) {
            return new AccessEvent.BleUnlockFailed(status.getState().getAccessPointId());
        }
        if (reason instanceof UnlockFailureReason.General) {
            return new AccessEvent.UnlockFailed(status.getState().getAccessPointId(), status.getState().getAccessPointName());
        }
        throw new NoWhenBranchMatchedException();
    }

    private final AccessEvent onLockActionTaskStatusInProgress(OneClickAccessUnlockUseCaseStatus oneClickAccessUnlockUseCaseStatus) {
        if (WhenMappings.$EnumSwitchMapping$1[oneClickAccessUnlockUseCaseStatus.getState().getAccessPointType().ordinal()] == 1) {
            return AccessEvent.RingToOpenUnlockInProgress.INSTANCE;
        }
        return null;
    }

    private final AccessEvent onLockActionTaskStatusSuccess(OneClickAccessUnlockUseCaseStatus oneClickAccessUnlockUseCaseStatus) {
        return WhenMappings.$EnumSwitchMapping$1[oneClickAccessUnlockUseCaseStatus.getState().getAccessPointType().ordinal()] == 1 ? new AccessEvent.RingToOpenEnterDoorSucceeded(oneClickAccessUnlockUseCaseStatus.getState().getAccessPointId()) : new AccessEvent.UnlockSucceeded(oneClickAccessUnlockUseCaseStatus.getState().getAccessPointId(), oneClickAccessUnlockUseCaseStatus.getState().getAccessPointName());
    }

    public final AccessEvent getLockActionTaskStatusEvent(OneClickAccessUnlockUseCaseStatus oneClickAccessUnlockUseCaseStatus) {
        Intrinsics.checkNotNullParameter(oneClickAccessUnlockUseCaseStatus, "oneClickAccessUnlockUseCaseStatus");
        if (oneClickAccessUnlockUseCaseStatus instanceof OneClickAccessUnlockUseCaseStatus.Reset) {
            return null;
        }
        if (oneClickAccessUnlockUseCaseStatus instanceof OneClickAccessUnlockUseCaseStatus.Failure) {
            return onLockActionTaskStatusFailure((OneClickAccessUnlockUseCaseStatus.Failure) oneClickAccessUnlockUseCaseStatus);
        }
        int i2 = WhenMappings.$EnumSwitchMapping$0[oneClickAccessUnlockUseCaseStatus.getStatus().ordinal()];
        if (i2 == 1) {
            return onLockActionTaskStatusInProgress(oneClickAccessUnlockUseCaseStatus);
        }
        if (i2 == 2) {
            return onLockActionTaskStatusSuccess(oneClickAccessUnlockUseCaseStatus);
        }
        if (i2 == 3) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }
}
