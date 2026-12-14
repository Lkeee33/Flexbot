package com.amazon.rabbit.android.securedelivery.securedeliverylockprogress;

import com.amazon.ags.APStateEnum;
import com.amazon.nebulasdk.utils.FallbackReason;
import kotlin.Metadata;

/* JADX INFO: compiled from: SecureDeliveryLockProgressContract.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J*\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\nH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/securedeliverylockprogress/SecureDeliveryLockProgressListener;", "", "onSuccess", "", "initialAccessPointState", "Lcom/amazon/ags/APStateEnum;", "onFailure", "fallbackReason", "Lcom/amazon/nebulasdk/utils/FallbackReason;", "isRetriable", "", "garageConfirmed", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SecureDeliveryLockProgressListener {

    /* JADX INFO: compiled from: SecureDeliveryLockProgressContract.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void onFailure$default(SecureDeliveryLockProgressListener secureDeliveryLockProgressListener, FallbackReason fallbackReason, boolean z2, APStateEnum aPStateEnum, boolean z3, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onFailure");
        }
        if ((i2 & 8) != 0) {
            z3 = false;
        }
        secureDeliveryLockProgressListener.onFailure(fallbackReason, z2, aPStateEnum, z3);
    }

    void onFailure(FallbackReason fallbackReason, boolean isRetriable, APStateEnum initialAccessPointState, boolean garageConfirmed);

    void onSuccess(APStateEnum initialAccessPointState);
}
