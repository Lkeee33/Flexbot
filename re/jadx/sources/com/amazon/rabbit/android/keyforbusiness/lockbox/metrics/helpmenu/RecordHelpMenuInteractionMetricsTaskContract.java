package com.amazon.rabbit.android.keyforbusiness.lockbox.metrics.helpmenu;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.LockboxDeliveryBundle;
import com.amazon.rabbit.android.keyforbusiness.lockbox.metrics.LockboxIngressPoint;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RecordHelpMenuInteractionMetricsTaskContract.kt */
/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/metrics/helpmenu/RecordHelpMenuInteractionMetricsTaskContract;", "", "helpIngressPoint", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/metrics/LockboxIngressPoint;", "lockboxDeliveryBundle", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/LockboxDeliveryBundle;", "action", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/metrics/helpmenu/HelpMenuAction;", "<init>", "(Lcom/amazon/rabbit/android/keyforbusiness/lockbox/metrics/LockboxIngressPoint;Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/LockboxDeliveryBundle;Lcom/amazon/rabbit/android/keyforbusiness/lockbox/metrics/helpmenu/HelpMenuAction;)V", "getHelpIngressPoint", "()Lcom/amazon/rabbit/android/keyforbusiness/lockbox/metrics/LockboxIngressPoint;", "getLockboxDeliveryBundle", "()Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/LockboxDeliveryBundle;", "getAction", "()Lcom/amazon/rabbit/android/keyforbusiness/lockbox/metrics/helpmenu/HelpMenuAction;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RecordHelpMenuInteractionMetricsTaskContract {
    public static final int $stable = 8;
    private final HelpMenuAction action;
    private final LockboxIngressPoint helpIngressPoint;
    private final LockboxDeliveryBundle lockboxDeliveryBundle;

    public RecordHelpMenuInteractionMetricsTaskContract(LockboxIngressPoint helpIngressPoint, LockboxDeliveryBundle lockboxDeliveryBundle, HelpMenuAction action) {
        Intrinsics.checkNotNullParameter(helpIngressPoint, "helpIngressPoint");
        Intrinsics.checkNotNullParameter(lockboxDeliveryBundle, "lockboxDeliveryBundle");
        Intrinsics.checkNotNullParameter(action, "action");
        this.helpIngressPoint = helpIngressPoint;
        this.lockboxDeliveryBundle = lockboxDeliveryBundle;
        this.action = action;
    }

    public static /* synthetic */ RecordHelpMenuInteractionMetricsTaskContract copy$default(RecordHelpMenuInteractionMetricsTaskContract recordHelpMenuInteractionMetricsTaskContract, LockboxIngressPoint lockboxIngressPoint, LockboxDeliveryBundle lockboxDeliveryBundle, HelpMenuAction helpMenuAction, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            lockboxIngressPoint = recordHelpMenuInteractionMetricsTaskContract.helpIngressPoint;
        }
        if ((i2 & 2) != 0) {
            lockboxDeliveryBundle = recordHelpMenuInteractionMetricsTaskContract.lockboxDeliveryBundle;
        }
        if ((i2 & 4) != 0) {
            helpMenuAction = recordHelpMenuInteractionMetricsTaskContract.action;
        }
        return recordHelpMenuInteractionMetricsTaskContract.copy(lockboxIngressPoint, lockboxDeliveryBundle, helpMenuAction);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LockboxIngressPoint getHelpIngressPoint() {
        return this.helpIngressPoint;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LockboxDeliveryBundle getLockboxDeliveryBundle() {
        return this.lockboxDeliveryBundle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final HelpMenuAction getAction() {
        return this.action;
    }

    public final RecordHelpMenuInteractionMetricsTaskContract copy(LockboxIngressPoint helpIngressPoint, LockboxDeliveryBundle lockboxDeliveryBundle, HelpMenuAction action) {
        Intrinsics.checkNotNullParameter(helpIngressPoint, "helpIngressPoint");
        Intrinsics.checkNotNullParameter(lockboxDeliveryBundle, "lockboxDeliveryBundle");
        Intrinsics.checkNotNullParameter(action, "action");
        return new RecordHelpMenuInteractionMetricsTaskContract(helpIngressPoint, lockboxDeliveryBundle, action);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecordHelpMenuInteractionMetricsTaskContract)) {
            return false;
        }
        RecordHelpMenuInteractionMetricsTaskContract recordHelpMenuInteractionMetricsTaskContract = (RecordHelpMenuInteractionMetricsTaskContract) other;
        return this.helpIngressPoint == recordHelpMenuInteractionMetricsTaskContract.helpIngressPoint && Intrinsics.areEqual(this.lockboxDeliveryBundle, recordHelpMenuInteractionMetricsTaskContract.lockboxDeliveryBundle) && this.action == recordHelpMenuInteractionMetricsTaskContract.action;
    }

    public final HelpMenuAction getAction() {
        return this.action;
    }

    public final LockboxIngressPoint getHelpIngressPoint() {
        return this.helpIngressPoint;
    }

    public final LockboxDeliveryBundle getLockboxDeliveryBundle() {
        return this.lockboxDeliveryBundle;
    }

    public int hashCode() {
        return this.action.hashCode() + ((this.lockboxDeliveryBundle.hashCode() + (this.helpIngressPoint.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "RecordHelpMenuInteractionMetricsTaskContract(helpIngressPoint=" + this.helpIngressPoint + ", lockboxDeliveryBundle=" + this.lockboxDeliveryBundle + ", action=" + this.action + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
