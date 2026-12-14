package com.amazon.rabbit.android.presentation.followinstructionslistoverlay;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: FollowInstructionsListOverlayInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/followinstructionslistoverlay/FollowInstructionsListOverlayEvent;", "", "<init>", "()V", "PrimaryButtonClicked", "SecondaryButtonClicked", "CloseButtonClicked", "OnBackPressed", "Lcom/amazon/rabbit/android/presentation/followinstructionslistoverlay/FollowInstructionsListOverlayEvent$CloseButtonClicked;", "Lcom/amazon/rabbit/android/presentation/followinstructionslistoverlay/FollowInstructionsListOverlayEvent$OnBackPressed;", "Lcom/amazon/rabbit/android/presentation/followinstructionslistoverlay/FollowInstructionsListOverlayEvent$PrimaryButtonClicked;", "Lcom/amazon/rabbit/android/presentation/followinstructionslistoverlay/FollowInstructionsListOverlayEvent$SecondaryButtonClicked;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class FollowInstructionsListOverlayEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: FollowInstructionsListOverlayInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/followinstructionslistoverlay/FollowInstructionsListOverlayEvent$CloseButtonClicked;", "Lcom/amazon/rabbit/android/presentation/followinstructionslistoverlay/FollowInstructionsListOverlayEvent;", "<init>", "()V", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CloseButtonClicked extends FollowInstructionsListOverlayEvent {
        public static final int $stable = 0;
        public static final CloseButtonClicked INSTANCE = new CloseButtonClicked();

        private CloseButtonClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: FollowInstructionsListOverlayInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/followinstructionslistoverlay/FollowInstructionsListOverlayEvent$OnBackPressed;", "Lcom/amazon/rabbit/android/presentation/followinstructionslistoverlay/FollowInstructionsListOverlayEvent;", "<init>", "()V", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnBackPressed extends FollowInstructionsListOverlayEvent {
        public static final int $stable = 0;
        public static final OnBackPressed INSTANCE = new OnBackPressed();

        private OnBackPressed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: FollowInstructionsListOverlayInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/followinstructionslistoverlay/FollowInstructionsListOverlayEvent$PrimaryButtonClicked;", "Lcom/amazon/rabbit/android/presentation/followinstructionslistoverlay/FollowInstructionsListOverlayEvent;", "<init>", "()V", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PrimaryButtonClicked extends FollowInstructionsListOverlayEvent {
        public static final int $stable = 0;
        public static final PrimaryButtonClicked INSTANCE = new PrimaryButtonClicked();

        private PrimaryButtonClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: FollowInstructionsListOverlayInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/followinstructionslistoverlay/FollowInstructionsListOverlayEvent$SecondaryButtonClicked;", "Lcom/amazon/rabbit/android/presentation/followinstructionslistoverlay/FollowInstructionsListOverlayEvent;", "<init>", "()V", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SecondaryButtonClicked extends FollowInstructionsListOverlayEvent {
        public static final int $stable = 0;
        public static final SecondaryButtonClicked INSTANCE = new SecondaryButtonClicked();

        private SecondaryButtonClicked() {
            super(null);
        }
    }

    private FollowInstructionsListOverlayEvent() {
    }

    public /* synthetic */ FollowInstructionsListOverlayEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
