package com.amazon.rabbit.android.presentation.checkin;

import android.app.Activity;
import android.content.Intent;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.RLog;
import javax.inject.Inject;
import kotlin.Metadata;

/* JADX INFO: compiled from: CheckInWorkFlowController.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\tB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/presentation/checkin/CheckInWorkFlowController;", "", "<init>", "()V", "launchCheckIn", "", "activity", "Landroid/app/Activity;", "startCheckInActivity", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CheckInWorkFlowController {
    public static final int $stable = 0;
    private static final String TAG = "CheckInWorkFlowController";

    @Inject
    public CheckInWorkFlowController() {
    }

    private final void startCheckInActivity(Activity activity) {
        Intent intent = new Intent(activity, (Class<?>) CheckinActivity.class);
        intent.setFlags(67108864);
        activity.startActivity(intent);
    }

    public final void launchCheckIn(Activity activity) {
        if (activity != null) {
            startCheckInActivity(activity);
        } else {
            RLog.e(TAG, "CheckInWorkFlowController Activity is null", (Throwable) null);
        }
    }
}
