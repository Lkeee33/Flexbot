package com.amazon.rabbit.android.presentation.stops.delegate;

import android.content.Context;
import android.content.Intent;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.stops.model.Stop;
import com.amazon.rabbit.android.onroad.core.stops.StopKeysAndSubstopKeys;
import com.amazon.rabbit.android.presentation.stops.removal.ReturnItemsActivity;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReturnItemsNavigatorImpl.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/presentation/stops/delegate/ReturnItemsNavigatorImpl;", "Lcom/amazon/rabbit/android/presentation/stops/delegate/ReturnItemsNavigator;", "<init>", "()V", "launchViewOnly", "", "context", "Landroid/content/Context;", "stop", "Lcom/amazon/rabbit/android/data/stops/model/Stop;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReturnItemsNavigatorImpl implements ReturnItemsNavigator {
    public static final int $stable = 0;

    @Inject
    public ReturnItemsNavigatorImpl() {
    }

    @Override // com.amazon.rabbit.android.presentation.stops.delegate.ReturnItemsNavigator
    public void launchViewOnly(Context context, Stop stop) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stop, "stop");
        Intent intent = new Intent(context, (Class<?>) ReturnItemsActivity.class);
        StopKeysAndSubstopKeys.newInstanceFromStop(stop).addToIntentExtras(intent);
        intent.putExtra(ReturnItemsActivity.RETURN_MENU_REASON, "ORDER_NO_LONGER_WANTED");
        intent.putExtra(ReturnItemsActivity.VIEW_MODE, "VIEW_ONLY");
        context.startActivity(intent);
    }
}
