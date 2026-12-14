package com.amazon.rabbit.android.onroad.core.packages;

import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import com.amazon.rabbit.android.onroad.core.R;
import com.amazon.rabbit.lasthundredyards.models.ParcelState;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ParcelStateIconExtensions.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0007\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0015\u0010\u0005\u001a\u00020\u0001*\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004\"\u0015\u0010\u0007\u001a\u00020\u0001*\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\b\u0010\u0004¨\u0006\t"}, d2 = {"drawableRes", "", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelState;", "getDrawableRes", "(Lcom/amazon/rabbit/lasthundredyards/models/ParcelState;)I", "deliveryStringRes", "getDeliveryStringRes", "pickupStringRes", "getPickupStringRes", "RabbitAndroidOnRoadCore_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ParcelStateIconExtensionsKt {
    @StringRes
    public static final int getDeliveryStringRes(ParcelState parcelState) {
        Intrinsics.checkNotNullParameter(parcelState, "<this>");
        if (parcelState instanceof ParcelState.Pending) {
            if (((ParcelState.Pending) parcelState).isReattempt()) {
                return R.string.package_status_reattemptable;
            }
            return 0;
        }
        if (parcelState instanceof ParcelState.Reattemptable) {
            return ((ParcelState.Reattemptable) parcelState).isMissing() ? R.string.package_status_missing_reattemptable : R.string.package_status_reattemptable;
        }
        if (parcelState instanceof ParcelState.Failed) {
            return ((ParcelState.Failed) parcelState).isMissing() ? R.string.package_status_missing_failed : R.string.package_status_failed;
        }
        if (parcelState instanceof ParcelState.Successful) {
            return R.string.package_status_success;
        }
        throw new NoWhenBranchMatchedException();
    }

    @DrawableRes
    public static final int getDrawableRes(ParcelState parcelState) {
        Intrinsics.checkNotNullParameter(parcelState, "<this>");
        if (parcelState instanceof ParcelState.Pending) {
            if (((ParcelState.Pending) parcelState).isReattempt()) {
                return R.drawable.rds_reattempt;
            }
            return 0;
        }
        if (parcelState instanceof ParcelState.Reattemptable) {
            return ((ParcelState.Reattemptable) parcelState).isMissing() ? R.drawable.rds_missing : R.drawable.rds_reattempt;
        }
        if (parcelState instanceof ParcelState.Failed) {
            return R.drawable.rds_do_not_deliver;
        }
        if (parcelState instanceof ParcelState.Successful) {
            return R.drawable.rds_delivered;
        }
        throw new NoWhenBranchMatchedException();
    }

    @StringRes
    public static final int getPickupStringRes(ParcelState parcelState) {
        Intrinsics.checkNotNullParameter(parcelState, "<this>");
        if (parcelState instanceof ParcelState.Pending) {
            if (((ParcelState.Pending) parcelState).isReattempt()) {
                return R.string.package_status_reattemptable;
            }
            return 0;
        }
        if (parcelState instanceof ParcelState.Reattemptable) {
            return ((ParcelState.Reattemptable) parcelState).isMissing() ? R.string.package_status_missing_reattemptable : R.string.package_status_reattemptable;
        }
        if (parcelState instanceof ParcelState.Failed) {
            return R.string.pickup_package_status_failed;
        }
        if (parcelState instanceof ParcelState.Successful) {
            return R.string.pickup_package_status_success;
        }
        throw new NoWhenBranchMatchedException();
    }
}
