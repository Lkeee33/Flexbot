package com.amazon.rabbit.android.presentation.alert.notification;

import android.content.Context;
import android.content.Intent;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.shared.notification.RabbitNotificationDispatcher;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RabbitNotificationDispatcherImpl.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\tH\u0016J\u0018\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J(\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\nH\u0016J\u0018\u0010\r\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/presentation/alert/notification/RabbitNotificationDispatcherImpl;", "Lcom/amazon/rabbit/android/shared/notification/RabbitNotificationDispatcher;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "postError", "", "message", "", "", "postErrorWithCode", "errorCode", "post", "intent", "Landroid/content/Intent;", "rabbitNotificationType", "Lcom/amazon/rabbit/android/presentation/alert/notification/RabbitNotificationType;", "title", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RabbitNotificationDispatcherImpl implements RabbitNotificationDispatcher {
    public static final int $stable = 8;
    private final Context context;

    @Inject
    public RabbitNotificationDispatcherImpl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.amazon.rabbit.android.shared.notification.RabbitNotificationDispatcher
    public void post(Context context, RabbitNotificationType rabbitNotificationType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rabbitNotificationType, "rabbitNotificationType");
        RabbitNotification.post(context, rabbitNotificationType);
    }

    @Override // com.amazon.rabbit.android.shared.notification.RabbitNotificationDispatcher
    public void post(Intent intent, RabbitNotificationType rabbitNotificationType) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(rabbitNotificationType, "rabbitNotificationType");
        RabbitNotification.post(this.context, intent, rabbitNotificationType);
    }

    @Override // com.amazon.rabbit.android.shared.notification.RabbitNotificationDispatcher
    public void post(Intent intent, RabbitNotificationType rabbitNotificationType, String title, String message) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(rabbitNotificationType, "rabbitNotificationType");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        RabbitNotification.post(this.context, intent, rabbitNotificationType, title, message);
    }

    @Override // com.amazon.rabbit.android.shared.notification.RabbitNotificationDispatcher
    public void postError(int message) {
        RabbitNotification.postError(this.context, message);
    }

    @Override // com.amazon.rabbit.android.shared.notification.RabbitNotificationDispatcher
    public void postError(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        RabbitNotification.postErrorWithMessage(this.context, message, RabbitNotificationType.ERROR);
    }

    @Override // com.amazon.rabbit.android.shared.notification.RabbitNotificationDispatcher
    public void postErrorWithCode(int errorCode) {
        RabbitNotification.postErrorWithCode(this.context, errorCode);
    }
}
