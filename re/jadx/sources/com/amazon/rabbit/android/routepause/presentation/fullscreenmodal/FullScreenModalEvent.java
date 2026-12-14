package com.amazon.rabbit.android.routepause.presentation.fullscreenmodal;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: FullScreenModalInteractor.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/routepause/presentation/fullscreenmodal/FullScreenModalEvent;", "", "<init>", "()V", "TimerExpired", "CheckForUpdates", "Lcom/amazon/rabbit/android/routepause/presentation/fullscreenmodal/FullScreenModalEvent$CheckForUpdates;", "Lcom/amazon/rabbit/android/routepause/presentation/fullscreenmodal/FullScreenModalEvent$TimerExpired;", "RabbitAndroidRoutePause_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class FullScreenModalEvent {

    /* JADX INFO: compiled from: FullScreenModalInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/routepause/presentation/fullscreenmodal/FullScreenModalEvent$CheckForUpdates;", "Lcom/amazon/rabbit/android/routepause/presentation/fullscreenmodal/FullScreenModalEvent;", "<init>", "()V", "RabbitAndroidRoutePause_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CheckForUpdates extends FullScreenModalEvent {
        public static final CheckForUpdates INSTANCE = new CheckForUpdates();

        private CheckForUpdates() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: FullScreenModalInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/routepause/presentation/fullscreenmodal/FullScreenModalEvent$TimerExpired;", "Lcom/amazon/rabbit/android/routepause/presentation/fullscreenmodal/FullScreenModalEvent;", "<init>", "()V", "RabbitAndroidRoutePause_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class TimerExpired extends FullScreenModalEvent {
        public static final TimerExpired INSTANCE = new TimerExpired();

        private TimerExpired() {
            super(null);
        }
    }

    private FullScreenModalEvent() {
    }

    public /* synthetic */ FullScreenModalEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
