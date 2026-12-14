package com.amazon.rabbit.android.presentation.alert.notification;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class LaunchNotificationTypeManager$$InjectAdapter extends Binding<LaunchNotificationTypeManager> implements Provider<LaunchNotificationTypeManager> {
    public LaunchNotificationTypeManager$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.alert.notification.LaunchNotificationTypeManager", "members/com.amazon.rabbit.android.presentation.alert.notification.LaunchNotificationTypeManager", true, LaunchNotificationTypeManager.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public LaunchNotificationTypeManager get() {
        return new LaunchNotificationTypeManager();
    }
}
