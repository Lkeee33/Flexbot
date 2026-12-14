package com.amazon.rabbit.android.business.routeassignment.models;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.presentation.pickup.PickupActivity;
import com.amazon.rabbit.pickupscanscreenconstraints.PickupIntentContract;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PickupIntentProvider.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/business/routeassignment/models/PickupIntentProviderImpl;", "Lcom/amazon/rabbit/android/business/routeassignment/models/PickupIntentProvider;", "<init>", "()V", "getPickupIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "contract", "Lcom/amazon/rabbit/pickupscanscreenconstraints/PickupIntentContract;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PickupIntentProviderImpl implements PickupIntentProvider {
    public static final int $stable = 0;

    @Inject
    public PickupIntentProviderImpl() {
    }

    @Override // com.amazon.rabbit.android.business.routeassignment.models.PickupIntentProvider
    public Intent getPickupIntent(Context context, PickupIntentContract contract) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contract, "contract");
        Bundle bundle = new Bundle();
        bundle.putParcelable(PickupActivity.ARG_SCAN_CONSTRAINT_KEY, contract.getScanConstraint());
        bundle.putString(PickupActivity.ARG_ROUTE_ID_KEY, contract.getRouteId());
        Intent intent = PickupActivity.getIntent(context, bundle);
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        return intent;
    }
}
