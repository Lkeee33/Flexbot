package com.amazon.rabbit.android.onroad.wasteservices.notification;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: WasteNotificationInteractor.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/onroad/wasteservices/notification/WasteNotificationEvent;", "", "<init>", "()V", "ScreenLaunched", "ContinuePressed", "CancelPressed", "Lcom/amazon/rabbit/android/onroad/wasteservices/notification/WasteNotificationEvent$CancelPressed;", "Lcom/amazon/rabbit/android/onroad/wasteservices/notification/WasteNotificationEvent$ContinuePressed;", "Lcom/amazon/rabbit/android/onroad/wasteservices/notification/WasteNotificationEvent$ScreenLaunched;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class WasteNotificationEvent {

    /* JADX INFO: compiled from: WasteNotificationInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/wasteservices/notification/WasteNotificationEvent$CancelPressed;", "Lcom/amazon/rabbit/android/onroad/wasteservices/notification/WasteNotificationEvent;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CancelPressed extends WasteNotificationEvent {
        public static final CancelPressed INSTANCE = new CancelPressed();

        private CancelPressed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: WasteNotificationInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/wasteservices/notification/WasteNotificationEvent$ContinuePressed;", "Lcom/amazon/rabbit/android/onroad/wasteservices/notification/WasteNotificationEvent;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ContinuePressed extends WasteNotificationEvent {
        public static final ContinuePressed INSTANCE = new ContinuePressed();

        private ContinuePressed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: WasteNotificationInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/wasteservices/notification/WasteNotificationEvent$ScreenLaunched;", "Lcom/amazon/rabbit/android/onroad/wasteservices/notification/WasteNotificationEvent;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ScreenLaunched extends WasteNotificationEvent {
        public static final ScreenLaunched INSTANCE = new ScreenLaunched();

        private ScreenLaunched() {
            super(null);
        }
    }

    private WasteNotificationEvent() {
    }

    public /* synthetic */ WasteNotificationEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
