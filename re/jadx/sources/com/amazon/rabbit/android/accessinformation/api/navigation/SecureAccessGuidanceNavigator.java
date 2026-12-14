package com.amazon.rabbit.android.accessinformation.api.navigation;

import android.app.Activity;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import kotlin.Metadata;

/* JADX INFO: compiled from: SecureAccessGuidanceNavigator.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/navigation/SecureAccessGuidanceNavigator;", "", "showSecureAccessGuidance", "", "activity", "Landroid/app/Activity;", HistoryManagerImpl.INPUT_KEY, "Lcom/amazon/rabbit/android/accessinformation/api/navigation/SecureAccessGuidanceInput;", "showSecureAccessLockboxGuidance", "Lcom/amazon/rabbit/android/accessinformation/api/navigation/SecureAccessLockboxGuidanceInput;", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SecureAccessGuidanceNavigator {
    void showSecureAccessGuidance(Activity activity, SecureAccessGuidanceInput input);

    void showSecureAccessLockboxGuidance(Activity activity, SecureAccessLockboxGuidanceInput input);
}
