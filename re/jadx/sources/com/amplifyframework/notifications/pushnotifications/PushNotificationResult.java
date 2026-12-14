package com.amplifyframework.notifications.pushnotifications;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PushNotificationResult.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amplifyframework/notifications/pushnotifications/PushNotificationResult;", "", "<init>", "()V", "NotificationPosted", "AppInForeground", "OptedOut", "Silent", "Lcom/amplifyframework/notifications/pushnotifications/PushNotificationResult$AppInForeground;", "Lcom/amplifyframework/notifications/pushnotifications/PushNotificationResult$NotificationPosted;", "Lcom/amplifyframework/notifications/pushnotifications/PushNotificationResult$OptedOut;", "Lcom/amplifyframework/notifications/pushnotifications/PushNotificationResult$Silent;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class PushNotificationResult {

    /* JADX INFO: compiled from: PushNotificationResult.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amplifyframework/notifications/pushnotifications/PushNotificationResult$AppInForeground;", "Lcom/amplifyframework/notifications/pushnotifications/PushNotificationResult;", "<init>", "()V", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AppInForeground extends PushNotificationResult {
        public static final AppInForeground INSTANCE = new AppInForeground();

        private AppInForeground() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: PushNotificationResult.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amplifyframework/notifications/pushnotifications/PushNotificationResult$NotificationPosted;", "Lcom/amplifyframework/notifications/pushnotifications/PushNotificationResult;", "<init>", "()V", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NotificationPosted extends PushNotificationResult {
        public static final NotificationPosted INSTANCE = new NotificationPosted();

        private NotificationPosted() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: PushNotificationResult.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amplifyframework/notifications/pushnotifications/PushNotificationResult$OptedOut;", "Lcom/amplifyframework/notifications/pushnotifications/PushNotificationResult;", "<init>", "()V", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class OptedOut extends PushNotificationResult {
        public static final OptedOut INSTANCE = new OptedOut();

        private OptedOut() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: PushNotificationResult.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amplifyframework/notifications/pushnotifications/PushNotificationResult$Silent;", "Lcom/amplifyframework/notifications/pushnotifications/PushNotificationResult;", "<init>", "()V", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Silent extends PushNotificationResult {
        public static final Silent INSTANCE = new Silent();

        private Silent() {
            super(null);
        }
    }

    private PushNotificationResult() {
    }

    public /* synthetic */ PushNotificationResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
