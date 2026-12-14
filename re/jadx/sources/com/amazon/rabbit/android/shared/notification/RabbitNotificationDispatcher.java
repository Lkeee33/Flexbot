package com.amazon.rabbit.android.shared.notification;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.StringRes;
import com.amazon.rabbit.android.presentation.alert.notification.RabbitNotificationType;
import kotlin.Metadata;

/* JADX INFO: compiled from: RabbitNotificationDispatcher.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0005H&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&J(\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u0006H&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\rH&¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/shared/notification/RabbitNotificationDispatcher;", "", "postError", "", "message", "", "", "postErrorWithCode", "errorCode", "post", "intent", "Landroid/content/Intent;", "rabbitNotificationType", "Lcom/amazon/rabbit/android/presentation/alert/notification/RabbitNotificationType;", "title", "context", "Landroid/content/Context;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RabbitNotificationDispatcher {
    void post(Context context, RabbitNotificationType rabbitNotificationType);

    void post(Intent intent, RabbitNotificationType rabbitNotificationType);

    void post(Intent intent, RabbitNotificationType rabbitNotificationType, String title, String message);

    void postError(@StringRes int message);

    void postError(String message);

    void postErrorWithCode(int errorCode);
}
