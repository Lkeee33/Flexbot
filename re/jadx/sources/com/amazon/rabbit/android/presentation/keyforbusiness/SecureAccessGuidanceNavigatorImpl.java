package com.amazon.rabbit.android.presentation.keyforbusiness;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.accessinformation.api.navigation.SecureAccessGuidanceInput;
import com.amazon.rabbit.android.accessinformation.api.navigation.SecureAccessGuidanceNavigator;
import com.amazon.rabbit.android.accessinformation.api.navigation.SecureAccessLockboxGuidanceInput;
import com.amazon.rabbit.android.guidance.DriverGuidanceExecutorActivity;
import com.amazon.rabbit.android.guidance.RabbitGuidanceType;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import com.google.gson.Gson;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SecureAccessGuidanceNavigatorImpl.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/keyforbusiness/SecureAccessGuidanceNavigatorImpl;", "Lcom/amazon/rabbit/android/accessinformation/api/navigation/SecureAccessGuidanceNavigator;", "<init>", "()V", "showSecureAccessGuidance", "", "activity", "Landroid/app/Activity;", HistoryManagerImpl.INPUT_KEY, "Lcom/amazon/rabbit/android/accessinformation/api/navigation/SecureAccessGuidanceInput;", "showSecureAccessLockboxGuidance", "Lcom/amazon/rabbit/android/accessinformation/api/navigation/SecureAccessLockboxGuidanceInput;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SecureAccessGuidanceNavigatorImpl implements SecureAccessGuidanceNavigator {
    public static final int $stable = 0;

    @Inject
    public SecureAccessGuidanceNavigatorImpl() {
    }

    @Override // com.amazon.rabbit.android.accessinformation.api.navigation.SecureAccessGuidanceNavigator
    public void showSecureAccessGuidance(Activity activity, SecureAccessGuidanceInput input) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(input, "input");
        try {
            activity.startActivity(DriverGuidanceExecutorActivity.INSTANCE.newIntent(activity, RabbitGuidanceType.SecureAccessGuidance, new Gson().toJson(input).toString()));
        } catch (ActivityNotFoundException e2) {
            RLog.e("SecureAccessGuidanceNavigatorImpl", "Failed to start DriverGuidanceExecutorActivity - " + e2, (Throwable) null);
        } catch (Exception e3) {
            RLog.e("SecureAccessGuidanceNavigatorImpl", "Unexpected error showing secure access guidance - " + e3, (Throwable) null);
        }
    }

    @Override // com.amazon.rabbit.android.accessinformation.api.navigation.SecureAccessGuidanceNavigator
    public void showSecureAccessLockboxGuidance(Activity activity, SecureAccessLockboxGuidanceInput input) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(input, "input");
        try {
            activity.startActivity(DriverGuidanceExecutorActivity.INSTANCE.newIntent(activity, RabbitGuidanceType.SecureAccessLockboxGuidance, new Gson().toJson(input).toString()));
        } catch (ActivityNotFoundException e2) {
            RLog.e("SecureAccessGuidanceNavigatorImpl", "Failed to start DriverGuidanceExecutorActivity - " + e2, (Throwable) null);
        } catch (Exception e3) {
            RLog.e("SecureAccessGuidanceNavigatorImpl", "Unexpected error showing secure access lockbox guidance - " + e3, (Throwable) null);
        }
    }
}
