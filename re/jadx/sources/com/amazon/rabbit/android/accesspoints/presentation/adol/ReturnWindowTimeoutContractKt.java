package com.amazon.rabbit.android.accesspoints.presentation.adol;

import android.content.Context;
import com.amazon.rabbit.android.accesspoints.R;
import com.amazon.rabbit.android.presentation.presentgenericcontent.PresentGenericContentContract;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReturnWindowTimeoutContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"RETURN_WINDOW_TIMEOUT_ICON_RESOURCE", "", "returnWindowTimeoutContract", "Lcom/amazon/rabbit/android/presentation/presentgenericcontent/PresentGenericContentContract;", "context", "Landroid/content/Context;", "RabbitAndroidAccessPoints_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ReturnWindowTimeoutContractKt {
    private static final String RETURN_WINDOW_TIMEOUT_ICON_RESOURCE = "rds_alert_error_large";

    public static final PresentGenericContentContract returnWindowTimeoutContract(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getResources().getString(R.string.adolDropoffInstructionTitle);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new PresentGenericContentContract(string, RETURN_WINDOW_TIMEOUT_ICON_RESOURCE, context.getResources().getString(R.string.adolReturnTimeExpired), context.getResources().getString(R.string.adolReturnToStationMessage), null, null, context.getResources().getString(R.string.adolExceptionGotIt), false, null, false, context.getResources().getResourceName(R.style.AlertGenericContentTheme), false, null, 6784, null);
    }
}
