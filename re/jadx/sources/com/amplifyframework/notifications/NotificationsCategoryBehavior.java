package com.amplifyframework.notifications;

import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import com.amplifyframework.analytics.UserProfile;
import com.amplifyframework.core.Action;
import com.amplifyframework.core.Consumer;
import com.amplifyframework.notifications.pushnotifications.PushNotificationsException;
import kotlin.Metadata;

/* JADX INFO: compiled from: NotificationsCategoryBehavior.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH&J&\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amplifyframework/notifications/NotificationsCategoryBehavior;", "", "identifyUser", "", RabbitGeoStudioLaunchContext.PARAM_USER_ID, "", "profile", "Lcom/amplifyframework/analytics/UserProfile;", "onSuccess", "Lcom/amplifyframework/core/Action;", "onError", "Lcom/amplifyframework/core/Consumer;", "Lcom/amplifyframework/notifications/pushnotifications/PushNotificationsException;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface NotificationsCategoryBehavior {
    void identifyUser(String userId, UserProfile profile, Action onSuccess, Consumer<PushNotificationsException> onError);

    void identifyUser(String userId, Action onSuccess, Consumer<PushNotificationsException> onError);
}
