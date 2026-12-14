package com.amazon.rabbit.android.presentation.delivery.deliverybox;

import a.Q$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.feedback.dao.FeedbackDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnterDeliveryBoxInfoInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/delivery/deliverybox/EnterDeliveryBoxInfoEvent;", "", "<init>", "()V", "SkipStepDialogConfirmed", "PrimaryButtonClicked", "Lcom/amazon/rabbit/android/presentation/delivery/deliverybox/EnterDeliveryBoxInfoEvent$PrimaryButtonClicked;", "Lcom/amazon/rabbit/android/presentation/delivery/deliverybox/EnterDeliveryBoxInfoEvent$SkipStepDialogConfirmed;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class EnterDeliveryBoxInfoEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: EnterDeliveryBoxInfoInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000bJ\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/presentation/delivery/deliverybox/EnterDeliveryBoxInfoEvent$PrimaryButtonClicked;", "Lcom/amazon/rabbit/android/presentation/delivery/deliverybox/EnterDeliveryBoxInfoEvent;", "lockerId", "", FeedbackDaoConstants.COL_ACCESS_CODE, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getLockerId$app_StandaloneDefaultPermProdRelease", "()Ljava/lang/String;", "getAccessCode$app_StandaloneDefaultPermProdRelease", "component1", "component1$app_StandaloneDefaultPermProdRelease", "component2", "component2$app_StandaloneDefaultPermProdRelease", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PrimaryButtonClicked extends EnterDeliveryBoxInfoEvent {
        public static final int $stable = 0;
        private final String accessCode;
        private final String lockerId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PrimaryButtonClicked(String lockerId, String accessCode) {
            super(null);
            Intrinsics.checkNotNullParameter(lockerId, "lockerId");
            Intrinsics.checkNotNullParameter(accessCode, "accessCode");
            this.lockerId = lockerId;
            this.accessCode = accessCode;
        }

        public static /* synthetic */ PrimaryButtonClicked copy$default(PrimaryButtonClicked primaryButtonClicked, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = primaryButtonClicked.lockerId;
            }
            if ((i2 & 2) != 0) {
                str2 = primaryButtonClicked.accessCode;
            }
            return primaryButtonClicked.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1$app_StandaloneDefaultPermProdRelease, reason: from getter */
        public final String getLockerId() {
            return this.lockerId;
        }

        /* JADX INFO: renamed from: component2$app_StandaloneDefaultPermProdRelease, reason: from getter */
        public final String getAccessCode() {
            return this.accessCode;
        }

        public final PrimaryButtonClicked copy(String lockerId, String accessCode) {
            Intrinsics.checkNotNullParameter(lockerId, "lockerId");
            Intrinsics.checkNotNullParameter(accessCode, "accessCode");
            return new PrimaryButtonClicked(lockerId, accessCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PrimaryButtonClicked)) {
                return false;
            }
            PrimaryButtonClicked primaryButtonClicked = (PrimaryButtonClicked) other;
            return Intrinsics.areEqual(this.lockerId, primaryButtonClicked.lockerId) && Intrinsics.areEqual(this.accessCode, primaryButtonClicked.accessCode);
        }

        public final String getAccessCode$app_StandaloneDefaultPermProdRelease() {
            return this.accessCode;
        }

        public final String getLockerId$app_StandaloneDefaultPermProdRelease() {
            return this.lockerId;
        }

        public int hashCode() {
            return this.accessCode.hashCode() + (this.lockerId.hashCode() * 31);
        }

        public String toString() {
            return Q$$ExternalSyntheticOutline0.m("PrimaryButtonClicked(lockerId=", this.lockerId, ", accessCode=", this.accessCode, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: EnterDeliveryBoxInfoInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/delivery/deliverybox/EnterDeliveryBoxInfoEvent$SkipStepDialogConfirmed;", "Lcom/amazon/rabbit/android/presentation/delivery/deliverybox/EnterDeliveryBoxInfoEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SkipStepDialogConfirmed extends EnterDeliveryBoxInfoEvent {
        public static final int $stable = 0;
        public static final SkipStepDialogConfirmed INSTANCE = new SkipStepDialogConfirmed();

        private SkipStepDialogConfirmed() {
            super(null);
        }
    }

    private EnterDeliveryBoxInfoEvent() {
    }

    public /* synthetic */ EnterDeliveryBoxInfoEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
