package com.amazon.rabbit.android.presentation.alert.notification;

import androidx.compose.runtime.internal.StabilityInferred;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;

/* JADX INFO: compiled from: LaunchNotificationTypeManager.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/presentation/alert/notification/LaunchNotificationTypeManager;", "Lcom/amazon/rabbit/android/presentation/alert/notification/NotificationTypeManager;", "<init>", "()V", "mPushNotificationMessageType", "Lcom/amazon/rabbit/android/presentation/alert/notification/PushNotificationMessageType;", "setRabbitNotificationType", "", "rabbitNotificationType", "getRabbitNotificationType", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LaunchNotificationTypeManager implements NotificationTypeManager {
    public static final int $stable = 8;
    private PushNotificationMessageType mPushNotificationMessageType;

    @Inject
    public LaunchNotificationTypeManager() {
    }

    @Override // com.amazon.rabbit.android.presentation.alert.notification.NotificationTypeManager
    /* JADX INFO: renamed from: getRabbitNotificationType, reason: from getter */
    public PushNotificationMessageType getMPushNotificationMessageType() {
        return this.mPushNotificationMessageType;
    }

    @Override // com.amazon.rabbit.android.presentation.alert.notification.NotificationTypeManager
    public void setRabbitNotificationType(PushNotificationMessageType rabbitNotificationType) {
        this.mPushNotificationMessageType = rabbitNotificationType;
    }
}
